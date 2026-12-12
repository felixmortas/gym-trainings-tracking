/** Télécharge un texte dans un fichier `muscu-AAAA-MM-JJ.json` (date locale). */
export function downloadJson(text: string) {
  const now = new Date()
  const pad = (n: number) => String(n).padStart(2, '0')
  const date = `${now.getFullYear()}-${pad(now.getMonth() + 1)}-${pad(now.getDate())}`
  const url = URL.createObjectURL(new Blob([text], { type: 'application/json' }))
  const link = document.createElement('a')
  link.href = url
  link.download = `muscu-${date}.json`
  link.click()
  // Laisse au navigateur le temps de lire le fichier avant de libérer l'adresse.
  setTimeout(() => URL.revokeObjectURL(url), 10_000)
}
