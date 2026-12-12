import { useEffect, useState } from 'preact/hooks'

// L'intervalle ne fait que rafraîchir : les durées se calculent depuis leurs instants.
export function useNow(): number {
  const [, setNow] = useState(Date.now)
  useEffect(() => {
    const timer = setInterval(() => setNow(Date.now()), 500)
    return () => clearInterval(timer)
  }, [])
  return Date.now()
}
