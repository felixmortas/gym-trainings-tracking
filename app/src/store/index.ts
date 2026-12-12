import { createStore, storageKey } from './create-store'

export const store = createStore(localStorage)

// L'app ouverte deux fois : l'événement ne vient que des autres fenêtres.
addEventListener('storage', (event) => {
  if (event.key === storageKey) store.reload()
})

navigator.storage?.persist?.().catch(() => {})
