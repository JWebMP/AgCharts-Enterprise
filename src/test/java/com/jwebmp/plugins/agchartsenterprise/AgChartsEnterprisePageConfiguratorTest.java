package com.jwebmp.plugins.agchartsenterprise;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.boot.NgBootImportReference;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.plugins.agcharts.AgChartsPageConfigurator;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AgChartsEnterprisePageConfiguratorTest {

    private static Map<String, String> deps(Class<?> type) {
        Map<String, String> map = new HashMap<>();
        for (TsDependency d : type.getAnnotationsByType(TsDependency.class)) {
            map.put(d.value(), d.version());
        }
        return map;
    }

    @Test
    void enterprisePluginContributesTheCommercialPackageAtTheTargetedMajor() {
        Map<String, String> deps = deps(AgChartsEnterprisePageConfigurator.class);
        assertEquals(Map.of("ag-charts-enterprise", "^14.3.0"), deps);
        assertEquals("14.3.0", AgChartsEnterprisePageConfigurator.class
                .getAnnotation(PluginInformation.class).pluginVersion());
    }

    @Test
    void enterprisePackageHasExactlyOneDeclaringModuleAndTheCommunityVersionsAgree() {
        // agcharts (community) must not declare the commercial package; otherwise the first scanned declaration
        // would silently win when community and enterprise ranges drift apart.
        Map<String, String> community = deps(AgChartsPageConfigurator.class);
        assertFalse(community.containsKey("ag-charts-enterprise"), community.toString());

        String enterpriseMajor = deps(AgChartsEnterprisePageConfigurator.class).get("ag-charts-enterprise");
        community.forEach((name, version) ->
                assertEquals(enterpriseMajor, version, name + " must stay on the same AG Charts release as the enterprise package"));
    }

    @Test
    void combinedBootImportsUseOneSourcePerLocalName() {
        Map<String, String> sources = new HashMap<>();
        for (var plugin : java.util.List.of(AgChartsPageConfigurator.class, AgChartsEnterprisePageConfigurator.class)) {
            for (var ref : plugin.getAnnotationsByType(NgBootImportReference.class)) {
                String localName = ref.value().replaceFirst("^.* as ", "");
                sources.putIfAbsent(localName, ref.reference());
                assertEquals(sources.get(localName), ref.reference(), "Conflicting import for " + localName);
            }
        }
        assertEquals("ag-charts-community", sources.get("AgChartsModuleRegistry"));
    }

    @Test
    void registersEnterpriseModuleAndAngularModuleAtBoot() {
        NgBootImportReference[] refs = AgChartsEnterprisePageConfigurator.class
                .getAnnotationsByType(NgBootImportReference.class);
        Map<String, String> byName = new HashMap<>();
        Arrays.stream(refs).forEach(r -> byName.put(r.value(), r.reference()));
        assertEquals("ag-charts-enterprise", byName.get("AgChartsEnterpriseModule"));
        assertEquals("ag-charts-angular", byName.get("AgChartsModule"));
        // AG Charts 11+ refuses to create a chart until a module bundle is registered (found by the browser check on the community plugin)
        assertEquals("ag-charts-enterprise", byName.get("AllEnterpriseModule as AgChartsAllEnterpriseModule"));
        assertEquals("ag-charts-community", byName.get("ModuleRegistry as AgChartsModuleRegistry"));
        com.jwebmp.core.base.angular.client.annotations.boot.NgBootConstructorBody body = AgChartsEnterprisePageConfigurator.class
                .getAnnotation(com.jwebmp.core.base.angular.client.annotations.boot.NgBootConstructorBody.class);
        assertEquals("AgChartsModuleRegistry.registerModules([AgChartsAllEnterpriseModule]);", body.value());
    }

    @Test
    void configureLeavesThePageUntouchedAndLicenceKeyDefaultsToEmpty() {
        Page<?> page = new Page<>();
        AgChartsEnterprisePageConfigurator configurator = new AgChartsEnterprisePageConfigurator();
        assertSame(page, configurator.configure(page));
        assertTrue(configurator.enabled());
        assertEquals("", AgChartsEnterprisePageConfigurator.getAG_CHARTS_LICENSE_KEY());
    }
}
