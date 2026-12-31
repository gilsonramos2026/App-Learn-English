import basicSsl from '@vitejs/plugin-basic-ssl'
import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

// "npm run phone" liga HTTPS (certificado proprio): o microfone so funciona em pagina segura.
export default defineConfig(({ mode }) => ({
  plugins: [react(), ...(mode === 'phone' ? [basicSsl()] : [])],
  server: { proxy: { '/api': 'http://localhost:8080' } },
}))
