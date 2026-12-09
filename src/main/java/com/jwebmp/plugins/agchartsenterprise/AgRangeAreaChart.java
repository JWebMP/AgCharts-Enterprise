package com.jwebmp.plugins.agchartsenterprise;

import com.jwebmp.plugins.agcharts.AgChart;
import com.jwebmp.plugins.agcharts.options.AgChartOptions;
import com.jwebmp.plugins.agchartsenterprise.options.AgFinancialChartOptions;
import com.jwebmp.plugins.agchartsenterprise.options.series.AgRangeAreaSeriesOptions;
import io.smallrye.mutiny.Uni;

/**
 * Range Area Chart component for AG Charts Enterprise.
 *
 * <p>
 * Builds a Range Area chart showing data as areas representing
 * a range between minimum and maximum values. Useful for displaying
 * confidence bands, temperature ranges, or any min-max paired time series.
 * </p>
 *
 * <p>
 * Example usage:
 * <pre>
 * new AgRangeAreaChart()
 *   .setSeries(new AgRangeAreaSeriesOptions<>()
 *     .setxKey("date")
 *     .setyLowKey("low")
 *     .setyHighKey("high"))
 *   .setData(rangeData);
 * </pre>
 * </p>
 *
 * @param <J> the self-referencing generic type
 */
public class AgRangeAreaChart<J extends AgRangeAreaChart<J>> extends AgChart<J> {
    private AgRangeAreaSeriesOptions<?> series;
    private AgFinancialChartOptions<?> options;

    /**
     * Creates the chart with the default component id <code>agRangeAreaChart</code>.
     */
    public AgRangeAreaChart() {
        this("agRangeAreaChart");
    }

    /**
     * Creates the chart with an explicit component id. The id names the websocket listeners that deliver the
     * options to the rendered <code>ag-charts</code> element, so it must be unique per chart on a page.
     *
     * @param id the component id
     */
    public AgRangeAreaChart(String id) {
        super(id);
    }

    /**
     * Sets the range area series configuration.
     *
     * @param series the range area series options
     * @return this instance for method chaining
     */
    public @org.jspecify.annotations.NonNull J setSeries(AgRangeAreaSeriesOptions<?> series) {
        this.series = series;
        return (J) this;
    }

    /**
     * Gets the range area series configuration.
     *
     * @return the series options, or null if not set
     */
    public AgRangeAreaSeriesOptions<?> getSeries() {
        return series;
    }

    /**
     * Sets the chart options configuration.
     *
     * @param options the chart options
     * @return this instance for method chaining
     */
    public @org.jspecify.annotations.NonNull J setOptions(AgFinancialChartOptions<?> options) {
        this.options = options;
        return (J) this;
    }

    /**
     * Gets the chart options configuration.
     *
     * @return the chart options, or null if not set
     */
    public AgFinancialChartOptions<?> getOptions() {
        return options;
    }

    /**
     * Builds and returns the initial chart configuration as a reactive Uni.
     *
     * @return a Uni emitting the configured AgChartOptions for this range area chart
     */
    @Override
    public Uni<AgChartOptions<?>> getInitialOptions(
            com.jwebmp.core.base.ajax.AjaxCall<?> call, com.jwebmp.core.base.ajax.AjaxResponse<?> response) {
        return Uni.createFrom().item(() -> {
            AgChartOptions<?> opts = new AgChartOptions<>();

            if (series != null) {
                java.util.List<com.jwebmp.plugins.agcharts.options.series.AgSeriesBaseOptions<?>> seriesList =
                        new java.util.ArrayList<>();
                seriesList.add(series);
                opts.setSeries(seriesList);
            }

            if (options != null) {
                if (options.getAxes() != null) {
                    opts.setAxes(options.getAxes());
                }
                if (options.getTooltip() != null) {
                    opts.setTooltip(options.getTooltip());
                }
                if (options.getLegend() != null) {
                    opts.setLegend(options.getLegend());
                }
                if (options.getBackground() != null) {
                    opts.setBackground(options.getBackground());
                }
                if (options.getTitle() != null) {
                    opts.setTitle(options.getTitle());
                }
                if (options.getSubtitle() != null) {
                    opts.setSubtitle(options.getSubtitle());
                }
                if (options.getAnimation() != null) {
                    opts.setAnimation(options.getAnimation());
                }
            }

            return opts;
        });
    }
}
