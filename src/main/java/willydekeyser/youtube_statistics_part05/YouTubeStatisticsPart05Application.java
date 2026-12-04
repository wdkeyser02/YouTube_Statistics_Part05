package willydekeyser.youtube_statistics_part05;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import willydekeyser.youtube_statistics_part05.service.YouTubeService;

@SpringBootApplication
@EnableScheduling
public class YouTubeStatisticsPart05Application {

    @Value("${youtube.clear-database-on-startup}")
    private boolean deleteOnStartUp; //

    private final YouTubeService youTubeService;

    public YouTubeStatisticsPart05Application(YouTubeService youTubeService) {
        this.youTubeService = youTubeService;
    }


    static void main(String[] args) {
        SpringApplication.run(YouTubeStatisticsPart05Application.class, args);
    }

    @Bean
    CommandLineRunner runner() {
        return args -> {
            IO.println("CommandLineRunner running in the YoutubeStatisticsPart04Application...");
            if (deleteOnStartUp) {
                IO.println("Deleting video statistics...");
                youTubeService.deleteVideoStatistics();
            }
        };
    }
}
