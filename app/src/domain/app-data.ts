export type AppData = {
  schemaVersion: number
  profile: { bodyweightKg: number | null }
}

export const emptyDocument = (schemaVersion: number): AppData => ({
  schemaVersion,
  profile: { bodyweightKg: null },
})
