import { useEffect, useRef, useState } from 'react'
import { evaluate } from '../pronunciation'
import ErrorMessage from './ErrorMessage'

const Recognition = window.SpeechRecognition || window.webkitSpeechRecognition

const MESSAGES = {
  'no-speech': 'Não ouvi nada. Tente de novo.',
  'not-allowed': 'Permita o microfone no navegador.',
  'audio-capture': 'Nenhum microfone encontrado.',
  network: 'O reconhecimento de fala precisa de internet.',
}

export default function Microphone({ sentence, onHeard }) {
  const recognizer = useRef(null)
  const [listening, setListening] = useState(false)
  const [result, setResult] = useState(null)
  const [error, setError] = useState('')

  useEffect(() => () => recognizer.current?.abort(), [])

  if (!window.isSecureContext) return <p className="hint">Para usar o microfone, abra o site em HTTPS.</p>
  if (!Recognition) return <p className="hint">Para falar, use o Chrome ou o Safari.</p>

  function listen() {
    setError('')
    setResult(null)
    window.speechSynthesis?.cancel()
    const instance = new Recognition()
    instance.lang = 'en-US'
    instance.maxAlternatives = 3
    instance.onresult = (event) => {
      const evaluation = evaluate(sentence, Array.from(event.results[0], (guess) => guess.transcript))
      setResult(evaluation)
      onHeard?.(evaluation.heard)
    }
    instance.onerror = (event) => {
      if (event.error !== 'aborted') setError(MESSAGES[event.error] ?? 'O reconhecimento de fala não funcionou.')
    }
    instance.onend = () => setListening(false)
    recognizer.current = instance
    try {
      instance.start()
      setListening(true)
    } catch {
      setError('Não foi possível ligar o microfone.')
    }
  }

  return (
    <div className="microphone">
      <button type="button" className={`secondary ${listening ? 'listening' : ''}`}
        onClick={listening ? () => recognizer.current.stop() : listen}>
        {listening ? '⏹ Ouvindo… toque para parar' : '🎤 Sua vez: fale a frase'}
      </button>
      {result && (
        <div role="status">
          <strong>{result.score}% entendido</strong>
          <p lang="en">
            {result.words.map((word, i) => (
              <span key={i} className={word.ok ? 'ok' : 'miss'}>{word.text} </span>
            ))}
          </p>
          <p className="hint">Ouvi: “{result.heard || '…'}”</p>
        </div>
      )}
      <ErrorMessage message={error} />
    </div>
  )
}
