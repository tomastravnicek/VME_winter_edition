package com.hpe.morpheus.winter

import com.morpheusdata.core.AbstractGlobalUIComponentProvider
import com.morpheusdata.core.MorpheusContext
import com.morpheusdata.core.Plugin
import com.morpheusdata.model.Account
import com.morpheusdata.model.ContentSecurityPolicy
import com.morpheusdata.model.User
import com.morpheusdata.views.HTMLResponse
import com.morpheusdata.views.ViewModel
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import groovy.util.logging.Slf4j

/**
 * Global UI Provider that overlays the enhanced Winter Edition (v1.1.0) effects onto
 * the standard HPE Morpheus VM Essentials web UI.
 */
@Slf4j
class WinterEditionGlobalUIProvider extends AbstractGlobalUIComponentProvider {

    Plugin plugin
    MorpheusContext morpheusContext

    WinterEditionGlobalUIProvider(Plugin plugin, MorpheusContext morpheusContext) {
        this.plugin = plugin
        this.morpheusContext = morpheusContext
    }

    @Override
    MorpheusContext getMorpheus() {
        return this.morpheusContext
    }

    @Override
    Plugin getPlugin() {
        return this.plugin
    }

    @Override
    String getCode() {
        return 'winter-edition-global-ui'
    }

    @Override
    String getName() {
        return 'HPE Winter Edition Global UI Provider'
    }

    @Override
    Boolean show(User user, Account account) {
        return true
    }

    private static boolean asBoolean(Object raw, boolean defaultVal) {
        if (raw == null) return defaultVal
        String val = raw.toString().trim().toLowerCase()
        if (!val) return defaultVal
        return (val == 'true' || val == 'on' || val == '1' || val == 'yes')
    }

    private static int asInt(Object raw, int defaultVal, int minVal, int maxVal) {
        if (raw == null) return defaultVal
        try {
            int parsed = Integer.parseInt(raw.toString().trim())
            return Math.max(minVal, Math.min(maxVal, parsed))
        } catch (Exception ignored) {
            return defaultVal
        }
    }

    static Map<String, Object> loadPluginConfig(Plugin plugin, MorpheusContext morpheusContext) {
        Map<String, Object> cfg = [
            enabled               : true,
            autoSeasonOnly        : false,
            snowIntensity         : 95,
            enableSnowLogo        : true,
            enableSnowButtons     : true,
            enableFrostGlow       : true,
            enableSnowAccumulation: true,
            enableTrain           : true,
            trainIntervalSeconds  : 60,
            enableShoveler        : true,
            enableKeyboardFx      : true,
            allowUserToggle       : true
        ]
        try {
            String settingsJson = morpheusContext.getSettings(plugin).blockingGet()
            if (settingsJson) {
                def parsed = new JsonSlurper().parseText(settingsJson)
                if (parsed instanceof Map) {
                    cfg.enabled = asBoolean(parsed.enabled, true)
                    cfg.autoSeasonOnly = asBoolean(parsed.autoSeasonOnly, false)
                    cfg.snowIntensity = asInt(parsed.snowIntensity, 95, 0, 220)
                    cfg.enableSnowLogo = asBoolean(parsed.enableSnowLogo, true)
                    cfg.enableSnowButtons = asBoolean(parsed.enableSnowButtons, true)
                    cfg.enableFrostGlow = asBoolean(parsed.enableFrostGlow, true)
                    cfg.enableSnowAccumulation = asBoolean(parsed.enableSnowAccumulation, true)
                    cfg.enableTrain = asBoolean(parsed.enableTrain, true)
                    cfg.trainIntervalSeconds = asInt(parsed.trainIntervalSeconds, 60, 15, 600)
                    cfg.enableShoveler = asBoolean(parsed.enableShoveler, true)
                    cfg.enableKeyboardFx = asBoolean(parsed.enableKeyboardFx, true)
                    cfg.allowUserToggle = asBoolean(parsed.allowUserToggle, true)
                }
            }
        } catch (Exception e) {
            log.debug("Using default Winter Edition plugin config: ${e.message}")
        }
        return cfg
    }

    @Override
    HTMLResponse renderTemplate(User user, Account account) {
        ViewModel<Map<String, Object>> model = new ViewModel<>()

        Map<String, Object> cfg = loadPluginConfig(this.plugin, this.morpheusContext)
        String jsonStr = JsonOutput.toJson(cfg)
        String configB64 = Base64.encoder.encodeToString(jsonStr.getBytes('UTF-8'))

        model.object = [
            configB64: configB64
        ]
        return getRenderer().renderTemplate('hbs/winterEditionGlobalComponent', model)
    }

    @Override
    ContentSecurityPolicy getContentSecurityPolicy() {
        return new ContentSecurityPolicy()
    }
}
