import { signal } from '@preact/signals'
import { useState } from 'preact/hooks'
import { TimingFields } from '../components/timing-fields'
import type { SetType, TemplateItem } from '../domain/app-data'
import {
  setTypeLabels,
  templateItemFor,
  timingFrom,
  timingText,
  type TimingText,
} from '../domain/exercise'
import { closePage, isLeaving, openPage, pageHref } from '../router'
import { store } from '../store'
import type { DeepReadonly } from '../store/create-store'

// key : identité d'une ligne à l'écran, pour retirer celle que l'on a choisie.
type DraftSet = { key: string; type: SetType }
type DraftItem = { key: string; exerciseId: string; sets: DraftSet[]; timing: TimingText }
type Draft = { id: string | null; name: string; items: DraftItem[] }

// Hors du composant : survit au passage par le formulaire d'exercice.
const draft = signal<Draft | null>(null)

export const resetDraft = () => {
  draft.value = null
}

const draftItem = (item: DeepReadonly<TemplateItem>, key: string): DraftItem => ({
  key,
  exerciseId: item.exerciseId,
  sets: item.setTypes.map((type, index) => ({ key: String(index), type })),
  timing: timingText(item),
})

function storedDraft(id: string | null): Draft | null {
  if (id === null) return { id, name: '', items: [] }
  const template = store.data.value.templates.find((t) => t.id === id)
  if (!template) return null
  const items = template.items.map((item, index) => draftItem(item, String(index)))
  return { id, name: template.name, items }
}

function withExercise(current: Draft, exerciseId: string): Draft {
  const exercise = store.data.peek().exercises.find((e) => e.id === exerciseId)
  if (!exercise) return current
  const item = draftItem(templateItemFor(exercise), crypto.randomUUID())
  return { ...current, items: [...current.items, item] }
}

/** Exercice créé depuis la séance en cours de saisie. */
export function addToDraft(exerciseId: string) {
  if (draft.peek()) draft.value = withExercise(draft.peek()!, exerciseId)
}

export function TemplateEditor({ id }: { id: string | null }) {
  const [incomplete, setIncomplete] = useState(false)
  const { exercises } = store.data.value
  const readOnly = store.readOnly.value
  // Séance supprimée entre-temps (autre fenêtre) : l'enregistrer la recréerait.
  const deleted = id !== null && !store.data.value.templates.some((t) => t.id === id)
  const current = deleted ? null : draft.value?.id === id ? draft.value : storedDraft(id)

  if (!current) {
    return (
      <>
        <p>Séance introuvable.</p>
        <button type="button" onClick={closePage}>
          Retour
        </button>
      </>
    )
  }

  const update = (changes: Partial<Draft>) => {
    draft.value = { ...current, ...changes }
  }
  const updateItem = (key: string, changes: Partial<DraftItem>) =>
    update({ items: current.items.map((i) => (i.key === key ? { ...i, ...changes } : i)) })

  // Un exercice supprimé entre-temps n'est plus affiché ni enregistré.
  const lines = current.items.flatMap((item) => {
    const exercise = exercises.find((e) => e.id === item.exerciseId)
    return exercise ? [{ item, exercise }] : []
  })

  function chooseExercise(select: HTMLSelectElement) {
    const value = select.value
    select.value = ''
    if (value === 'create') {
      draft.value = current
      openPage(pageHref.exerciseForTemplate)
    } else draft.value = withExercise(current!, value)
  }

  // Brouillon abandonné : revenir sur la page ne doit pas le rouvrir.
  function leave() {
    closePage()
    resetDraft()
  }

  function save() {
    if (isLeaving()) return
    if (current!.name.trim() === '') {
      setIncomplete(true)
      return
    }
    const savedId = store.saveTemplate({
      id: id ?? undefined,
      name: current!.name,
      items: lines.map(({ item, exercise }) => ({
        exerciseId: exercise.id,
        setTypes: item.sets.map((s) => s.type),
        ...timingFrom(item.timing, exercise),
      })),
    })
    if (savedId !== undefined) leave()
  }

  return (
    <>
      <h1>{id === null ? 'Nouvelle séance' : 'Modifier la séance'}</h1>
      <fieldset disabled={readOnly}>
        <label class="field">
          Nom
          <input
            type="text"
            autocomplete="off"
            value={current.name}
            onInput={(e) => update({ name: e.currentTarget.value })}
          />
        </label>

        <ul class="list">
          {lines.map(({ item, exercise }) => (
            <li key={item.key}>
              <h3>{exercise.name}</h3>
              {item.sets.map((set, index) => (
                <div key={set.key} class="set">
                  {index + 1}
                  <select
                    aria-label={`Type de la série ${index + 1}`}
                    value={set.type}
                    onChange={(e) => {
                      const type = e.currentTarget.value as SetType
                      updateItem(item.key, {
                        sets: item.sets.map((s) => (s.key === set.key ? { ...s, type } : s)),
                      })
                    }}
                  >
                    {Object.entries(setTypeLabels).map(([type, label]) => (
                      <option key={type} value={type}>
                        {label}
                      </option>
                    ))}
                  </select>
                  <button
                    type="button"
                    aria-label={`Retirer la série ${index + 1}`}
                    onClick={() =>
                      updateItem(item.key, { sets: item.sets.filter((s) => s.key !== set.key) })
                    }
                  >
                    ×
                  </button>
                </div>
              ))}
              <button
                type="button"
                class="wide"
                onClick={() =>
                  updateItem(item.key, {
                    sets: [...item.sets, { key: crypto.randomUUID(), type: 'normal' }],
                  })
                }
              >
                Ajouter une série
              </button>
              <TimingFields
                value={item.timing}
                fallback={timingText(exercise)}
                onChange={(timing) => updateItem(item.key, { timing })}
              />
              <div class="actions">
                <button
                  type="button"
                  onClick={() => update({ items: current.items.filter((i) => i.key !== item.key) })}
                >
                  Retirer l’exercice
                </button>
              </div>
            </li>
          ))}
        </ul>

        <label class="field">
          Ajouter un exercice
          <select value="" onChange={(e) => chooseExercise(e.currentTarget)}>
            <option value="" disabled>
              Choisir…
            </option>
            {exercises.map((e) => (
              <option key={e.id} value={e.id}>
                {e.name}
              </option>
            ))}
            <option value="create">Créer un exercice</option>
          </select>
        </label>
      </fieldset>
      {incomplete && (
        <p class="error" role="alert">
          Le nom est obligatoire.
        </p>
      )}
      <div class="actions">
        <button type="button" onClick={leave}>
          Annuler
        </button>
        <button type="button" class="primary" disabled={readOnly} onClick={save}>
          Enregistrer
        </button>
      </div>
    </>
  )
}
