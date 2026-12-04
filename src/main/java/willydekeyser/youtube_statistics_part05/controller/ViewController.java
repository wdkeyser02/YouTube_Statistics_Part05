package willydekeyser.youtube_statistics_part05.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import willydekeyser.youtube_statistics_part05.model.Statistics;
import willydekeyser.youtube_statistics_part05.service.LoadVideoStatistics;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Controller
public class ViewController {

    private final LoadVideoStatistics loadVideoStatistics;

    public ViewController(LoadVideoStatistics loadVideoStatistics) {
        this.loadVideoStatistics = loadVideoStatistics;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/chart-data")
    public String getChartData(Model model, @RequestParam(defaultValue = "total", required = false) String chartOptions, @RequestParam("video_Id") String videoId) {
        List<String> labels = new ArrayList<>();
        List<String> valuesViewCount = new ArrayList<>();
        List<String> valuesLikeCount = new ArrayList<>();
        List<String> valuesCommentCount = new ArrayList<>();
        List<Statistics> statistics = loadVideoStatistics.loadVideoStatistics(videoId);
        if (!statistics.isEmpty()) {
            switch (chartOptions) {
                case "total":
                    labels = statistics.stream()
                            .map(stats -> stats.getDateTime().format(DateTimeFormatter.ofPattern("HH:mm")))
                            .toList();
                    valuesViewCount = statistics.stream()
                            .map(Statistics::getViewCount)
                            .toList();
                    valuesLikeCount = statistics.stream()
                            .map(Statistics::getLikeCount)
                            .toList();
                    valuesCommentCount = statistics.stream()
                            .map(Statistics::getCommentCount)
                            .toList();
                    break;
                case "views":
                    labels = statistics.stream()
                            .skip(1)
                            .map(stats -> stats.getDateTime().format(DateTimeFormatter.ofPattern("HH:mm")))
                            .toList();
                    valuesViewCount = IntStream.range(1, statistics.size())
                            .mapToLong(i -> Long.parseLong(statistics.get(i).getViewCount())
                                    - Long.parseLong(statistics.get(i - 1).getViewCount()))
                            .mapToObj(String::valueOf)
                            .toList();
                    valuesLikeCount = IntStream.range(1, statistics.size())
                            .mapToLong(i -> Long.parseLong(statistics.get(i).getLikeCount())
                                    - Long.parseLong(statistics.get(i - 1).getLikeCount()))
                            .mapToObj(String::valueOf)
                            .toList();
                    valuesCommentCount = IntStream.range(1, statistics.size())
                            .mapToLong(i -> Long.parseLong(statistics.get(i).getCommentCount())
                                    - Long.parseLong(statistics.get(i - 1).getCommentCount()))
                            .mapToObj(String::valueOf)
                            .toList();
                    break;
            }
        }

        model.addAttribute("labels", labels);
        model.addAttribute("valuesViewCount", valuesViewCount);
        model.addAttribute("valuesLikeCount", valuesLikeCount);
        model.addAttribute("valuesCommentCount", valuesCommentCount);
        return "chart-data";
    }
}