import { speak } from '../speech'

export default function AudioButtons({ text }) {
  return (
    <div className="row">
      <button type="button" className="chip" onClick={() => speak(text)}>🔊 Ouvir</button>
      <button type="button" className="chip" onClick={() => speak(text, true)}>🐢 Devagar</button>
    </div>
  )
}
