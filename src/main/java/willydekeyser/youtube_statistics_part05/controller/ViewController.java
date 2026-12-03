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
        List<String> values = new ArrayList<>();
        List<Statistics> statistics = loadVideoStatistics.loadVideoStatistics(videoId);
        if (!statistics.isEmpty()) {
            switch (chartOptions) {
                case "total":
                    labels = statistics.stream()
                            .map(stats -> stats.getDateTime().format(DateTimeFormatter.ofPattern("HH:mm")))
                            .toList();
                    values = statistics.stream()
                            .map(Statistics::getViewCount)
                            .toList();
                    break;
                case "views":
                    labels = statistics.stream()
                            .skip(1)
                            .map(stats -> stats.getDateTime().format(DateTimeFormatter.ofPattern("HH:mm")))
                            .toList();
                    values = IntStream.range(1, statistics.size())
                            .mapToLong(i -> Long.parseLong(statistics.get(i).getViewCount())
                                    - Long.parseLong(statistics.get(i - 1).getViewCount()))
                            .mapToObj(String::valueOf)
                            .toList();
                    break;
            }
        }

        model.addAttribute("labels", labels);
        model.addAttribute("values", values);
        return "chart-data";
    }
}