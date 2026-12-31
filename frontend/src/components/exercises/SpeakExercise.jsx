import { useState } from 'react'
import Microphone from '../Microphone'
import Sentence from '../Sentence'
import TextAnswer from './TextAnswer'

export default function SpeakExercise({ question, disabled, onAnswer }) {
  const [text, setText] = useState('')
  return (
    <div className="stack">
      <Sentence sentence={question.prompt} glossary={question.glossary} />
      {!disabled && <Microphone sentence={question.prompt} onHeard={setText} />}
      <TextAnswer label="O que foi entendido (se não puder falar, digite):" text={text} setText={setText}
        disabled={disabled} onAnswer={onAnswer} />
    </div>
  )
}
