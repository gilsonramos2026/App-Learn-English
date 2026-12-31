import { toSpeech } from './text'

export const canSpeak = 'speechSynthesis' in window

export function speak(text, slow = false) {
  if (!canSpeak) return
  window.speechSynthesis.cancel()
  const utterance = new SpeechSynthesisUtterance(toSpeech(text))
  utterance.lang = 'en-US'
  utterance.rate = slow ? 0.6 : 0.95
  const voice = window.speechSynthesis.getVoices().find((v) => v.lang.replace('_', '-') === 'en-US')
  if (voice) utterance.voice = voice
  window.speechSynthesis.speak(utterance)
}
