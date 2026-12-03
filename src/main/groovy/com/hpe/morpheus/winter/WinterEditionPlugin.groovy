package com.hpe.morpheus.winter

import com.morpheusdata.core.Plugin
import com.morpheusdata.model.OptionType
import com.morpheusdata.model.Permission
import com.morpheusdata.views.HandlebarsRenderer
import groovy.util.logging.Slf4j

/**
 * Main entry point for HPE Morpheus VM Essentials - Winter Edition Plugin (v1.1.0).
 *
 * Adds an enhanced, snow-rich "Nordic Frost & HPE Emerald" seasonal overlay on top
 * of the standard VME web UI without changing original brand colors or layout.
 */
@Slf4j
class WinterEditionPlugin extends Plugin {

    @Override
    String getCode() {
        return 'morpheus-winter-edition-plugin'
    }

    @Override
    void initialize() {
        this.setName('HPE VM Essentials - Winter Edition (Nordic Frost)')
        this.setDescription('Zimní a vánoční vrstva nad standardním HPE VME: sněžení, rampouchy, zasněžené logo i tlačítka, vláček, panáček a klávesové efekty.')
        this.setAuthor('HPE Morpheus VM Essentials')

        this.setRenderer(new HandlebarsRenderer('renderer', this.classLoader ?: this.getClass().getClassLoader()))

        WinterEditionGlobalUIProvider globalUIProvider = new WinterEditionGlobalUIProvider(this, this.morpheus)
        this.pluginProviders.put(globalUIProvider.code, globalUIProvider)

        this.settings << new OptionType(
            name: 'Enable Winter Edition',
            code: 'winter-enabled',
            fieldName: 'enabled',
            displayOrder: 10,
            fieldLabel: 'Aktivovat zimní edici VME',
            helpText: 'Globální vypínač zimních efektů napříč celým rozhraním VME.',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'true'
        )

        this.settings << new OptionType(
            name: 'Auto Season Window',
            code: 'winter-auto-season',
            fieldName: 'autoSeasonOnly',
            displayOrder: 20,
            fieldLabel: 'Automaticky jen v zimním období (1. 12. – 6. 1.)',
            helpText: 'Pokud je zapnuto, efekty se samy zobrazí pouze mezi 1. prosincem a 6. lednem.',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'false'
        )

        this.settings << new OptionType(
            name: 'Snowflake Count',
            code: 'winter-snow-intensity',
            fieldName: 'snowIntensity',
            displayOrder: 30,
            fieldLabel: 'Počet padajících vloček (0–220)',
            helpText: 'Výchozí hodnota 95 pro bohaté vícerovinné sněžení (krystalky + jemný prašan). Hodnota 0 sníh vypne.',
            required: false,
            inputType: OptionType.InputType.NUMBER,
            defaultValue: '95'
        )

        this.settings << new OptionType(
            name: 'Snowy HPE Logo',
            code: 'winter-snow-logo',
            fieldName: 'enableSnowLogo',
            displayOrder: 40,
            fieldLabel: 'Bohatě zasněžené HPE logo a ledová hlavička',
            helpText: 'Přidá přes logo v horní liště bohatší sněhovou čepici s krystalky a jemné rampouchy pod lištou.',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'true'
        )

        this.settings << new OptionType(
            name: 'Frosted Primary Buttons',
            code: 'winter-snow-buttons',
            fieldName: 'enableSnowButtons',
            displayOrder: 50,
            fieldLabel: 'Zasněžená tlačítka s ledovým třpytem a sprškou vloček',
            helpText: 'Přidá bohatší sněhové čepice, ledový lesk na hover, opadávání sněhu a krystalové jiskření při kliknutí.',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'true'
        )

        this.settings << new OptionType(
            name: 'Frost Glow & Panels',
            code: 'winter-frost-glow',
            fieldName: 'enableFrostGlow',
            displayOrder: 55,
            fieldLabel: 'Námraza na kartách, panelech a rampouchy v horní liště',
            helpText: 'Jemný bílý poprašek na horní hraně karet/widgetů a průsvitné rampouchy pod horní lištou.',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'true'
        )

        this.settings << new OptionType(
            name: 'Snow Accumulation Drift',
            code: 'winter-snow-accumulation',
            fieldName: 'enableSnowAccumulation',
            displayOrder: 58,
            fieldLabel: 'Sněhová závěj na spodním okraji obrazovky',
            helpText: 'Vykreslí jemnou zvlněnou vrstvu sněhu po celé spodní hraně okna.',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'true'
        )

        this.settings << new OptionType(
            name: 'Holiday Train',
            code: 'winter-enable-train',
            fieldName: 'enableTrain',
            displayOrder: 60,
            fieldLabel: 'Vánoční expres na spodní hraně (lokomotiva + 3 vagónky)',
            helpText: 'Vánoční souprava v barvách HPE s teplými světýlky a kouřící párou projíždějící po spodní závěji.',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'true'
        )

        this.settings << new OptionType(
            name: 'Train Interval Seconds',
            code: 'winter-train-interval',
            fieldName: 'trainIntervalSeconds',
            displayOrder: 70,
            fieldLabel: 'Interval průjezdu vláčku (sekundy)',
            helpText: 'Jak často vláček projede po spodní liště (výchozí: 60 sekund, minimum 15 s).',
            required: false,
            inputType: OptionType.InputType.NUMBER,
            defaultValue: '60'
        )

        this.settings << new OptionType(
            name: 'Snow Shoveler Character',
            code: 'winter-enable-shoveler',
            fieldName: 'enableShoveler',
            displayOrder: 80,
            fieldLabel: 'Panáček odhrabující sníh v pravém dolním rohu',
            helpText: 'Interaktivní správce v rohu obrazovky, který odhazuje sněhové hrudky do vzduchu.',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'true'
        )

        this.settings << new OptionType(
            name: 'Keyboard & Mouse Snow FX',
            code: 'winter-enable-keyboard-fx',
            fieldName: 'enableKeyboardFx',
            displayOrder: 90,
            fieldLabel: 'Klávesové zkratky a Alt+Klik efekty',
            helpText: 'Shift+S (vánice), Shift+T (vláček), Shift+F (třpyt tlačítek), slovo "snow"/"vanoce", Alt+Klik ohňostroj krystalků.',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'true'
        )

        this.settings << new OptionType(
            name: 'Allow Per-User Header Toggle',
            code: 'winter-allow-user-toggle',
            fieldName: 'allowUserToggle',
            displayOrder: 100,
            fieldLabel: 'Zobrazit přepínač "Zimní režim" v horní liště',
            helpText: 'Každý přihlášený uživatel si může zimní vrstvu jedním klikem přepnout (Plná / Jemná / Vypnuto).',
            required: false,
            inputType: OptionType.InputType.CHECKBOX,
            defaultValue: 'true'
        )

        log.info("HPE VM Essentials - Winter Edition Plugin v${this.version} initialized.")
    }

    @Override
    List<Permission> getPermissions() {
        Permission perm = Permission.build(
            'HPE Winter Edition UI',
            'winter-edition-permissions',
            [Permission.AccessType.none, Permission.AccessType.read, Permission.AccessType.full]
        )
        return [perm]
    }

    @Override
    void onDestroy() {
        log.info("HPE VM Essentials - Winter Edition Plugin destroyed.")
    }
}
