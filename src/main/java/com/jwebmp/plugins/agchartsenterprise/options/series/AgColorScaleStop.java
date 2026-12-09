package com.jwebmp.plugins.agchartsenterprise.options.series;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

/**
 * One colour stop of an AG Charts colour scale (<code>AgColorScaleColorStop</code>, AG Charts 14).
 *
 * @param <J> the self-referencing generic type
 * @see <a href="https://www.ag-grid.com/charts/javascript/heatmap-series/">AG Charts heatmap series</a>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgColorScaleStop<J extends AgColorScaleStop<J>> extends JavaScriptPart<J> {
    private String color;
    private Double stop;
    private String name;

    /**
     * Returns the colour at this position.
     *
     * @return the CSS colour, or null when unset
     */
    public String getColor() {
        return color;
    }

    /**
     * Sets the colour at this position.
     *
     * @param color a CSS colour
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J setColor(String color) {
        this.color = color;
        return (J) this;
    }

    /**
     * Returns the position of this colour in the data domain.
     *
     * @return the stop value, or null when unset (the colour is distributed automatically)
     */
    public Double getStop() {
        return stop;
    }

    /**
     * Sets the position of this colour in the data domain. In continuous mode the colour appears exactly at this
     * value; in discrete mode it is the first value of the next bin.
     *
     * @param stop the stop value
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J setStop(Double stop) {
        this.stop = stop;
        return (J) this;
    }

    /**
     * Returns the display name of this bin.
     *
     * @return the bin name, or null when unset
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the display name of this bin, used in legend and tooltip labels.
     *
     * @param name the bin name
     * @return this object
     */
    public @org.jspecify.annotations.NonNull J setName(String name) {
        this.name = name;
        return (J) this;
    }
}
