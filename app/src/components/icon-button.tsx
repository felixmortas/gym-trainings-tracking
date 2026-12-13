import type { ButtonHTMLAttributes } from 'preact'

// Tracés sur une grille de 24, au trait.
const paths = {
  edit: 'M4 20h4L19 9l-4-4L4 16v4zM13.5 6.5l4 4',
  delete: 'M4 7h16M9 7V4h6v3M6 7l1 13h10l1-13M10 11v5M14 11v5',
  remove: 'M6 6l12 12M18 6L6 18',
  up: 'M12 19V5M6 11l6-6 6 6',
  down: 'M12 5v14M6 13l6 6 6-6',
}

type Props = Omit<ButtonHTMLAttributes, 'icon' | 'label'> & {
  icon: keyof typeof paths
  // Nom lu à la place du dessin.
  label: string
}

/** Bouton carré réduit à une icône ; suppression et retrait sont en rouge. */
export function IconButton({ icon, label, ...button }: Props) {
  return (
    <button
      {...button}
      type="button"
      class={icon === 'delete' || icon === 'remove' ? 'icon danger' : 'icon'}
      aria-label={label}
      title={label}
    >
      <svg viewBox="0 0 24 24" aria-hidden="true">
        <path d={paths[icon]} />
      </svg>
    </button>
  )
}
