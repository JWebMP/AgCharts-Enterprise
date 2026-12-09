package com.jwebmp.plugins.agchartsenterprise.options.series;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

import java.util.ArrayList;
import java.util.List;

/**
 * Colour scale configuration (<code>AgColorScale</code>, AG Charts 14) used by the heatmap series. It replaces
 * the <code>colorRange</code> array that was removed in AG Charts 14.
 *
 * @param <J> the self-referencing generic type
 * @see <a href="https://www.ag-grid.com/charts/javascript/heatmap-series/">AG Charts heatmap series</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgColorScale<J extends AgColorScale<J>> extends JavaScriptPart<J> {
    private List<AgColorScaleStop<?>> fills;
    private List<Double> domain;
    private String mode;
    private String missingDataFill;

    /**
     * Returns the colours and the values they are rendered at.
     *
     * @return the fills, or null when none were configured
     */
    public List<AgColorScaleStop<?>> getFills() {
        return fills;
    }

    /**
     * Sets the colours (two or more) and the values they are rendered at.
     *
     * @param fills the colour stops
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J setFills(List<AgColorScaleStop<?>> fills) {
        this.fills = fills;
        return (J) this;
    }

    /**
     * Appends a colour stop without an explicit position.
     *
     * @param color a CSS colour
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J addFill(String color) {
        return addFill(color, null);
    }

    /**
     * Appends a colour stop at a position in the data domain.
     *
     * @param color a CSS colour
     * @param stop  the position in the data domain, or null to let the chart distribute it
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J addFill(String color, Double stop) {
        if (fills == null) {
            fills = new ArrayList<>();
        }
        fills.add(new AgColorScaleStop<>().setColor(color).setStop(stop));
        return (J) this;
    }

    /**
     * Returns the fixed domain of the colour scale.
     *
     * @return the [min, max] domain, or null when derived from the data extent
     */
    public List<Double> getDomain() {
        return domain;
    }

    /**
     * Sets a fixed [min, max] domain for the colour scale; when unset it is derived from the data extent.
     *
     * @param min the lower bound
     * @param max the upper bound
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J setDomain(double min, double max) {
        this.domain = List.of(min, max);
        return (J) this;
    }

    /**
     * Returns whether fills render as a gradient or discrete bins.
     *
     * @return <code>continuous</code> or <code>discrete</code>, or null for the upstream default (continuous)
     */
    public String getMode() {
        return mode;
    }

    /**
     * Sets whether the fills are rendered as a continuous gradient or discrete bins.
     *
     * @param mode <code>continuous</code> (upstream default) or <code>discrete</code>
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J setMode(String mode) {
        this.mode = mode;
        return (J) this;
    }

    /**
     * Returns the fill used for datums without a colour value.
     *
     * @return the CSS colour, or null for each series' default behaviour
     */
    public String getMissingDataFill() {
        return missingDataFill;
    }

    /**
     * Sets the fill colour for datums with no <code>colorKey</code> value.
     *
     * @param missingDataFill a CSS colour
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J setMissingDataFill(String missingDataFill) {
        this.missingDataFill = missingDataFill;
        return (J) this;
    }
}
