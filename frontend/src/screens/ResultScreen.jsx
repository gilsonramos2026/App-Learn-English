import Stars from '../components/Stars'

export default function ResultScreen({ lesson, onExit }) {
  const great = lesson.review || lesson.stars > 0
  return (
    <section className="card result">
      <span className="trophy" aria-hidden="true">{great ? '🏆' : '💪'}</span>
      <h2>{lesson.review ? 'Revisão concluída!' : 'Fase concluída!'}</h2>
      {!lesson.review && <Stars count={lesson.stars} big />}
      <p>{lesson.correctCount} de {lesson.total} acertos · +{lesson.xpEarned} XP</p>
      {!great && <p className="hint">A próxima fase já está liberada. Acerte 7 ou mais para ganhar estrelas.</p>}
      <button className="primary" onClick={onExit}>Voltar à trilha</button>
    </section>
  )
}
