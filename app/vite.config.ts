import { existsSync, readFileSync } from 'node:fs'
import { homedir } from 'node:os'
import { join } from 'node:path'
import preact from '@preact/preset-vite'
import { defineConfig } from 'vite'
import { VitePWA } from 'vite-plugin-pwa'

// HTTPS local (certificat mkcert hors du dépôt) pour l'iPhone, activé seulement
// avec MUSCU_HTTPS=1 : le flux Android (http://localhost via adb reverse) reste en HTTP.
// Voir README, section « Installer l'app sur un iPhone ».
const certDir = join(homedir(), '.muscu-certs')
const certFile = join(certDir, 'muscu-cert.pem')
const keyFile = join(certDir, 'muscu-key.pem')
const https = process.env.MUSCU_HTTPS === '1' && existsSync(certFile) && existsSync(keyFile)
  ? { cert: readFileSync(certFile), key: readFileSync(keyFile) }
  : undefined

export default defineConfig({
  plugins: [
    preact(),
    VitePWA({
      registerType: 'autoUpdate',
      manifest: {
        name: 'Muscu',
        short_name: 'Muscu',
        lang: 'fr',
        display: 'standalone',
        background_color: '#1d0930',
        theme_color: '#1d0930',
        icons: [
          { src: 'icon-192.png', sizes: '192x192', type: 'image/png' },
          { src: 'icon-512.png', sizes: '512x512', type: 'image/png', purpose: 'any maskable' },
        ],
      },
    }),
  ],
  preview: {
    // IPv4 pour `adb reverse`. L'app s'ouvre via http://localhost:4173 (voir README).
    host: '127.0.0.1',
    port: 4173,
    strictPort: true,
    https,
  },
})
