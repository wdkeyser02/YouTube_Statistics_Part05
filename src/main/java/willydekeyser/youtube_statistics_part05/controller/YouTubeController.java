package willydekeyser.youtube_statistics_part05.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import willydekeyser.youtube_statistics_part05.model.Video;
import willydekeyser.youtube_statistics_part05.service.YouTubeService;

@RestController
public class YouTubeController {

    private final YouTubeService youTubeService;

    public YouTubeController(YouTubeService youTubeService) {
        this.youTubeService = youTubeService;
    }

    @GetMapping("/api/video-info")
    public Video getVideoInfo(@RequestParam("video_Id") String videoId) {
        return youTubeService.getVideoInfo(videoId);
    }
}