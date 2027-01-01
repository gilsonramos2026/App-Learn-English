import { useEffect, useState } from 'react'
import { api, session } from '../api'
import ErrorMessage from '../components/ErrorMessage'
import ThemeButton from '../components/ThemeButton'
import { LgpdNotice } from '../components/LgpdModal'

export default function LoginScreen({ onLogin }) {
  const [email, setEmail] = useState('')
  const [code, setCode] = useState('')
  const [nickname, setNickname] = useState('')
  const [acceptedLgpd, setAcceptedLgpd] = useState(false)
  const [step, setStep] = useState('email')
  const [sending, setSending] = useState(false)
  const [cooldown, setCooldown] = useState(0)
  const [error, setError] = useState('')

  useEffect(() => {
    if (cooldown <= 0) return
    const timer = setTimeout(() => setCooldown((prev) => prev - 1), 1000)
    return () => clearTimeout(timer)
  }, [cooldown])

  async function submit(event) {
    event.preventDefault()
    if (step === 'code' && nickname.trim() && !acceptedLgpd) {
      setError('Aceite os Termos de Uso e a Política de Privacidade (LGPD) para criar sua conta.')
      return
    }
    setSending(true)
    setError('')
    try {
      if (step === 'email') {
        await api.requestCode(email)
        setStep('code')
        setCooldown(30)
      } else {
        const { token } = await api.verify(email, code, nickname.trim())
        session.save(token)
        onLogin()
      }
    } catch (e) {
      setError(e.message)
    } finally {
      setSending(false)
    }
  }

  return (
    <div className="login">
      <div className="corner"><ThemeButton /></div>
      <div className="hero">
        <span className="logo" aria-hidden="true">🗺️</span>
        <h1>English Path</h1>
        <p>Aprenda inglês fase por fase, ouvindo e falando.</p>
      </div>
      <form className="card" onSubmit={submit}>
        {step === 'email' ? (
          <>
            <label htmlFor="email">Seu e-mail</label>
            <input id="email" type="email" autoComplete="email" placeholder="voce@exemplo.com" required
              value={email} onChange={(e) => setEmail(e.target.value)} />
            <button className="primary" disabled={sending}>Receber código</button>
            <p className="hint">Usamos o e-mail só para entrar. Ele não aparece no ranking.</p>
            <LgpdNotice />
          </>
        ) : (
          <>
            <label htmlFor="code">Código enviado para {email}</label>
            <input id="code" inputMode="numeric" autoComplete="one-time-code" pattern="[0-9]{6}" maxLength={6}
              required value={code} onChange={(e) => setCode(e.target.value)} />
            <label htmlFor="nickname">Apelido (só no primeiro acesso)</label>
            <input id="nickname" maxLength={30} value={nickname} onChange={(e) => setNickname(e.target.value)} />
            {nickname.trim().length > 0 && (
              <LgpdNotice
                requireCheckbox
                checked={acceptedLgpd}
                onChange={setAcceptedLgpd}
              />
            )}
            <button className="primary" disabled={sending}>Entrar</button>
            <p className="hint">Não chegou? Veja a caixa de spam e use sempre o código mais recente.</p>
            <button
              type="button"
              className="link"
              disabled={cooldown > 0}
              onClick={() => { setStep('email'); setCode(''); setError('') }}
            >
              {cooldown > 0 ? `Aguarde ${cooldown}s para trocar e-mail ou reenviar` : 'Trocar e-mail ou reenviar'}
            </button>
          </>
        )}
        <ErrorMessage message={error} />
      </form>
    </div>
  )
}
