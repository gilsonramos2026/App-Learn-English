import { useCallback, useEffect, useState } from 'react'
import { api } from '../api'
import QuestionForm from '../components/admin/QuestionForm'
import QuestionList from '../components/admin/QuestionList'
import ErrorMessage from '../components/ErrorMessage'

const EMPTY = { type: 'COMPLETE', prompt: '', options: ['', '', '', ''], correctIndex: 0, fullSentence: '', translation: '', explanation: '' }

export default function AdminScreen({ phases, onExit }) {
  const [phaseId, setPhaseId] = useState(phases[0]?.id)
  const [questions, setQuestions] = useState([])
  const [editing, setEditing] = useState(null)
  const [error, setError] = useState('')

  const load = useCallback(async () => {
    try {
      setQuestions(await api.adminQuestions(phaseId))
    } catch (e) {
      setError(e.message)
    }
  }, [phaseId])

  useEffect(() => { void load() }, [load])

  async function run(action) {
    setError('')
    try {
      await action()
      setEditing(null)
      await load()
    } catch (e) {
      setError(e.message)
    }
  }

  return (
    <>
      <button type="button" className="link" onClick={onExit}>← Voltar</button>
      <h2>Administrar perguntas</h2>
      <ErrorMessage message={error} banner />
      {editing ? (
        <QuestionForm question={editing} onCancel={() => setEditing(null)}
          onSave={(id, values) => void run(() => api.saveQuestion(id, { ...values, phaseId }))} />
      ) : (
        <section className="card">
          <label>Fase
            <select value={phaseId} onChange={(e) => setPhaseId(Number(e.target.value))}>
              {phases.map((phase) => <option key={phase.id} value={phase.id}>{phase.position}. {phase.title}</option>)}
            </select>
          </label>
          <p><button type="button" className="primary" onClick={() => setEditing(EMPTY)}>Nova pergunta</button></p>
          <QuestionList questions={questions} onEdit={setEditing}
            onRemove={(id) => void run(() => api.removeQuestion(id))} />
        </section>
      )}
    </>
  )
}
