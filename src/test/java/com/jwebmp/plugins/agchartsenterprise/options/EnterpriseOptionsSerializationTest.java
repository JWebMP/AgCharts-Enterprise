package com.jwebmp.plugins.agchartsenterprise.options;

import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.agchartsenterprise.AgChartsEnterprisePageConfigurator;
import com.jwebmp.plugins.agchartsenterprise.options.series.AgColorScale;
import com.jwebmp.plugins.agchartsenterprise.options.series.AgHeatmapSeriesOptions;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class EnterpriseOptionsSerializationTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void everyConcreteEnterpriseOptionsClassSerialisesWhenDefaultConstructed() throws Exception {
        Path classes = Path.of(AgChartsEnterprisePageConfigurator.class.getProtectionDomain().getCodeSource()
                .getLocation().toURI());
        List<String> failures = new ArrayList<>();
        int checked = 0;
        try (Stream<Path> files = Files.walk(classes.resolve("com/jwebmp/plugins/agchartsenterprise/options"))) {
            for (Path file : (Iterable<Path>) files.filter(f -> f.toString().endsWith(".class"))::iterator) {
                String rel = classes.relativize(file).toString().replace(java.io.File.separatorChar, '.').replace('/', '.');
                String name = rel.substring(0, rel.length() - ".class".length());
                Class<?> type = Class.forName(name);
                if (!JavaScriptPart.class.isAssignableFrom(type)
                        || Modifier.isAbstract(type.getModifiers())
                        || !Modifier.isPublic(type.getModifiers())) {
                    continue;
                }
                try {
                    String json = ((JavaScriptPart<?>) type.getConstructor().newInstance()).toJson();
                    assertTrue(MAPPER.readTree(json).isObject(), name + " -> " + json);
                    checked++;
                } catch (NoSuchMethodException skip) {
                    // needs constructor arguments
                } catch (Exception e) {
                    Throwable root = e;
                    while (root.getCause() != null) {
                        root = root.getCause();
                    }
                    failures.add(name + ": " + root.getMessage());
                }
            }
        }
        assertTrue(checked > 30, "expected to sweep the enterprise options model, only checked " + checked);
        assertTrue(failures.isEmpty(), "classes that cannot be serialised:\n" + String.join("\n", failures));
    }

    @Test
    void heatmapColorScaleIsEmittedWithFillsDomainAndMode() {
        AgHeatmapSeriesOptions<?> series = new AgHeatmapSeriesOptions<>()
                .setxKey("month").setyKey("year").setColorKey("temp")
                .setColorScale(new AgColorScale<>()
                        .addFill("#0000ff", -5.0)
                        .addFill("#ff0000", 40.0)
                        .setDomain(-10, 45)
                        .setMode("discrete")
                        .setMissingDataFill("#cccccc"));
        JsonNode scale = MAPPER.readTree(series.toJson()).path("colorScale");
        assertEquals(2, scale.path("fills").size());
        assertEquals("#0000ff", scale.path("fills").get(0).path("color").stringValue(null));
        assertEquals(-5.0, scale.path("fills").get(0).path("stop").asDouble());
        assertEquals(45, scale.path("domain").get(1).asInt());
        assertEquals("discrete", scale.path("mode").stringValue(null));
        assertEquals("#cccccc", scale.path("missingDataFill").stringValue(null));
    }

    @Test
    void emptyOrClearedColourConfigurationOmitsTheColourScale() {
        assertFalse(MAPPER.readTree(new AgHeatmapSeriesOptions<>().toJson()).has("colorScale"));

        AgHeatmapSeriesOptions<?> cleared = new AgHeatmapSeriesOptions<>()
                .setColorRange(List.of("#111111", "#222222"))
                .setColorRange(null);
        JsonNode json = MAPPER.readTree(cleared.toJson());
        assertFalse(json.path("colorScale").has("fills"), json.toString());
        assertFalse(json.has("colorRange"));
    }
}
