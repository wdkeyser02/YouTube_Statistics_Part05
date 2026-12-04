package willydekeyser.youtube_statistics_part05.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import willydekeyser.youtube_statistics_part05.model.Statistics;
import willydekeyser.youtube_statistics_part05.model.Video;
import willydekeyser.youtube_statistics_part05.model.dto.YouTubeVideoApiResponse;
import willydekeyser.youtube_statistics_part05.repository.YouTubeVideoRepository;

import java.util.Comparator;
import java.util.List;

@Service
public class LoadVideoStatistics {

    @Value("${youtube.chart.max.row}")
    private Long youtube_chart_max_row; //

    private final YouTubeService youTubeService;
    private final YouTubeVideoRepository youTubeVideoRepository;

    public LoadVideoStatistics(YouTubeService youTubeService, YouTubeVideoRepository youTubeVideoRepository) {
        this.youTubeService = youTubeService;
        this.youTubeVideoRepository = youTubeVideoRepository;
    }

    @Scheduled(cron = "${youtube.loadVideos.cron.job}") // or fixedRate = 900000
    public void loadVideos() {
        List<Video> videos = youTubeVideoRepository.findAll();
        videos.forEach(video -> {
            YouTubeVideoApiResponse.VideoItem response = youTubeService.getVideoDetails(video.getVideoid());
            video.addStatistics(new Statistics(response.statistics().viewCount(), response.statistics().likeCount(), response.statistics().commentCount()));
            youTubeVideoRepository.save(video);
        });
    }

    public List<Statistics> loadVideoStatistics(String video_Id) {
        return youTubeVideoRepository.findByVideoid(video_Id)
                .map(Video::getStatistics)
                .orElse(List.of())
                .stream()
                .sorted(Comparator.comparing(Statistics::getDateTime).reversed())
                .limit(youtube_chart_max_row)
                .sorted(Comparator.comparing(Statistics::getDateTime))
                .toList();
    }
}