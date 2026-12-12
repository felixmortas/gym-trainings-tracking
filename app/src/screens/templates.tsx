import { useState } from 'preact/hooks'
import { Confirm } from '../components/confirm'
import { templatesUsing } from '../domain/exercise'
import { openPage, pageHref } from '../router'
import { store } from '../store'
import { resetDraft } from './template-editor'

type Pending = { kind: 'exercise' | 'template'; id: string }

export function Templates() {
  const { exercises, templates } = store.data.value
  const readOnly = store.readOnly.value
  const [pending, setPending] = useState<Pending | null>(null)

  function editTemplate(id?: string) {
    resetDraft()
    openPage(pageHref.template(id))
  }

  const actions = (kind: Pending['kind'], id: string, edit: () => void) => (
    <div class="actions">
      <button type="button" disabled={readOnly} onClick={edit}>
        Modifier
      </button>
      <button type="button" disabled={readOnly} onClick={() => setPending({ kind, id })}>
        Supprimer
      </button>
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
            <h3>{t.name}</h3>
            <div>
              {t.items.length} exercice{t.items.length > 1 ? 's' : ''}
            </div>
            {actions('template', t.id, () => editTemplate(t.id))}
          </li>
        ))}
      </ul>

      <h2>Mes exercices</h2>
      {exercises.length === 0 && <p>Aucun exercice.</p>}
      <ul class="list">
        {exercises.map((e) => (
          <li key={e.id}>
            <h3>{e.name}</h3>
            {actions('exercise', e.id, () => openPage(pageHref.exercise(e.id)))}
          </li>
        ))}
      </ul>

      {pending && confirmation(pending)}
    </>
  )
}
