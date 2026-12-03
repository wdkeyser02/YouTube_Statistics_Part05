package willydekeyser.youtube_statistics_part05.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import willydekeyser.youtube_statistics_part05.model.Snippet;

public interface YouTubeSnippetRepository extends JpaRepository<Snippet, Long> {
}
