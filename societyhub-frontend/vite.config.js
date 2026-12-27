import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
// The proxy is the API gateway: one address, four services.
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '^/api/(login|logout|residents|password)': { target: 'http://localhost:8081' },
      '^/api/(dues)': { target: 'http://localhost:8082' },
      '^/api/(notices|events|complaints|bookings)': { target: 'http://localhost:8083' },
      '^/api/(visitors|parking|staff)': { target: 'http://localhost:8084' },
    },
  },
})
