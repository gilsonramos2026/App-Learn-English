import { useEffect, useRef } from 'react'
import Microphone from '../Microphone'
import Sentence from '../Sentence'

function title({ correct, almost }) {
  if (!correct) return '❌ Não foi dessa vez'
  return almost ? '✅ Quase perfeito! Confira a ortografia' : '✅ Muito bem!'
}

export default function Feedback({ feedback, canPractice, onContinue }) {
  const ref = useRef(null)

  useEffect(() => {
    ref.current?.scrollIntoView({ behavior: 'smooth', block: 'nearest' })
  }, [feedback])

  return (
    <section ref={ref} className={`card feedback ${feedback.correct ? 'correct' : 'wrong'}`}>
      <h3>{title(feedback)}</h3>
      <Sentence sentence={feedback.fullSentence} glossary={feedback.glossary} />
      <p>{feedback.translation}</p>
      <p className="hint">{feedback.explanation}</p>
      {canPractice && <Microphone sentence={feedback.fullSentence} />}
      <div className="action-bar">
        <button className="primary" onClick={onContinue}>Continuar</button>
      </div>
    </section>
  )
}
