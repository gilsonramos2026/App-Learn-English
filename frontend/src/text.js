export function splitWords(sentence) {
  return sentence
    .split(/([A-Za-z]+(?:'[A-Za-z]+)?)/)
    .filter((text) => text !== '')
    .map((text) => ({ text, isWord: /^[A-Za-z]/.test(text) }))
}

export const toSpeech = (sentence) => sentence.replace(/_{2,}/g, '...')
