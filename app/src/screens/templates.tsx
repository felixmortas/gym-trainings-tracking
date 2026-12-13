import { useState } from 'preact/hooks'
import { Confirm } from '../components/confirm'
import { IconButton } from '../components/icon-button'
import { templatesUsing } from '../domain/exercise'
import { templateHistory } from '../domain/workout'
import { openPage, pageHref } from '../router'
import { store } from '../store'
import { resetDraft } from './template-editor'

type Pending = { kind: 'exercise' | 'template'; id: string }

export function Templates() {
  const { exercises, templates, workouts, current } = store.data.value
  const readOnly = store.readOnly.value
  const [pending, setPending] = useState<Pending | null>(null)

  function editTemplate(id?: string) {
    resetDraft()
    openPage(pageHref.template(id))
  }

  function start(templateId: string) {
    if (store.startWorkout(templateId) !== undefined) openPage(pageHref.workout)
  }

  function history(templateId: string) {
    const { count, lastStartedAt } = templateHistory(workouts, templateId)
    const last =
      lastStartedAt === null
        ? ''
        : `, dernière le ${new Date(lastStartedAt).toLocaleDateString('fr-FR')}`
    return `Réalisée ${count} fois${last}`
  }

  // Nom à gauche, modifier et supprimer collés à droite.
  const titleRow = (kind: Pending['kind'], id: string, name: string, edit: () => void) => (
    <div class="title-row">
      <h3>{name}</h3>
      <IconButton icon="edit" label={`Modifier ${name}`} disabled={readOnly} onClick={edit} />
      <IconButton
        icon="delete"
        label={`Supprimer ${name}`}
        disabled={readOnly}
        onClick={() => setPending({ kind, id })}
      />
    </div>
  )

  function confirmation({ kind, id }: Pending) {
    const list: readonly { readonly id: string; readonly name: string }[] =
      kind === 'exercise' ? exercises : templates
    const target = list.find((item) => item.id === id)
    if (!target) return null
    const used = kind === 'exercise' ? templatesUsing(templates, id) : []
    return (
      <Confirm
        message={
          <>
            <p>
              Supprimer {kind === 'exercise' ? 'l’exercice' : 'la séance'} « {target.name} » ?
            </p>
            {used.length > 0 && (
              <>
                <p>Il sera retiré de ces séances :</p>
                <ul>
                  {used.map((t) => (
                    <li key={t.id}>{t.name}</li>
                  ))}
                </ul>
              </>
            )}
          </>
        }
        confirmLabel="Supprimer"
        danger
        onConfirm={() => {
          if (kind === 'exercise') store.deleteExercise(id)
          else store.deleteTemplate(id)
          setPending(null)
        }}
        onCancel={() => setPending(null)}
      />
    )
  }

  return (
    <>
      <h1>Séances</h1>
      {current && (
        <button type="button" class="primary wide" onClick={() => openPage(pageHref.workout)}>
          Reprendre l’entraînement
        </button>
      )}
      <div class="actions">
        <button type="button" class="primary" disabled={readOnly} onClick={() => editTemplate()}>
          Créer une séance
        </button>
        <button type="button" disabled={readOnly} onClick={() => openPage(pageHref.exercise())}>
          Créer un exercice
        </button>
      </div>

      <h2>Mes séances</h2>
      {templates.length === 0 && <p>Aucune séance.</p>}
      <ul class="list">
        {templates.map((t) => (
          <li key={t.id}>
            {titleRow('template', t.id, t.name, () => editTemplate(t.id))}
            <div>
              {t.items.length} exercice{t.items.length > 1 ? 's' : ''}
            </div>
            <div>{history(t.id)}</div>
            <button
              type="button"
              class="primary wide"
              disabled={readOnly}
              onClick={() => start(t.id)}
            >
              Démarrer
            </button>
          </li>
        ))}
      </ul>

      <h2>Mes exercices</h2>
      {exercises.length === 0 && <p>Aucun exercice.</p>}
      <ul class="list">
        {exercises.map((e) => (
          <li key={e.id}>
            {titleRow('exercise', e.id, e.name, () => openPage(pageHref.exercise(e.id)))}
          </li>
        ))}
      </ul>

      {pending && confirmation(pending)}
    </>
  )
}
