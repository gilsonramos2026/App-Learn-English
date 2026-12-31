import { useState } from 'react'
import { canSpeak, speak } from '../speech'
import { splitWords } from '../text'
import AudioButtons from './AudioButtons'

export default function Sentence({ sentence, glossary }) {
  const [selected, setSelected] = useState('')

  return (
    <div className="sentence-box">
      <p className="sentence" lang="en">
        {splitWords(sentence).map((token, i) =>
          token.isWord ? (
            <button type="button" className="word" key={i}
              onClick={() => { speak(token.text); setSelected(token.text.toLowerCase()) }}>
              {token.text}
            </button>
          ) : (
            <span key={i}>{token.text}</span>
          ),
        )}
      </p>
      <p className="meaning" role="status">
        {selected && `${selected}: ${glossary[selected] ?? 'tradução disponível depois de responder'}`}
      </p>
      {canSpeak && <AudioButtons text={sentence} />}
    </div>
  )
}
