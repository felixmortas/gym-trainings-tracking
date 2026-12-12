import { useLayoutEffect, useRef } from 'preact/hooks'

type Props = {
  message: string
  confirmLabel: string
  onConfirm: () => void
  onCancel: () => void
}

// Monté = ouvert. Échap et le bouton retour d'Android annulent.
export function Confirm({ message, confirmLabel, onConfirm, onCancel }: Props) {
  const dialog = useRef<HTMLDialogElement>(null)
  useLayoutEffect(() => dialog.current!.showModal(), [])

  return (
    <dialog ref={dialog} onClose={onCancel}>
      <p>{message}</p>
      <div class="actions">
        <button type="button" onClick={onCancel}>
          Annuler
        </button>
        <button type="button" class="primary" onClick={onConfirm}>
          {confirmLabel}
        </button>
      </div>
    </dialog>
  )
}
