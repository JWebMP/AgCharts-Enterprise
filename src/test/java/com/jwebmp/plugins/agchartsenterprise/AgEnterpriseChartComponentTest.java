package com.jwebmp.plugins.agchartsenterprise;

import com.jwebmp.plugins.agcharts.options.AgChartOptions;
import com.jwebmp.plugins.agchartsenterprise.options.AgFinancialChartOptions;
import com.jwebmp.plugins.agchartsenterprise.options.gauge.AgRadialGaugeOptions;
import com.jwebmp.plugins.agchartsenterprise.options.series.AgBoxPlotSeriesOptions;
import com.jwebmp.plugins.agchartsenterprise.options.series.AgHistogramSeriesOptions;
import com.jwebmp.plugins.agchartsenterprise.options.series.AgRangeAreaSeriesOptions;
import com.jwebmp.plugins.agchartsenterprise.options.series.AgRangeBarSeriesOptions;
import com.jwebmp.plugins.agchartsenterprise.options.series.AgWaterfallSeriesOptions;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.*;

class AgEnterpriseChartComponentTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static JsonNode options(com.jwebmp.plugins.agcharts.AgChart<?> chart) {
        AgChartOptions<?> o = chart.getInitialOptions(null, null).await().indefinitely();
        return MAPPER.readTree(o.toJson());
    }

    @Test
    void boxPlotChartRendersAnAgChartsElementWithItsOwnId() {
        // these charts used to call super() and therefore rendered a bare <div> without the ag-charts tag
        AgBoxPlotChart<?> chart = new AgBoxPlotChart<>("distribution");
        String html = chart.toString(true);
        assertTrue(html.contains("<ag-charts"), html);
        assertTrue(html.contains("[options]=\"chartOptions()\""), html);
        assertTrue(html.contains("id=\"distribution\""), html);
    }

    @Test
    void defaultConstructorsUseAStableDeterministicId() {
        assertEquals("agBoxPlotChart", new AgBoxPlotChart<>().getID());
        assertEquals("agHistogramChart", new AgHistogramChart<>().getID());
        assertEquals("agRangeAreaChart", new AgRangeAreaChart<>().getID());
        assertEquals("agRangeBarChart", new AgRangeBarChart<>().getID());
        assertEquals("agWaterfallChart", new AgWaterfallChart<>().getID());
    }

    @Test
    void fluentSettersReturnTheConcreteChartType() {
        AgBoxPlotChart<?> box = new AgBoxPlotChart<>("b1")
                .setSeries(new AgBoxPlotSeriesOptions<>().setxKey("g").setMinKey("min").setQ1Key("q1")
                        .setMedianKey("m").setQ3Key("q3").setMaxKey("max"))
                .setOptions(new AgFinancialChartOptions<>());
        JsonNode series = options(box).path("series");
        assertEquals(1, series.size());
        assertEquals("box-plot", series.get(0).path("type").stringValue(null));
        assertEquals("q3", series.get(0).path("q3Key").stringValue(null));

        AgHistogramChart<?> hist = new AgHistogramChart<>("h1")
                .setSeries(new AgHistogramSeriesOptions<>().setxKey("value"));
        assertEquals("histogram", options(hist).path("series").get(0).path("type").stringValue(null));

        AgRangeAreaChart<?> area = new AgRangeAreaChart<>("a1")
                .setSeries(new AgRangeAreaSeriesOptions<>().setxKey("d").setyLowKey("lo").setyHighKey("hi"));
        assertEquals("range-area", options(area).path("series").get(0).path("type").stringValue(null));

        AgRangeBarChart<?> bar = new AgRangeBarChart<>("r1")
                .setSeries(new AgRangeBarSeriesOptions<>().setxKey("d").setyLowKey("lo").setyHighKey("hi"));
        assertEquals("range-bar", options(bar).path("series").get(0).path("type").stringValue(null));

        AgWaterfallChart<?> wf = new AgWaterfallChart<>("w1")
                .setSeries(new AgWaterfallSeriesOptions<>().setxKey("q").setValueKey("amount"));
        assertEquals("waterfall", options(wf).path("series").get(0).path("type").stringValue(null));
    }

    @Test
    void chartWithoutSeriesOrOptionsProducesAnEmptyOptionsObject() {
        JsonNode empty = options(new AgWaterfallChart<>("w2"));
        assertTrue(empty.isObject());
        assertFalse(empty.has("series"));
        assertFalse(empty.has("axes"));
    }

    @Test
    void radialGaugeBuildsScaleAndValueFromConstructorArguments() {
        AgRadialGaugeOptions<?> gauge = new AgRadialGauge<>("speed", 42, 0, 200).setValue(75).getInitialOptions();
        JsonNode json = MAPPER.readTree(gauge.toJson());
        assertEquals(75, json.path("value").asInt());
        assertEquals(0, json.path("scale").path("min").asInt());
        assertEquals(200, json.path("scale").path("max").asInt());

        String html = new AgRadialGauge<>("speed2", 1, 0, 10).toString(true);
        assertTrue(html.contains("<ag-gauge"), html);
        assertTrue(html.contains("[options]=\"gaugeOptions()\""), html);
    }
}
