import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// Proxy /api para o back-end Spring Boot em desenvolvimento,
// preservando o cookie de sessao usado na autenticacao.
export default defineConfig({
  plugins: [react()],
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
})
