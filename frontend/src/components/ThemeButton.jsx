import { useState } from 'react'
import { applyTheme, initialTheme } from '../theme'

export default function ThemeButton() {
  const [theme, setTheme] = useState(initialTheme)
  const next = theme === 'dark' ? 'light' : 'dark'
  return (
    <button type="button" className="chip theme" aria-label={next === 'dark' ? 'Usar tema escuro' : 'Usar tema claro'}
      onClick={() => { applyTheme(next); setTheme(next) }}>
      {next === 'dark' ? '🌙' : '☀️'}
    </button>
  )
}
