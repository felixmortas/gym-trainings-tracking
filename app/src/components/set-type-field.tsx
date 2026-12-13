import type { SetType } from '../domain/app-data'
import { setTypeLabels, setTypeLetters } from '../domain/exercise'

type Props = {
  label: string
  value: SetType
  onChange: (value: SetType) => void
}

/** Carré qui montre la lettre du type ; le toucher ouvre la liste des noms complets. */
export function SetTypeField({ label, value, onChange }: Props) {
  return (
    <span class="set-type">
      <span aria-hidden="true">{setTypeLetters[value]}</span>
      {/* Liste native, transparente, par-dessus la lettre. */}
      <select
        aria-label={label}
        value={value}
        onChange={(e) => onChange(e.currentTarget.value as SetType)}
      >
        {Object.entries(setTypeLabels).map(([type, name]) => (
          <option key={type} value={type}>
            {name}
          </option>
        ))}
      </select>
    </span>
  )
}
