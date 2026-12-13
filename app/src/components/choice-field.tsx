// Choix dans une liste, ou « Autre… » avec un texte libre.
export type Choice = { selected: string; custom: string }
const other = 'custom'

export const toChoice = (list: readonly string[], value = ''): Choice =>
  value === '' || list.includes(value)
    ? { selected: value, custom: '' }
    : { selected: other, custom: value }

export const fromChoice = ({ selected, custom }: Choice) => (selected === other ? custom : selected)

export function ChoiceField(props: {
  label: string
  emptyLabel: string
  list: readonly string[]
  value: Choice
  onChange: (value: Choice) => void
  // Texte libre validé : champ quitté ou touche Entrée.
  onCommit?: () => void
}) {
  const { label, emptyLabel, list, value, onChange, onCommit } = props
  return (
    <>
      <label class="field">
        {label}
        <select
          value={value.selected}
          onChange={(e) => onChange({ ...value, selected: e.currentTarget.value })}
        >
          <option value="">{emptyLabel}</option>
          {list.map((item) => (
            <option key={item} value={item}>
              {item}
            </option>
          ))}
          <option value={other}>Autre…</option>
        </select>
      </label>
      {value.selected === other && (
        <input
          class="wide"
          type="text"
          aria-label={`${label} : autre`}
          autocomplete="off"
          value={value.custom}
          onInput={(e) => onChange({ ...value, custom: e.currentTarget.value })}
          onChange={onCommit}
        />
      )}
    </>
  )
}
