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
  const input = (label: string, text: string, placeholder: string, set: (t: string) => void) => (
    <input
      type="text"
      inputMode="decimal"
      autocomplete="off"
      aria-label={label}
      title={label}
      value={text}
      placeholder={placeholder}
      onInput={(e) => {
        const field = e.currentTarget
        // Caractère invalide refusé à la frappe.
        if (parseNonNegative(field.value) === undefined) field.value = text
        else set(field.value)
      }}
    />
  )

  return (
    <>
      <div class="field" role="group" aria-label="Tempo">
        Tempo
        <div class="values">
          {tempoPhases.map((phase: keyof Tempo) => (
            <label key={phase} class="phase">
              {input(`${tempoLabels[phase]} (s)`, value.tempo[phase], fallback.tempo[phase], (text) =>
                onChange({ ...value, tempo: { ...value.tempo, [phase]: text } }),
              )}
              <small>{tempoLabels[phase]}</small>
            </label>
          ))}
        </div>
      </div>
      <label class="field">
        Repos (s)
        {input('Repos (s)', value.restSec, fallback.restSec, (restSec) =>
          onChange({ ...value, restSec }),
        )}
      </label>
    </>
  )
}
