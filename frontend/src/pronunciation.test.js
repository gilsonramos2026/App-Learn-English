import { describe, expect, it } from 'vitest'
import { evaluate } from './pronunciation'
import { splitWords, toSpeech } from './text'

describe('evaluate', () => {
  it('ignores case, punctuation and digits', () => {
    expect(evaluate('There are two books.', ['there are 2 books']).score).toBe(100)
  })
  it('flags the word that was not understood', () => {
    const result = evaluate('She is a teacher.', ['she is a future'])
    expect(result.score).toBe(75)
    expect(result.words.filter((w) => !w.ok).map((w) => w.text)).toEqual(['teacher'])
  })
  it('picks the best guess and scores silence as zero', () => {
    expect(evaluate('It is a cat.', ['it is a cut', 'it is a cat']).score).toBe(100)
    expect(evaluate('It is a cat.', []).score).toBe(0)
  })
})

describe('text', () => {
  it('keeps contractions together and turns blanks into a pause', () => {
    expect(splitWords("I can't go.").filter((t) => t.isWord).map((t) => t.text)).toEqual(['I', "can't", 'go'])
    expect(toSpeech('She ___ here.')).toBe('She ... here.')
  })
})
