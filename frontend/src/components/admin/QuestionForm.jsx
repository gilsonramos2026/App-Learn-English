import { useState } from 'react'

const parseWords = (text) =>
  Object.fromEntries(text.split('\n').map((line) => line.split('=').map((part) => part.trim())).filter(([word, meaning]) => word && meaning))

const TYPES = { COMPLETE: 'Completar a frase', TRANSLATE: 'Traduzir', PICTURE: 'Figura' }
const FIELDS = [
  ['prompt', 'Enunciado (use ___ na lacuna; em figura, o emoji)', 300],
  ['fullSentence', 'Frase completa em inglês', 300],
  ['translation', 'Tradução', 300],
  ['explanation', 'Explicação', 500],
]

export default function QuestionForm({ question, onSave, onCancel }) {
  const [form, setForm] = useState(question)
  const change = (name, value) => setForm((current) => ({ ...current, [name]: value }))
  const changeOption = (index, value) =>
    change('options', form.options.map((option, i) => (i === index ? value : option)))

  function submit(event) {
    event.preventDefault()
    const { id, wordList = '', ...values } = form
    onSave(id, { ...values, words: parseWords(wordList) })
  }

  return (
    <form className="card" onSubmit={submit}>
      <label>Tipo
        <select value={form.type} onChange={(e) => change('type', e.target.value)}>
          {Object.entries(TYPES).map(([value, label]) => <option key={value} value={value}>{label}</option>)}
        </select>
      </label>
      {FIELDS.map(([name, label, max]) => (
        <label key={name}>{label}
          <input required maxLength={max} value={form[name]} onChange={(e) => change(name, e.target.value)} />
        </label>
      ))}
      {form.options.map((option, i) => (
        <label key={i}>Alternativa {i + 1}
          <input required maxLength={150} value={option} onChange={(e) => changeOption(i, e.target.value)} />
        </label>
      ))}
      <label>Alternativa correta
        <select value={form.correctIndex} onChange={(e) => change('correctIndex', Number(e.target.value))}>
          {[0, 1, 2, 3].map((i) => <option key={i} value={i}>{i + 1}</option>)}
        </select>
      </label>
      <label>Tradução de palavras novas (uma por linha: fox=raposa)
        <textarea rows={3} value={form.wordList ?? ''} onChange={(e) => change('wordList', e.target.value)} />
      </label>
      <button className="primary">Salvar</button>
      <button type="button" className="link" onClick={onCancel}>Cancelar</button>
    </form>
  )
}
