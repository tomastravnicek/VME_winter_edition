# HPE Morpheus VM Essentials — Winter Edition Plugin (v1.1.3)

> 🌐 **Jazyk / Language:** **Čeština** | [English](README.en.md)

> [!NOTE]
> **Neoficiální / komunitní „for fun“ projekt:** Tento plugin není oficiálním produktem společnosti Hewlett Packard Enterprise ani Morpheus Data. Vznikl jako sezónní sváteční zpestření UI pro radost administrátorů — používáte jej na vlastní uvážení (ideálně nejdříve v labu/testovacím prostředí).

Bohatá, ale stále vkusná zimní a vánoční nadstavba (**Nordic Frost & HPE Emerald**) pro standardní webové rozhraní **HPE Morpheus VM Essentials**.

Plugin **nemění** původní barevnou paletu ani rozložení dashboardů — přidává pouze lehkou CSS a JS vrstvu nad stávající rozhraní VME pomocí `AbstractGlobalUIComponentProvider`.

---

## ✨ Co přidává verze 1.1.0

1. **Vícerovinné hustší sněžení (`pointer-events: none`)**
   - 3 hloubkové vrstvy (jemný prašan v pozadí, detailní rotující 6cípé krystalky a měkké vločky v popředí, výchozí počet `95`, nastavitelný `0–220`).
   - Reakce na pohyb kurzoru — vločky kolem myši se jemně rozvíří.
   - Automatické přizpůsobení barvy pro tmavé i světlé motivy a pauza při skryté záložce.
2. **Bohatě zasněžené HPE logo a ledové rampouchy v horní liště**
   - Plastická SVG sněhová čepice s krystalky nad logem VME (na hover opadá jemný prach, na kliknutí sprška krystalků).
   - Průsvitné rampouchy pod spodní hranou horní lišty.
3. **Rozšířené efekty na tlačítkách**
   - Primární tlačítka (`.btn-primary`, `.btn-success`, `.btn-info`, `.btn-emerald`, `QuickNav`) dostávají plastickou sněhovou čepici s krápníčky, diagonální **ledový shimmer odlesk** na hover (i periodicky), ledovou záři okraje, jemné zachvění čepice, opadání vloček při najetí a **krystalové jiskření při kliknutí**.
   - Sekundární tlačítka (`.btn-default`, `.btn-secondary`, `.btn-outline`) mají jemný horní sněhový lem a chladivý hover efekt.
4. **Námraza na kartách a panelech**
   - Karty a panely (`.panel`, `.card`, `.kpi-card`, `.widget`, `.modal-content`) mají jemný ledový odlesk horní hrany.
5. **Sněhová závěj, 3vagónkový Vánoční expres & panáček**
   - Zvlněná sněhová závěj po spodním okraji obrazovky.
   - Delší vánoční souprava (lokomotiva s kouřící párou + osobní vůz + vůz se stromečkem a dárky + HPE Emerald vůz).
   - Panáček v pravém dolním rohu odhazuje ze závěje reálné sněhové hrudky do vzduchu (kliknutím spustíte turbo úklid).
6. **Klávesové zkratky a myšové efekty (mimo textová pole)**
   - `Shift + S` nebo napsání slova `snow` / `snih` / `vanoce`: silná sněhová vánice přes obrazovku.
   - `Shift + T`: okamžitý průjezd vánočního expresu.
   - `Shift + F`: hromadná vlna ledového třpytu a jiskření přes všechna tlačítka na stránce.
   - `Alt + Klik` kdekoli na stránce: sněhový ohňostroj krystalků.
7. **Osobní přepínač pro každého administrátora**
   - V horní liště tlačítko `❄ Winter Edition` přepíná **Winter Edition** (plná) → **Subtle Frost** (jemná) → **Winter: Off** (vypnuto) (`localStorage`).

---

## 📦 Sestavení a nasazení `.jar`

```bash
./build-plugin.sh
```

Výsledný balíček:

```text
build/libs/morpheus-winter-edition-plugin-1.1.3-all.jar
```

Import do HPE VME provedete v **Administration → Integrations → Plugins → + ADD** nahráním tohoto `.jar` souboru.
