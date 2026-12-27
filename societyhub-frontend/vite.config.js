import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
// The proxy is the API gateway: one address, four services.
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '^/api/(login|logout|residents|password)': { target: 'http://localhost:8080', rewrite: p => '/auth' + p },
      '^/api/(dues)': { target: 'http://localhost:8080', rewrite: p => '/billing' + p },
      '^/api/(notices|events|complaints|bookings)': { target: 'http://localhost:8080', rewrite: p => '/community' + p },
      '^/api/(visitors|parking|staff)': { target: 'http://localhost:8080', rewrite: p => '/security' + p },
    },
  },
})
