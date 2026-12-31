import { useEffect, useState } from 'react'
import { canSpeak, speak } from '../../speech'
import AudioButtons from '../AudioButtons'
import TextAnswer from './TextAnswer'

export default function ListenExercise({ question, disabled, onAnswer }) {
  const [text, setText] = useState('')
  useEffect(() => speak(question.audio), [question.audio])

  return (
    <div className="stack">
      {canSpeak ? (
        <AudioButtons text={question.audio} />
      ) : (
        <p className="hint">Este navegador não reproduz áudio. Copie a frase: <strong>{question.audio}</strong></p>
      )}
      <TextAnswer label="O que você ouviu?" text={text} setText={setText} disabled={disabled} onAnswer={onAnswer} />
    </div>
  )
}
