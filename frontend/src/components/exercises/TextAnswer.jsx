export default function TextAnswer({ label, text, setText, disabled, onAnswer }) {
  return (
    <form className="stack" onSubmit={(e) => { e.preventDefault(); onAnswer({ text }) }}>
      <label>
        {label}
        <textarea rows={2} lang="en" autoCapitalize="off" maxLength={300} value={text} disabled={disabled}
          onChange={(e) => setText(e.target.value)} />
      </label>
      <button className="primary" disabled={disabled || !text.trim()}>Verificar</button>
    </form>
  )
}
