import { useRef, useState } from 'preact/hooks'
import { Confirm } from '../components/confirm'
import { downloadJson } from '../components/download'
import { formatDecimal, parseDecimal } from '../domain/decimal'
import { store } from '../store'
import type { ValidDocument } from '../store/create-store'

const importErrors = {
  unreadable: 'Import impossible : ce fichier n’est pas une sauvegarde Muscu lisible.',
  newer: 'Import impossible : ce fichier vient d’une version plus récente de l’application.',
}

export function Profile() {
  const bodyweightKg = store.data.value.profile.bodyweightKg
  const [text, setText] = useState(() => formatDecimal(bodyweightKg))
  // Le texte tapé reste tant qu'il correspond au poids enregistré ; sinon le store reprend la main.
  const shown = parseDecimal(text) === bodyweightKg ? text : formatDecimal(bodyweightKg)

  const fileInput = useRef<HTMLInputElement>(null)
  const [pending, setPending] = useState<ValidDocument | null>(null)
  const [importError, setImportError] = useState<string | null>(null)

  function typeBodyweight(input: HTMLInputElement) {
    const value = parseDecimal(input.value)
    if (value === undefined) {
      input.value = shown
      return
    }
    setText(input.value)
    store.setBodyweight(value)
  }

  async function chooseFile(input: HTMLInputElement) {
    const file = input.files?.[0]
    input.value = '' // pour pouvoir rechoisir le même fichier
    if (!file) return
    setImportError(null)
    // Un fichier qui ne se lit pas est traité comme un contenu illisible.
    const parsed = store.parse(await file.text().catch(() => ''))
    if (parsed.ok) setPending(parsed)
    else setImportError(importErrors[parsed.reason])
  }

  return (
    <>
      <h1>Profil</h1>
      <label class="field">
        Poids (kg)
        <input
          type="text"
          inputMode="decimal"
          autocomplete="off"
          value={shown}
          disabled={store.readOnly.value}
          onInput={(e) => typeBodyweight(e.currentTarget)}
        />
      </label>

      <h2>Données</h2>
      <div class="actions">
        <button type="button" onClick={() => downloadJson(store.exportText())}>
          Exporter
        </button>
        <button type="button" onClick={() => fileInput.current!.click()}>
          Importer
        </button>
      </div>
      <input
        ref={fileInput}
        type="file"
        accept=".json,application/json"
        hidden
        onChange={(e) => chooseFile(e.currentTarget)}
      />
      {importError && (
        <p class="error" role="alert">
          {importError}
        </p>
      )}
      {pending && (
        <Confirm
          message="Remplacer toutes les données par celles du fichier ?"
          confirmLabel="Remplacer"
          onConfirm={() => {
            store.replace(pending)
            setPending(null)
          }}
          onCancel={() => setPending(null)}
        />
      )}
    </>
  )
}
