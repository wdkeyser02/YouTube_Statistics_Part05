package willydekeyser.youtube_statistics_part05.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;
import willydekeyser.youtube_statistics_part05.mapper.VideoMapper;
import willydekeyser.youtube_statistics_part05.model.Video;
import willydekeyser.youtube_statistics_part05.model.dto.YouTubeVideoApiResponse;
import willydekeyser.youtube_statistics_part05.repository.YouTubeContentDetailsRepository;
import willydekeyser.youtube_statistics_part05.repository.YouTubeSnippetRepository;
import willydekeyser.youtube_statistics_part05.repository.YouTubeStatisticsRepository;
import willydekeyser.youtube_statistics_part05.repository.YouTubeVideoRepository;

@Service
public class YouTubeService {

    @Value("${youtube.api.key}")
    private String apiKey; //

    @Value("${youtube.api.video.url}")
    private String apiVideoUrl; // https://www.googleapis.com/youtube/v3/videos

    private final RestClient restClient = RestClient.create();
    private final YouTubeVideoRepository youTubeVideoRepository;
    private final YouTubeStatisticsRepository youTubeStatisticsRepository;
    private final YouTubeSnippetRepository youTubeSnippetRepository;
    private final YouTubeContentDetailsRepository youTubeContentDetailsRepository;
    private final VideoMapper videoMapper;

    public YouTubeService(YouTubeVideoRepository youTubeVideoRepository, YouTubeStatisticsRepository youTubeStatisticsRepository, YouTubeSnippetRepository youTubeSnippetRepository, YouTubeContentDetailsRepository youTubeContentDetailsRepository, VideoMapper videoMapper) {
        this.youTubeVideoRepository = youTubeVideoRepository;
        this.youTubeStatisticsRepository = youTubeStatisticsRepository;
        this.youTubeSnippetRepository = youTubeSnippetRepository;
        this.youTubeContentDetailsRepository = youTubeContentDetailsRepository;
        this.videoMapper = videoMapper;
    }

    public YouTubeVideoApiResponse.VideoItem getVideoDetails(String videoId) {
        String url = UriComponentsBuilder.fromUriString(apiVideoUrl)
                .queryParam("part", "snippet,statistics,contentDetails")
                .queryParam("id", videoId)
                .queryParam("key", apiKey)
                .toUriString();

        YouTubeVideoApiResponse response = restClient.get()
                .uri(url)
                .retrieve()
                .body(YouTubeVideoApiResponse.class);

        if (response != null && response.items() != null && !response.items().isEmpty()) {
            return response.items().getFirst();
        }
        throw new RuntimeException("Video not found or no statistics available.");
    }

    public Video getVideoInfo(String videoId) {
        YouTubeVideoApiResponse.VideoItem videoDetails = getVideoDetails(videoId);
        Video video = videoMapper.toVideoWithoutStatistics(videoDetails);
        if (!youTubeVideoRepository.existsByVideoid(videoId)) {
            youTubeVideoRepository.save(video);
        }
        return video;
    }

    public void deleteVideoStatistics() {
        youTubeStatisticsRepository.deleteAll();
        youTubeVideoRepository.deleteAll();
        youTubeSnippetRepository.deleteAll();
        youTubeContentDetailsRepository.deleteAll();
    }
}