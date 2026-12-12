import type { Tempo } from '../domain/app-data'
import { parseNonNegative } from '../domain/decimal'
import { tempoLabels, tempoPhases, type TimingText } from '../domain/exercise'

type Props = {
  value: TimingText
  // Valeurs reprises si un champ reste vide.
  fallback: TimingText
  onChange: (value: TimingText) => void
}

export function TimingFields({ value, fallback, onChange }: Props) {
  const field = (label: string, text: string, placeholder: string, set: (t: string) => void) => (
    <label key={label} class="field">
      {label}
      <input
        type="text"
        inputMode="decimal"
        autocomplete="off"
        value={text}
        placeholder={placeholder}
        onInput={(e) => {
          const input = e.currentTarget
          // Caractère invalide refusé à la frappe.
          if (parseNonNegative(input.value) === undefined) input.value = text
          else set(input.value)
        }}
      />
    </label>
  )

  return (
    <>
      <div class="timing">
        {tempoPhases.map((phase: keyof Tempo) =>
          field(`${tempoLabels[phase]} (s)`, value.tempo[phase], fallback.tempo[phase], (text) =>
            onChange({ ...value, tempo: { ...value.tempo, [phase]: text } }),
          ),
        )}
      </div>
      {field('Repos (s)', value.restSec, fallback.restSec, (restSec) =>
        onChange({ ...value, restSec }),
      )}
    </>
  )
}
