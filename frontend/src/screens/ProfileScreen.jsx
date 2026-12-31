export default function ProfileScreen({ player, phases, onLogout, onDelete, onAdmin }) {
  const done = phases.filter((phase) => phase.completed).length
  const stars = phases.reduce((sum, phase) => sum + phase.stars, 0)

  return (
    <section className="card profile">
      <span className="avatar" aria-hidden="true">{player.nickname.slice(0, 1).toUpperCase()}</span>
      <h2>{player.nickname}</h2>
      <dl>
        <div><dt>XP</dt><dd>{player.xp}</dd></div>
        <div><dt>Fases</dt><dd>{done}/{phases.length}</dd></div>
        <div><dt>Estrelas</dt><dd>{stars}</dd></div>
      </dl>
      {player.admin && <button className="primary" onClick={onAdmin}>Administrar perguntas</button>}
      <button className="secondary" onClick={onLogout}>Sair</button>
      <button className="link" onClick={() => window.confirm('Excluir a conta e todo o progresso?') && onDelete()}>
        Excluir minha conta
      </button>
    </section>
  )
}
