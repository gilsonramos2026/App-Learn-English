import { useEffect, useRef } from 'react'
import Stars from '../components/Stars'

const LEVELS = {
  BEGINNER: { name: 'Básico', description: 'Primeiras palavras e frases' },
  INTERMEDIATE: { name: 'Intermediário', description: 'Passado, cidade e expressões' },
  ADVANCED: { name: 'Avançado', description: 'Idiomatismos, trabalho e estruturas' },
}
const OFFSETS = [0, 56, 84, 56, 0, -56, -84, -56]

export default function PathScreen({ phases, player, onStart, onReview }) {
  const currentRef = useRef(null)
  const current = phases.find((phase) => phase.unlocked && !phase.completed)

  useEffect(() => {
    if (current && current.position > 1) currentRef.current?.scrollIntoView({ block: 'center' })
  }, [current?.id])

  return (
    <div className="path">
      <section className="card today">
        <div><strong>🔥 {player.streak}</strong><span>{player.streak === 1 ? 'dia seguido' : 'dias seguidos'}</span></div>
        <div className="goal">
          <span>Meta de hoje: {Math.min(player.todayXp, player.dailyGoal)}/{player.dailyGoal} XP</span>
          <progress value={Math.min(player.todayXp, player.dailyGoal)} max={player.dailyGoal} aria-label="Meta de hoje" />
        </div>
      </section>
      {player.mistakes > 0 && (
        <button type="button" className="secondary review" onClick={onReview}>
          🔁 Revisar meus erros ({player.mistakes})
        </button>
      )}
      {Object.entries(LEVELS).map(([level, info]) => {
        const items = phases.filter((phase) => phase.level === level)
        const done = items.filter((phase) => phase.completed).length
        return (
          <section key={level} className={`level ${level.toLowerCase()}`}>
            <header className="level-banner">
              <div>
                <h2>{info.name}</h2>
                <p>{info.description}</p>
              </div>
              <span>{done}/{items.length}</span>
              <progress value={done} max={items.length || 1} aria-label={`Progresso no nível ${info.name}`} />
            </header>
            <ol>
              {items.map((phase) => (
                <li key={phase.id} ref={phase.id === current?.id ? currentRef : null}
                  style={{ transform: `translateX(${OFFSETS[(phase.position - 1) % OFFSETS.length]}px)` }}>
                  {phase.id === current?.id && <span className="start-tag">COMEÇAR</span>}
                  <button type="button" disabled={!phase.unlocked} onClick={() => onStart(phase.id)}
                    className={`node ${phase.completed ? 'done' : ''} ${phase.id === current?.id ? 'current' : ''}`}
                    aria-label={`Fase ${phase.position}: ${phase.title}${phase.unlocked ? '' : ' (bloqueada)'}`}>
                    {phase.unlocked ? phase.icon : '🔒'}
                  </button>
                  <strong>{phase.title}</strong>
                  <Stars count={phase.stars} />
                </li>
              ))}
            </ol>
          </section>
        )
      })}
    </div>
  )
}
