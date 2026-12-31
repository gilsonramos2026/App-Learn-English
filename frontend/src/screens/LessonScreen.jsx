import { useState } from 'react'
import { api } from '../api'
import ErrorMessage from '../components/ErrorMessage'
import Exercise from '../components/exercises/Exercise'
import Feedback from '../components/lesson/Feedback'
import ResultScreen from './ResultScreen'

const TITLES = { COMPLETE: 'Complete a frase', TRANSLATE: 'O que isso quer dizer?', PICTURE: 'O que é isto?' }
const MODE_TITLES = { BUILD: 'Monte a frase em inglês', LISTEN: 'Escreva o que você ouvir', SPEAK: 'Fale esta frase' }

export default function LessonScreen({ initialLesson, onExit }) {
  const [lesson, setLesson] = useState(initialLesson)
  const [feedback, setFeedback] = useState(null)
  const [choice, setChoice] = useState(-1)
  const [sending, setSending] = useState(false)
  const [error, setError] = useState('')
  const question = lesson.question

  async function answer(reply) {
    if (!question || feedback || sending) return
    setSending(true)
    setError('')
    try {
      const response = await api.answer(lesson.id, { questionId: question.id, ...reply })
      setChoice(reply.optionIndex ?? -1)
      setFeedback(response)
    } catch (e) {
      setError(e.message)
    } finally {
      setSending(false)
    }
  }

  function leave() {
    const started = lesson.position > 0 || feedback
    if (!started || window.confirm('Sair da lição? O progresso desta lição será perdido.')) onExit()
  }

  function next() {
    setLesson(feedback.lesson)
    setFeedback(null)
    setChoice(-1)
    window.scrollTo(0, 0)
  }

  if (lesson.finished || !question) return <ResultScreen lesson={lesson} onExit={onExit} />

  return (
    <div className={`lesson ${feedback ? 'answered' : ''}`}>
      <div className="lesson-bar">
        <button type="button" className="link" aria-label="Sair da fase" onClick={leave}>✕</button>
        <progress value={lesson.position} max={lesson.total} aria-label="Progresso da fase" />
        <span>{lesson.position + 1}/{lesson.total}</span>
      </div>

      <section className="card">
        <p className="eyebrow">{lesson.phaseTitle}</p>
        <h2>{MODE_TITLES[question.mode] ?? TITLES[question.type]}</h2>
        <Exercise key={question.id} question={question} feedback={feedback} choice={choice}
          disabled={sending || !!feedback} onAnswer={answer} />
        <ErrorMessage message={error} />
      </section>

      {feedback && (
        <Feedback key={question.id} feedback={feedback} canPractice={question.mode !== 'SPEAK'} onContinue={next} />
      )}
    </div>
  )
}
