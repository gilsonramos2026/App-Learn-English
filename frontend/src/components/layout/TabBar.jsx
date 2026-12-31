const TABS = [
  { id: 'path', icon: '🗺️', label: 'Trilha' },
  { id: 'ranking', icon: '🏅', label: 'Ranking' },
  { id: 'profile', icon: '👤', label: 'Perfil' },
]

export default function TabBar({ current, onSelect }) {
  return (
    <nav className="tabs">
      {TABS.map((tab) => (
        <button key={tab.id} type="button" aria-current={current === tab.id ? 'page' : undefined}
          onClick={() => onSelect(tab.id)}>
          <span aria-hidden="true">{tab.icon}</span>{tab.label}
        </button>
      ))}
    </nav>
  )
}
