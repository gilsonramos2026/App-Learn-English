const NUMBERS = {
  '1': 'one', '2': 'two', '3': 'three', '4': 'four', '5': 'five',
  '6': 'six', '7': 'seven', '8': 'eight', '9': 'nine', '10': 'ten',
}

const normalize = (text) =>
  text
    .toLowerCase()
    .replace(/[\u2018\u2019]/g, "'")
    .replace(/[^a-z0-9' ]+/g, ' ')
    .split(/\s+/)
    .filter(Boolean)
    .map((p) => NUMBERS[p] ?? p)

function compare(expected, heard) {
  const a = normalize(expected)
  const b = normalize(heard)
  const t = Array.from({ length: a.length + 1 }, () => new Array(b.length + 1).fill(0))
  for (let i = a.length - 1; i >= 0; i--) {
    for (let j = b.length - 1; j >= 0; j--) {
      t[i][j] = a[i] === b[j] ? t[i + 1][j + 1] + 1 : Math.max(t[i + 1][j], t[i][j + 1])
    }
  }
  const ok = a.map(() => false)
  for (let i = 0, j = 0; i < a.length && j < b.length; ) {
    if (a[i] === b[j]) { ok[i] = true; i++; j++ }
    else if (t[i + 1][j] >= t[i][j + 1]) i++
    else j++
  }
    const total = Math.max(a.length, b.length)
  return {
    score: total === 0 ? 0 : Math.round((ok.filter(Boolean).length / total) * 100),
    words: a.map((text, i) => ({ text, ok: ok[i] })),
    heard,
  }
}

export function evaluate(expected, guesses) {
  return (guesses.length ? guesses : ['']).map((h) => compare(expected, h))
    .reduce((best, current) => (current.score > best.score ? current : best))
}
