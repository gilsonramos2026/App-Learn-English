export default function QuestionList({ questions, onEdit, onRemove }) {
  return (
    <ul className="admin-list">
      {questions.map(({ phaseId: _, ...question }) => (
        <li key={question.id}>
          <span>{question.prompt}</span>
          <button type="button" className="chip" aria-label={`Editar ${question.prompt}`} onClick={() => onEdit(question)}>✏️</button>
          <button type="button" className="chip" aria-label={`Excluir ${question.prompt}`}
            onClick={() => window.confirm('Excluir esta pergunta?') && onRemove(question.id)}>🗑️</button>
        </li>
      ))}
    </ul>
  )
}
