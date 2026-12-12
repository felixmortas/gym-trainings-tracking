# Reconciliation review: ARCHITECTURE-SPINE.md against its inputs

Date: 2026-12-12
Inputs: `docs/muscu-app-initial-specs.md`, `README.md`, `CLAUDE.md`, `.memlog.md`. Screen layout is out of scope. The spine was not edited.

## Verdict

**Solid, with fixes needed before it leaves `draft`.** The logged decisions landed almost completely and the stack is coherent. There is one possible hole in the data model (set values on a séance), one ambiguity that breaks the report's "total" counts, one dropped constraint (origin host), and several rules tagged `[ADOPTED]` with no trace of a user decision.

## (a) Requirements and decisions that did not land or are contradicted

### A1. High: a séance cannot hold set values (to confirm with the user)

- `TemplateItem = { exerciseId; setTypes: SetType[]; tempo; restSec }` has no kg, reps or duration.
- Spec, "Règles de fonctionnement": "La séance fixe le nombre de séries ; le prévisionnel **prend le dessus** dès que l'exercice a été fait une fois." This implies the séance supplies something that is shown until history exists.
- The spec also has a "Série" variable block (type, kg, reps, durée), listed under the séance editor's "Séries", and the unilateral example says "4 séries de 12".
- As modelled, the first run of any exercise shows empty fields and "4 x 12" cannot be written down. The memlog has no decision to drop targets.
- The other reading (the séance fixes only the count and types) is possible, so ask.
- **Fix:** either `sets: { type: SetType; target?: Values }[]` in `TemplateItem`, with AD-5 stating the fallback (prévisionnel, else target), or one explicit line "une séance ne porte pas de valeurs cibles" confirmed by the user.

### A2. High: "Seuls les côtés réalisés comptent" versus the report's totals

- The spec's report needs "Exercices réalisés / Exercices totaux" and "Séries réalisées / séries totales enregistrées".
- AD-6 states "Seuls les côtés réalisés comptent" with no scope. It defines how a performed set counts, not how the denominator counts.
- Two stories could disagree on whether an unchecked set, a warm-up, or a unilateral pair is in the total.
- **Fix:** add "Les totaux comptent toutes les séries enregistrées (paire = 1, échauffement exclu ou non : à confirmer) ; réalisés, tonnage et muscles ne comptent que le réalisé."

### A3. Medium: AD-8 fixes the port but not the host

- Memlog constraint: "changer le port **ou l'hôte** les rend invisibles". CLAUDE.md and README step 6 use `localhost:4173`.
- AD-8 only says port 4173 with `strictPort`. README also says `npm run preview` serves on `http://127.0.0.1:4173`, which is a different origin with separate, empty data.
- **Fix:** AD-8: "L'app s'ouvre et s'installe uniquement sur `http://localhost:4173` (jamais `127.0.0.1`)."

### A4. Low: out-of-scope list is absent

- Spec and memlog exclude supersets, accounts and sync, a supplied exercise catalogue, and notifications. The spine never says so (only sound and vibration are excluded, in AD-7).
- **Fix:** one "Hors périmètre" line under Deferred.

### A5. Low: README follow-up is incomplete

- Deferred lists Node 18 and `calc.test.ts`. It misses the `127.0.0.1` line (A3). "Les mises à jour demandent de ... recharger la page" should also be checked against auto-update mode.
- The README calls the icon "Muscu"; the spine and memlog call the app "epilog". The manifest name is not fixed anywhere.
- **Fix:** extend the Deferred README line, and state the manifest name once.

### What did land

Single versioned document, no derived storage, history snapshot with `exercise.id` and bodyweight, prévisionnel matching by type, rank and side, fill-on-check, exercise deletion, notation and tonnage rules including the dumbbell x2 and `poids unique`, unilateral counting, timestamp-based timer, resume after closing, no editing of séances from a workout, export/import, French UI, minimal tests with the manual checklist. All other spec fields are representable.

## (b) Asserted `[ADOPTED]` without a matching decision in the memlog

All nine ADs carry the tag. The memlog may be terser than the conversation, so treat these as "confirm or untag". None looks unreasonable.

| Where | Not found in the memlog | Note |
| --- | --- | --- |
| AD-2 | Unreadable or unknown version: write nothing, offer raw export | New behaviour with UI to build |
| AD-2 | Visible error on write failure | The memlog only names write failure as a condition for revisiting IndexedDB |
| AD-2 | Reload on the `storage` event (app open twice) | |
| AD-2 | `navigator.storage.persist()` at startup | |
| AD-3 | The whole TypeScript schema, including what it omits (A1) | The memlog decides the principles, not the shape |
| AD-5 | No prévisionnel when notation or laterality differs; rank counted over the whole workout; only workouts earlier than the displayed one | Edge-case choices |
| AD-6 | Warm-up excluded from **all** set counters | The memlog and spec say effective sets and tonnage only; this affects A2 |
| AD-6 | `kg >= 0` in `weight_reps`; absent value = 0; "Exercice réalisé = au moins un côté" (so a warm-up alone counts) | The absent-bodyweight case follows from this: lifted mass becomes the added load only |
| AD-1 | Storage key `epilog` | Trivial, but permanent once data exists |

The other ADs' core content (AD-4, AD-7, AD-8, AD-9) traces to logged decisions or constraints.

## (c) Technology versions

Re-checked with `npm view` on 2026-12-12: preact 11.3.0, @preact/signals 2.12.0, typescript 7.0.2, vite 8.4.2, @preact/preset-vite 2.10.6, vite-plugin-pwa 2.0.0, vitest 5.1.2. The spine's table matches. A lockfile-only install of these ranges in a scratch directory resolved without peer conflicts (resolution only; nothing was built or run).

- **Low: the Node range is too wide.** Vite 8.4 needs `^20.19.0 || >=22.12.0`, but Vitest 5.1 needs `^22.12.0 || ^24.0.0 || >=26.0.0`. "≥ 22.12" admits Node 23 and 25, which Vitest excludes. The dev machine (22.19.0) is fine. **Fix:** write `^22.12 || ^24 || >=26`.
- **Conflict with an input:** README says Node 18 or later. Already noted in Deferred; the replacement should be the range above.
