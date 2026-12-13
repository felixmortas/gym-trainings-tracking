import { store } from '../store'

type Props = {
  onChoose: (exerciseId: string) => void
  onCreate: () => void
}

/** Liste « Ajouter un exercice » : les exercices enregistrés, ou la création d'un nouveau. */
export function ExercisePicker({ onChoose, onCreate }: Props) {
  return (
    <label class="field add">
      Ajouter un exercice
      <select
        value=""
        onChange={(e) => {
          const select = e.currentTarget
          const value = select.value
          select.value = ''
          if (value === 'create') onCreate()
          else onChoose(value)
        }}
      >
        <option value="" disabled>
          Choisir…
        </option>
        {store.data.value.exercises.map((e) => (
          <option key={e.id} value={e.id}>
            {e.name}
          </option>
        ))}
        <option value="create">Créer un exercice</option>
      </select>
    </label>
  )
}
