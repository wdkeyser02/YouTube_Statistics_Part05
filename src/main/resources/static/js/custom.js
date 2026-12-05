var isTrue = false;

const myData = document.getElementById("chart-data");
const chart1 = createChart("#videoChart1", "YouTube Statistics - View Count");
const chart2 = createChart("#videoChart2", "YouTube Statistics - Like Count");
const chart3 = createChart("#videoChart3", "YouTube Statistics - Comment Count");
const chart = createChart("#modalChart", "YouTube Statistics - View Count");

myData.addEventListener("htmx:afterSwap", (event) => {
    if (event.detail.target.id !== "chart-data") return;
    updateChart(chart1, window.valuesViewCount, "View Count");
    updateChart(chart2, window.valuesLikeCount, "Like Count");
    updateChart(chart3, window.valuesCommentCount, "Comment Count");
});

function updateChart(chart, data, titlePrefix) {
    const videoId = document.getElementById("hidden_video_input").value;
    const mode = document.getElementById("hidden_input").value;

    chart.data.labels = window.labels || [];
    chart.data.datasets[0].data = data || [];
    chart.data.datasets[0].label = "Video Statistics from: " + videoId;
    chart.options.plugins.title.text = `YouTube Statistics - ${titlePrefix} ${mode}`;
    chart.update();
}

function createChart(chartId, chartTitle) {
    return new Chart(document.querySelector(chartId), {
        type: "bar",
        data: {
            labels: [],
            datasets: [{
                label: "Video Statistics from: ",
                data: [],
                backgroundColor: '#0000ff'
            }]
        },
        options: {
            plugins: {
                title: {
                    display: true,
                    text: chartTitle
                }
            }
        }
    });
}

document.querySelector("#toggle_chart_button").addEventListener("click", () => {
    const hiddenInput = document.getElementById('hidden_input');
    const newValue = hiddenInput.value === "total" ? "views" : "total";
    hiddenInput.value = newValue;
    htmx.trigger("#load_chart", "click");
    document.getElementById('toggle_chart_button').textContent =
        newValue === "total" ? "Views" : "Total";
});

document.getElementById("video-info").addEventListener("htmx:afterSwap", (event) => {
    if (event.detail.target.id !== "video-info") return;
    document.getElementById("get_video_info_button").disabled = true;
    document.getElementById("video_Id").disabled = true;
    const form = document.getElementById("video_id_select");
    form.disabled = true;
    const allElements = form.elements;
    for (let i = 0; i < allElements.length; i++) {
        allElements[i].disabled = true;
    }
    document.getElementById('hidden_video_input').value = document.getElementById('video_Id').value;
    isTrue = true;
});

document.querySelector("#toggle_mode_button").addEventListener("click", () => {
    document.body.classList.toggle("dark-mode");
    document.querySelectorAll("div").forEach(element => {element.classList.toggle("dark-mode_border");});
});

document.getElementById("chartColor").addEventListener("input", (event) => {
    chart.data.datasets[0].backgroundColor = event.target.value;
    chart.update();
    chart1.data.datasets[0].backgroundColor = event.target.value;
    chart1.update();
    chart2.data.datasets[0].backgroundColor = event.target.value;
    chart2.update();
    chart3.data.datasets[0].backgroundColor = event.target.value;
    chart3.update();
});

document.getElementById("video_id_select").addEventListener("input", (event) => {
    document.getElementById("video_Id").value = event.target.value;
});

document.getElementById("chart1").addEventListener("click", () => {
    document.getElementById('myModal').showModal()
    chart.data.labels = window.labels || [];
    chart.data.datasets[0].data = window.valuesViewCount || [];
    chart.data.datasets[0].label = "Video Statistics from: " + document.getElementById("hidden_video_input").value;
    chart.options.plugins.title.text = 'YouTube Statistics - View Count ' + document.getElementById('hidden_input').value;
    chart.update();
});

document.getElementById("chart2").addEventListener("click", () => {
    document.getElementById('myModal').showModal()
    chart.data.labels = window.labels || [];
    chart.data.datasets[0].data = window.valuesLikeCount || [];
    chart.data.datasets[0].label = "Video Statistics from: " + document.getElementById("hidden_video_input").value;
    chart.options.plugins.title.text = 'YouTube Statistics - Like Count ' + document.getElementById('hidden_input').value;
    chart.update();
});

document.getElementById("chart3").addEventListener("click", () => {
    document.getElementById('myModal').showModal()
    chart.data.labels = window.labels || [];
    chart.data.datasets[0].data = window.valuesCommentCount || [];
    chart.data.datasets[0].label = "Video Statistics from: " + document.getElementById("hidden_video_input").value;
    chart.options.plugins.title.text = 'YouTube Statistics - Comment Count ' + document.getElementById('hidden_input').value;
    chart.update();
});
