package willydekeyser.youtube_statistics_part05.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import willydekeyser.youtube_statistics_part05.model.Statistics;

public interface YouTubeStatisticsRepository extends JpaRepository<Statistics, Long> {
}