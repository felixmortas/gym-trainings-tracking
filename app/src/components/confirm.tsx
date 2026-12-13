import type { ComponentChildren } from 'preact'
import { useLayoutEffect, useRef } from 'preact/hooks'

type Props = {
  message: ComponentChildren
  confirmLabel: string
  // Suppression : bouton rouge.
  danger?: boolean
  onConfirm: () => void
  onCancel: () => void
}

// Monté = ouvert. Échap et le bouton retour d'Android annulent.
export function Confirm({ message, confirmLabel, danger, onConfirm, onCancel }: Props) {
  const dialog = useRef<HTMLDialogElement>(null)
  useLayoutEffect(() => dialog.current!.showModal(), [])

  return (
    <dialog ref={dialog} onClose={onCancel}>
      {typeof message === 'string' ? <p>{message}</p> : message}
      <div class="actions">
        <button type="button" onClick={onCancel}>
          Annuler
        </button>
        <button type="button" class={danger ? 'danger' : 'primary'} onClick={onConfirm}>
          {confirmLabel}
        </button>
      </div>
    </dialog>
  )
}
