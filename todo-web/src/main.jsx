import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
// import './index.css' //commented out to prevent any conflicts
import App from './App.jsx'

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <App />
  </StrictMode>,
)
