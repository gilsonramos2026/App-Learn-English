import { useState } from 'react'

const MEDALS = ['🥇', '🥈', '🥉']
const PERIODS = [{ id: 'week', label: 'Semana' }, { id: 'all', label: 'Geral' }]

export default function RankingScreen({ ranking }) {
  const [period, setPeriod] = useState('week')
  const entries = ranking[period]

  return (
    <section className="card">
      <h2>Ranking</h2>
      <div className="row">
        {PERIODS.map((item) => (
          <button key={item.id} type="button" className={`chip ${period === item.id ? 'selected' : ''}`}
            aria-pressed={period === item.id} onClick={() => setPeriod(item.id)}>
            {item.label}
          </button>
        ))}
      </div>
      {entries.length === 0 ? (
        <p>Ninguém pontuou ainda. Seja o primeiro!</p>
      ) : (
        <ol className="ranking">
          {entries.map((entry) => (
            <li key={entry.rank}>
              <span className="rank">{MEDALS[entry.rank - 1] ?? `${entry.rank}º`}</span>
              <span>{entry.nickname}</span>
              <strong>{entry.xp} XP</strong>
            </li>
          ))}
        </ol>
      )}
    </section>
  )
}
