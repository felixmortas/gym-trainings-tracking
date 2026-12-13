import { signal } from '@preact/signals'
import { useState } from 'preact/hooks'
import { ExercisePicker } from '../components/exercise-picker'
import { IconButton } from '../components/icon-button'
import { SetTypeField } from '../components/set-type-field'
import { TimingFields } from '../components/timing-fields'
import type { SetType, TemplateItem } from '../domain/app-data'
import {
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

  // Échange deux exercices voisins parmi ceux affichés.
  function move(index: number, offset: -1 | 1) {
    const items = lines.map((line) => line.item)
    ;[items[index], items[index + offset]] = [items[index + offset]!, items[index]!]
    update({ items })
  }

  function createExercise() {
    draft.value = current
    openPage(pageHref.exerciseForTemplate)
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

        <ul class="list exercises">
          {lines.map(({ item, exercise }, position) => (
            <li key={item.key}>
              <div class="title-row">
                <IconButton
                  icon="delete"
                  label={`Retirer l’exercice ${exercise.name}`}
                  onClick={() => update({ items: current.items.filter((i) => i.key !== item.key) })}
                />
                <h3>{exercise.name}</h3>
                <IconButton
                  icon="up"
                  label={`Monter ${exercise.name}`}
                  disabled={position === 0}
                  onClick={() => move(position, -1)}
                />
                <IconButton
                  icon="down"
                  label={`Descendre ${exercise.name}`}
                  disabled={position === lines.length - 1}
                  onClick={() => move(position, 1)}
                />
              </div>
              {item.sets.map((set, index) => (
                <div key={set.key} class="set">
                  <IconButton
                    icon="remove"
                    label={`Retirer la série ${index + 1}`}
                    onClick={() =>
                      updateItem(item.key, { sets: item.sets.filter((s) => s.key !== set.key) })
                    }
                  />
                  <span class="cell-number">{index + 1}</span>
                  <SetTypeField
                    label={`Type de la série ${index + 1}`}
                    value={set.type}
                    onChange={(type) =>
                      updateItem(item.key, {
                        sets: item.sets.map((s) => (s.key === set.key ? { ...s, type } : s)),
                      })
                    }
                  />
                </div>
              ))}
              <button
                type="button"
                class="add wide"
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
            </li>
          ))}
        </ul>

        <ExercisePicker
          onChoose={(exerciseId) => {
            draft.value = withExercise(current, exerciseId)
          }}
          onCreate={createExercise}
        />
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
