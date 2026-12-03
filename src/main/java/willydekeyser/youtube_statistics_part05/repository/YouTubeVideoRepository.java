package willydekeyser.youtube_statistics_part05.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import willydekeyser.youtube_statistics_part05.model.Video;

import java.util.Optional;

public interface YouTubeVideoRepository extends JpaRepository<Video, Long> {

    boolean existsByVideoid(String videoId);

    Optional<Video> findByVideoid(String videoId);
}