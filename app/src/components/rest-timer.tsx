import { useEffect } from 'preact/hooks'
import { formatElapsed, restRemaining } from '../domain/workout'
import { useNow } from './use-now'

// Écran gardé allumé. Android relâche le verrou quand l'app passe en arrière-plan : il est
// redemandé au retour, et à chaque nouvelle pause s'il a été refusé ou retiré entre-temps.
// API absente ou demande refusée : sans effet.
function useWakeLock(endsAt: number) {
  useEffect(() => {
    let lock: WakeLockSentinel | undefined
    let closed = false
    async function acquire() {
      if (document.visibilityState !== 'visible') return
      try {
        const granted = await navigator.wakeLock.request('screen')
        if (closed) return await granted.release()
        lock?.release().catch(() => {})
        lock = granted
      } catch {}
    }
    acquire()
    document.addEventListener('visibilitychange', acquire)
    return () => {
      closed = true
      document.removeEventListener('visibilitychange', acquire)
      lock?.release().catch(() => {})
    }
  }, [endsAt])
}

export function RestTimer({ endsAt }: { endsAt: number }) {
  const left = restRemaining({ endsAt }, useNow())
  useWakeLock(endsAt)
  return (
    <div class={left === 0 ? 'rest-timer over' : 'rest-timer'} role="timer" aria-label="Pause">
      {/* Arrondi au-dessus : « 00:00 » seulement quand la pause est finie. */}
      {formatElapsed(Math.ceil(left / 1000) * 1000)}
    </div>
  )
}
