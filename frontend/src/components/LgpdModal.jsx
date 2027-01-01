import { useEffect, useState } from 'react'

export default function LgpdModal({ open, onClose }) {
  useEffect(() => {
    if (!open) return
    function handleKeyDown(event) {
      if (event.key === 'Escape') onClose()
    }
    window.addEventListener('keydown', handleKeyDown)
    return () => window.removeEventListener('keydown', handleKeyDown)
  }, [open, onClose])

  if (!open) return null

  return (
    <div
      role="dialog"
      aria-modal="true"
      aria-labelledby="lgpd-title"
      onClick={onClose}
      style={{
        position: 'fixed',
        inset: 0,
        backgroundColor: 'rgba(10, 12, 22, 0.72)',
        backdropFilter: 'blur(6px)',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        padding: '1rem',
        zIndex: 1000
      }}
    >
      <div
        className="card"
        onClick={(e) => e.stopPropagation()}
        style={{
          maxWidth: '520px',
          width: '100%',
          maxHeight: '85vh',
          overflowY: 'auto',
          textAlign: 'left',
          padding: '1.5rem',
          boxShadow: '0 20px 40px rgba(0, 0, 0, 0.35)'
        }}
      >
        <div
          style={{
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'space-between',
            gap: '0.75rem',
            paddingBottom: '0.85rem',
            marginBottom: '1rem',
            borderBottom: '1px solid rgba(128, 128, 128, 0.2)'
          }}
        >
          <div>
            <span
              style={{
                display: 'inline-block',
                fontSize: '0.7rem',
                fontWeight: 700,
                letterSpacing: '0.06em',
                textTransform: 'uppercase',
                padding: '0.2rem 0.55rem',
                borderRadius: '999px',
                backgroundColor: 'rgba(154, 164, 255, 0.14)',
                color: 'var(--accent, #9aa4ff)',
                marginBottom: '0.35rem'
              }}
            >
              Lei nº 13.709/2018 • LGPD
            </span>
            <h2 id="lgpd-title" style={{ margin: 0, fontSize: '1.15rem' }}>
              Termos de Uso e Política de Privacidade
            </h2>
          </div>

          <button
            type="button"
            aria-label="Fechar janela"
            onClick={onClose}
            style={{
              width: '32px',
              height: '32px',
              padding: 0,
              borderRadius: '8px',
              background: 'rgba(128, 128, 128, 0.12)',
              border: 'none',
              color: 'inherit',
              fontSize: '1.1rem',
              lineHeight: 1,
              cursor: 'pointer',
              flexShrink: 0
            }}
          >
            ×
          </button>
        </div>

        <p style={{ fontSize: '0.88rem', lineHeight: 1.55, opacity: 0.9, marginTop: 0 }}>
          A plataforma <strong>English Path</strong> foi desenvolvida exclusivamente para{' '}
          <strong>fins didáticos</strong> e adota práticas de transparência e proteção de dados
          pessoais conforme a <strong>LGPD</strong>.
        </p>

        <div
          style={{
            display: 'grid',
            gap: '0.85rem',
            marginTop: '1rem'
          }}
        >
          <section
            style={{
              padding: '0.85rem 1rem',
              borderRadius: '10px',
              backgroundColor: 'rgba(128, 128, 128, 0.07)',
              border: '1px solid rgba(128, 128, 128, 0.14)'
            }}
          >
            <h3 style={{ fontSize: '0.92rem', margin: '0 0 0.45rem 0' }}>
              1. Dados Coletados e Finalidade
            </h3>
            <ul
              style={{
                fontSize: '0.85rem',
                lineHeight: 1.5,
                paddingLeft: '1.15rem',
                margin: 0,
                opacity: 0.9
              }}
            >
              <li style={{ marginBottom: '0.35rem' }}>
                <strong>E-mail:</strong> usado exclusivamente para envio do código único de acesso
                (login sem senha). Nunca é exibido publicamente no ranking.
              </li>
              <li style={{ marginBottom: '0.35rem' }}>
                <strong>Apelido e Progresso:</strong> usados para registrar XP, estrelas, sequência
                de dias e posição no ranking semanal e geral.
              </li>
              <li>
                <strong>Microfone (Pronúncia):</strong> o áudio é processado apenas localmente pelo
                navegador do dispositivo e <strong>não é gravado nem armazenado</strong> no servidor.
              </li>
            </ul>
          </section>

          <section
            style={{
              padding: '0.85rem 1rem',
              borderRadius: '10px',
              backgroundColor: 'rgba(128, 128, 128, 0.07)',
              border: '1px solid rgba(128, 128, 128, 0.14)'
            }}
          >
            <h3 style={{ fontSize: '0.92rem', margin: '0 0 0.35rem 0' }}>
              2. Segurança e Direitos do Titular
            </h3>
            <p style={{ fontSize: '0.85rem', lineHeight: 1.5, margin: 0, opacity: 0.9 }}>
              Seus dados não são comercializados nem compartilhados com terceiros para fins
              publicitários. Você pode consultar ou <strong>excluir sua conta definitivamente</strong>{' '}
              (apagando progresso, lições e histórico) a qualquer momento na aba{' '}
              <strong>Perfil</strong>.
            </p>
          </section>
        </div>

        <p style={{ fontSize: '0.78rem', opacity: 0.65, marginTop: '1rem', marginBottom: 0 }}>
          Controlador responsável: <strong>Gilson Ramos</strong> • Projeto Didático English Path
        </p>

        <button
          type="button"
          className="primary"
          onClick={onClose}
          style={{ marginTop: '1rem', width: '100%' }}
        >
          Li e entendi
        </button>
      </div>
    </div>
  )
}

export function LgpdNotice({ checked, onChange, requireCheckbox = false }) {
  const [open, setOpen] = useState(false)

  const linkStyle = {
    background: 'none',
    border: 'none',
    padding: 0,
    margin: 0,
    width: 'auto',
    display: 'inline',
    font: 'inherit',
    fontWeight: 600,
    color: 'var(--accent, #9aa4ff)',
    textDecoration: 'underline',
    textUnderlineOffset: '3px',
    cursor: 'pointer'
  }

  return (
    <>
      {requireCheckbox ? (
        <label
          style={{
            display: 'flex',
            alignItems: 'center',
            gap: '0.65rem',
            fontSize: '0.82rem',
            lineHeight: 1.4,
            marginTop: '0.75rem',
            padding: '0.65rem 0.8rem',
            borderRadius: '10px',
            backgroundColor: 'rgba(154, 164, 255, 0.08)',
            border: '1px solid rgba(154, 164, 255, 0.22)',
            cursor: 'pointer',
            textAlign: 'left'
          }}
        >
          <input
            type="checkbox"
            checked={checked}
            onChange={(e) => onChange(e.target.checked)}
            style={{
              width: '16px',
              height: '16px',
              margin: 0,
              flexShrink: 0,
              accentColor: 'var(--accent, #9aa4ff)',
              cursor: 'pointer'
            }}
          />
          <span>
            Li e concordo com os{' '}
            <button type="button" onClick={() => setOpen(true)} style={linkStyle}>
              Termos de Uso e Política de Privacidade (LGPD)
            </button>
            .
          </span>
        </label>
      ) : (
        <p
          style={{
            marginTop: '1.1rem',
            paddingTop: '0.85rem',
            borderTop: '1px solid rgba(128, 128, 128, 0.18)',
            fontSize: '0.78rem',
            lineHeight: 1.5,
            textAlign: 'center',
            opacity: 0.78,
            marginBottom: 0
          }}
        >
          Ao continuar, você concorda com nossos{' '}
          <button type="button" onClick={() => setOpen(true)} style={linkStyle}>
            Termos de Uso e Política de Privacidade
          </button>
          .
        </p>
      )}
      <LgpdModal open={open} onClose={() => setOpen(false)} />
    </>
  )
}
