import { useState } from 'react'

export default function BuildExercise({ question, disabled, onAnswer }) {
  const [picked, setPicked] = useState([])
  return (
    <div className="stack">
      <p>{question.prompt}</p>
      <div className="row answer-line" aria-label="Sua frase">
        {picked.map((index) => (
          <button key={index} type="button" className="chip" disabled={disabled}
            onClick={() => setPicked(picked.filter((i) => i !== index))}>
            {question.words[index]}
          </button>
        ))}
      </div>
      <div className="row" aria-label="Palavras disponíveis">
        {question.words.map((word, i) => !picked.includes(i) && (
          <button key={i} type="button" className="chip" disabled={disabled} onClick={() => setPicked([...picked, i])}>
            {word}
          </button>
        ))}
      </div>
      <button type="button" className="primary" disabled={disabled || picked.length < question.words.length}
        onClick={() => onAnswer({ text: picked.map((i) => question.words[i]).join(' ') })}>
        Verificar
      </button>
    </div>
  )
}
