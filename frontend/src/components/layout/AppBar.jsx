import ThemeButton from '../ThemeButton'

export default function AppBar({ xp }) {
  return (
    <header className="app-bar">
      <strong>English Path</strong>
      <div className="row">
        <span className="xp">⚡ {xp} XP</span>
        <ThemeButton />
      </div>
    </header>
  )
}
