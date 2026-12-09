package com.jwebmp.plugins.agchartsenterprise.options.series;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.jwebmp.plugins.agcharts.options.series.AgSeriesBaseOptions;
import com.jwebmp.plugins.agcharts.options.series.AgSeriesListeners;

import java.util.List;

/**
 * Heatmap Series options for AG Charts Enterprise.
 * <p>
 * Maps the Heatmap API: xKey, yKey, colorKey, colorScale and related label/legend options. AG Charts 14 replaced
 * the <code>colorRange</code> array with <code>colorScale</code>; {@link #setColorRange(List)} remains as a
 * convenience that fills the colour scale.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgHeatmapSeriesOptions<J extends AgHeatmapSeriesOptions<J>> extends AgSeriesBaseOptions<J> {
    // Required keys
    private String xKey; // category X
    private String yKey; // category Y
    private String colorKey; // numeric value for colour scale

    // Display names
    private String xName;
    private String yName;
    private String colorName;

    // Colours
    @JsonIgnore
    private List<String> colorRange; // legacy convenience, folded into colorScale.fills

    private AgColorScale<?> colorScale;

    // Identity & linkage
    @JsonProperty("id")
    private String id; // primary identifier for callbacks

    private Object context; // passed to callbacks

    // Data/visibility/misc
    private List<?> data;
    private Boolean visible;
    private String cursor;
    private Object nodeClickRange; // 'nearest' | 'exact' | number
    private AgSeriesListeners<?> listeners;
    private Boolean showInMiniChart;

    // Layout
    private Integer itemPadding; // Minimum distance between label and cell edges
    private String textAlign; // left|center|right (string to avoid extra enums)
    private String verticalAlign; // top|middle|bottom

    // Title for series (legend/title contexts)
    private String title;

    // Stroke styling for cell borders
    private String stroke;
    private Integer strokeWidth;
    private Double strokeOpacity;

    public AgHeatmapSeriesOptions() {
        setType("heatmap");
    }

    // --- Getters/Setters ---
    public String getxKey() {
        return xKey;
    }

    public @org.jspecify.annotations.NonNull J setxKey(String xKey) {
        this.xKey = xKey;
        return (J) this;
    }

    public String getyKey() {
        return yKey;
    }

    public @org.jspecify.annotations.NonNull J setyKey(String yKey) {
        this.yKey = yKey;
        return (J) this;
    }

    public String getColorKey() {
        return colorKey;
    }

    public @org.jspecify.annotations.NonNull J setColorKey(String colorKey) {
        this.colorKey = colorKey;
        return (J) this;
    }

    public String getxName() {
        return xName;
    }

    public @org.jspecify.annotations.NonNull J setxName(String xName) {
        this.xName = xName;
        return (J) this;
    }

    public String getyName() {
        return yName;
    }

    public @org.jspecify.annotations.NonNull J setyName(String yName) {
        this.yName = yName;
        return (J) this;
    }

    public String getColorName() {
        return colorName;
    }

    public @org.jspecify.annotations.NonNull J setColorName(String colorName) {
        this.colorName = colorName;
        return (J) this;
    }

    /**
     * Returns the colours last given to {@link #setColorRange(List)}.
     *
     * @return the legacy colour list, or null
     * @deprecated <code>colorRange</code> was removed in AG Charts 14; use {@link #getColorScale()}
     */
    @Deprecated
    public List<String> getColorRange() {
        return colorRange;
    }

    /**
     * Sets the heatmap colours by populating <code>colorScale.fills</code> (AG Charts 14 removed
     * <code>colorRange</code>); the colours are distributed automatically across the data domain. Passing
     * null or an empty list clears the fills.
     *
     * @param colorRange two or more CSS colours
     * @return this object
     * @deprecated use {@link #setColorScale(AgColorScale)}
     */
    @Deprecated
    public @org.jspecify.annotations.NonNull J setColorRange(List<String> colorRange) {
        this.colorRange = colorRange;
        if (colorRange == null || colorRange.isEmpty()) {
            if (colorScale != null) {
                colorScale.setFills(null);
            }
        } else {
            if (colorScale == null) {
                colorScale = new AgColorScale<>();
            }
            colorScale.setFills(null);
            colorRange.forEach(colorScale::addFill);
        }
        return (J) this;
    }

    /**
     * Returns the colour scale configuration.
     *
     * @return the colour scale, or null when unset
     */
    public AgColorScale<?> getColorScale() {
        return colorScale;
    }

    /**
     * Sets the colour scale (fills, domain, mode and missing-data fill) used to colour cells by
     * <code>colorKey</code>.
     *
     * @param colorScale the colour scale
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J setColorScale(AgColorScale<?> colorScale) {
        this.colorScale = colorScale;
        return (J) this;
    }

    public String getId() {
        return id;
    }

    public @org.jspecify.annotations.NonNull J setId(String id) {
        this.id = id;
        return (J) this;
    }

    public Object getContext() {
        return context;
    }

    public @org.jspecify.annotations.NonNull J setContext(Object context) {
        this.context = context;
        return (J) this;
    }

    public List<?> getData() {
        return data;
    }

    public @org.jspecify.annotations.NonNull J setData(List<?> data) {
        this.data = data;
        return (J) this;
    }

    public Boolean getVisible() {
        return visible;
    }

    public @org.jspecify.annotations.NonNull J setVisible(Boolean visible) {
        this.visible = visible;
        return (J) this;
    }

    public String getCursor() {
        return cursor;
    }

    public @org.jspecify.annotations.NonNull J setCursor(String cursor) {
        this.cursor = cursor;
        return (J) this;
    }

    public Object getNodeClickRange() {
        return nodeClickRange;
    }

    public @org.jspecify.annotations.NonNull J setNodeClickRange(String range) {
        this.nodeClickRange = range;
        return (J) this;
    }

    public @org.jspecify.annotations.NonNull J setNodeClickRange(Integer pixels) {
        this.nodeClickRange = pixels;
        return (J) this;
    }

    public AgSeriesListeners<?> getListeners() {
        return listeners;
    }

    public @org.jspecify.annotations.NonNull J setListeners(AgSeriesListeners<?> listeners) {
        this.listeners = listeners;
        return (J) this;
    }

    public Boolean getShowInMiniChart() {
        return showInMiniChart;
    }

    public @org.jspecify.annotations.NonNull J setShowInMiniChart(Boolean showInMiniChart) {
        this.showInMiniChart = showInMiniChart;
        return (J) this;
    }

    public Integer getItemPadding() {
        return itemPadding;
    }

    public @org.jspecify.annotations.NonNull J setItemPadding(Integer itemPadding) {
        this.itemPadding = itemPadding;
        return (J) this;
    }

    public String getTextAlign() {
        return textAlign;
    }

    public @org.jspecify.annotations.NonNull J setTextAlign(String textAlign) {
        this.textAlign = textAlign;
        return (J) this;
    }

    public String getVerticalAlign() {
        return verticalAlign;
    }

    public @org.jspecify.annotations.NonNull J setVerticalAlign(String verticalAlign) {
        this.verticalAlign = verticalAlign;
        return (J) this;
    }

    public String getTitle() {
        return title;
    }

    public @org.jspecify.annotations.NonNull J setTitle(String title) {
        this.title = title;
        return (J) this;
    }

    public String getStroke() {
        return stroke;
    }

    public @org.jspecify.annotations.NonNull J setStroke(String stroke) {
        this.stroke = stroke;
        return (J) this;
    }

    public Integer getStrokeWidth() {
        return strokeWidth;
    }

    public @org.jspecify.annotations.NonNull J setStrokeWidth(Integer strokeWidth) {
        this.strokeWidth = strokeWidth;
        return (J) this;
    }

    public Double getStrokeOpacity() {
        return strokeOpacity;
    }

    public @org.jspecify.annotations.NonNull J setStrokeOpacity(Double strokeOpacity) {
        this.strokeOpacity = strokeOpacity;
        return (J) this;
    }
}
