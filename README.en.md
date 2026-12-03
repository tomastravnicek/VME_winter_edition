# HPE Morpheus VM Essentials — Winter Edition Plugin (v1.1.3)

> 🌐 **Language:** **English** | [Čeština](README.md)

> [!NOTE]
> **Unofficial / Community "For Fun" Project:** This plugin is not an official Hewlett Packard Enterprise or Morpheus Data product. It was created purely as a seasonal holiday UI enhancement for fun — use it at your own discretion (ideally try it in a lab or test environment first).

A rich yet tasteful winter and holiday UI overlay (**Nordic Frost & HPE Emerald**) for the standard **HPE Morpheus VM Essentials (VME)** web interface.

The plugin **does not alter** the original color palette or dashboard layout — it injects a lightweight CSS and JavaScript layer over the existing VME UI via `AbstractGlobalUIComponentProvider`.

---

## ✨ Features

1. **Multi-Layer Interactive Snowfall (`pointer-events: none`)**
   - 3 depth layers (fine background powder, rotating 6-point ice crystals, and soft foreground flakes; default count `95`, configurable `0–220`).
   - Reacts to cursor movement by gently swirling nearby snowflakes.
   - Automatically adapts colors for dark and light themes and pauses when the browser tab is hidden.

2. **Snow-Capped HPE Logo & Header Icicles**
   - Layered SVG snow cap with ice crystals anchored to the VME/HPE logo across viewport resizes, zoom levels, and responsive breakpoints (gentle snow dust on hover, crystal burst on click).
   - Translucent icicle fringe along the bottom edge of the top navigation bar.

3. **Frosted Buttons & Ice Shimmer**
   - Primary buttons (`.btn-primary`, `.btn-success`, `.btn-info`, `.btn-emerald`, `QuickNav`) receive a snow cap with mini icicles, a diagonal ice shimmer sweep on hover (and periodically), subtle border glow, cap wiggle, falling snow dust on hover, and a crystal spark burst on click.
   - Secondary buttons (`.btn-default`, `.btn-secondary`, `.btn-outline`) get a subtle frosted top rim and cool hover highlight.

4. **Card & Panel Frost Glow**
   - Cards, panels, KPI cards, widgets, and modals (`.panel`, `.card`, `.kpi-card`, `.widget`, `.modal-content`) feature a subtle icy top highlight.

5. **Bottom Snow Drift, Holiday Express Train & Snow Shoveler**
   - Wavy snow drift along the bottom edge of the screen.
   - 4-part Holiday Express train (steam locomotive + passenger coach + Christmas tree & gifts flatbed + HPE Emerald coach) periodically crossing along the bottom drift.
   - Interactive snow shoveler character in the bottom-right corner tossing snow clumps (click for turbo snow clearing).

6. **Keyboard & Mouse Effects (ignored inside input fields)**
   - `Shift + S` or typing `snow` / `snih` / `vanoce`: triggers a strong winter blizzard across the screen.
   - `Shift + T`: immediately launches the Holiday Express train.
   - `Shift + F`: triggers an ice shimmer wave across all buttons on the page.
   - `Alt + Click` anywhere on the page: crystal firework burst.

7. **Per-User Header Toggle**
   - Each logged-in administrator has a `❄ Winter Edition` toggle button in the top bar to switch between **Winter Edition** (full) → **Subtle Frost** → **Winter: Off** (saved per browser in `localStorage`).

---

## ⚙️ Plugin Configuration (VME Admin)

All options can be configured in **Administration → Integrations → Plugins → HPE VM Essentials - Winter Edition (Nordic Frost)**:

| Setting Code | Option Label | Default | Description |
| --- | --- | --- | --- |
| `winter-enabled` | Enable Winter Edition | `true` | Global switch for all winter effects across VME. |
| `winter-auto-season` | Auto Season Window | `false` | When enabled, effects appear automatically only between Dec 1 and Jan 6. |
| `winter-snow-intensity` | Snowflake Count | `95` | Number of falling snowflakes (`0–220`; `0` disables snowfall). |
| `winter-snow-logo` | Snowy HPE Logo | `true` | Adds the snow cap to the header logo. |
| `winter-snow-buttons` | Frosted Primary Buttons | `true` | Adds snow caps, shimmer, and click bursts to buttons. |
| `winter-frost-glow` | Frost Glow & Panels | `true` | Adds card/panel frost highlights and header icicles. |
| `winter-snow-accumulation` | Snow Accumulation Drift | `true` | Displays the wavy snow drift at the bottom of the screen. |
| `winter-enable-train` | Holiday Train | `true` | Enables the Holiday Express train along the bottom edge. |
| `winter-train-interval` | Train Interval Seconds | `60` | How often the train crosses (`15–600` seconds). |
| `winter-enable-shoveler` | Snow Shoveler Character | `true` | Shows the interactive snow shoveler in the bottom-right corner. |
| `winter-enable-keyboard-fx` | Keyboard & Mouse Snow FX | `true` | Enables `Shift+S/T/F`, `snow`/`snih`/`vanoce`, and `Alt+Click` effects. |
| `winter-allow-user-toggle` | Allow Per-User Header Toggle | `true` | Displays the `❄ Winter Edition` toggle button in the top header bar. |

---

## 🖥️ Local Interactive UI Preview

To preview the snow cap, icicles, frosted buttons, Holiday Express, shoveler, and dark/light modes directly in a browser without deploying to VME, open:

```text
preview-winter-ui.html
```

---

## 📦 Building & Deploying the `.jar`

### Prerequisites

- **JDK 11+** (or local **Gradle**, or **Docker** with `gradle:8.5-jdk11`)
- **HPE Morpheus VM Essentials** `6.0.0+` (uses `com.morpheusdata:morpheus-plugin-api:1.2.6`)

### Build

```bash
./build-plugin.sh
```

The compiled plugin package will be generated at:

```text
build/libs/morpheus-winter-edition-plugin-1.1.3-all.jar
./morpheus-winter-edition-plugin-1.1.3-all.jar
```

### Deploy to HPE Morpheus VM Essentials

1. Log in to **HPE Morpheus VM Essentials**.
2. Go to **Administration → Integrations → Plugins**.
3. Click **+ ADD** (or **Upload File**).
4. Upload `morpheus-winter-edition-plugin-1.1.3-all.jar`.
5. The plugin activates immediately without restarting the appliance.
