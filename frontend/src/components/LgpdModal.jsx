import { useState } from 'react'

export default function LgpdModal({ open, onClose }) {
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
        backgroundColor: 'rgba(0, 0, 0, 0.6)',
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
          maxWidth: '540px',
          width: '100%',
          maxHeight: '85vh',
          overflowY: 'auto',
          textAlign: 'left',
          padding: '1.5rem'
        }}
      >
        <h2 id="lgpd-title" style={{ marginTop: 0 }}>
          Termos de Uso e Política de Privacidade (LGPD)
        </h2>

        <p style={{ fontSize: '0.9rem', lineHeight: 1.5 }}>
          Esta plataforma (<strong>English Path</strong>) foi desenvolvida exclusivamente para{' '}
          <strong>fins didáticos</strong> e segue os princípios da Lei Geral de Proteção de Dados
          (<strong>Lei nº 13.709/2018 — LGPD</strong>).
        </p>

        <h3 style={{ fontSize: '1rem', marginBottom: '0.3rem' }}>1. Dados Coletados e Finalidade</h3>
        <ul style={{ fontSize: '0.9rem', lineHeight: 1.5, paddingLeft: '1.2rem' }}>
          <li>
            <strong>E-mail:</strong> utilizado exclusivamente para envio do código único de acesso
            (autenticação sem senha) e identificação da conta. Nunca é exibido publicamente no ranking.
          </li>
          <li>
            <strong>Apelido e Progresso (XP, estrelas e fases):</strong> utilizados para registrar sua
            evolução nos estudos e exibir sua posição no ranking semanal e geral.
          </li>
          <li>
            <strong>Microfone (Pronúncia):</strong> o áudio falado nos exercícios é processado apenas
            pelo navegador do seu dispositivo para avaliação imediata e <strong>não é gravado nem
            armazenado</strong> em nossos servidores.
          </li>
        </ul>

        <h3 style={{ fontSize: '1rem', marginBottom: '0.3rem' }}>2. Compartilhamento e Segurança</h3>
        <p style={{ fontSize: '0.9rem', lineHeight: 1.5 }}>
          Seus dados não são vendidos nem compartilhados para fins comerciais. O endereço de e-mail
          é processado apenas pelo serviço de disparo transacional para entrega do código de login.
        </p>

        <h3 style={{ fontSize: '1rem', marginBottom: '0.3rem' }}>3. Seus Direitos como Titular</h3>
        <p style={{ fontSize: '0.9rem', lineHeight: 1.5 }}>
          A qualquer momento você pode consultar seus dados ou solicitar a{' '}
          <strong>exclusão definitiva da sua conta e de todo o histórico</strong> diretamente na
          aba <strong>Perfil</strong> da plataforma.
        </p>

        <p style={{ fontSize: '0.85rem', opacity: 0.8 }}>
          <strong>Controlador / Responsável:</strong> Gilson Ramos (Projeto Didático English Path).
        </p>

        <button type="button" className="primary" onClick={onClose} style={{ marginTop: '0.75rem' }}>
          Entendi e fechar
        </button>
      </div>
    </div>
  )
}

export function LgpdNotice({ checked, onChange, requireCheckbox = false }) {
  const [open, setOpen] = useState(false)

  return (
    <>
      {requireCheckbox ? (
        <label
          style={{
            display: 'flex',
            alignItems: 'flex-start',
            gap: '0.5rem',
            fontSize: '0.85rem',
            marginTop: '0.5rem',
            cursor: 'pointer'
          }}
        >
          <input
            type="checkbox"
            checked={checked}
            onChange={(e) => onChange(e.target.checked)}
            style={{ width: 'auto', marginTop: '0.2rem' }}
          />
          <span>
            Li e concordo com os{' '}
            <button
              type="button"
              className="link"
              onClick={() => setOpen(true)}
              style={{ display: 'inline', padding: 0, fontSize: 'inherit' }}
            >
              Termos de Uso e Política de Privacidade (LGPD)
            </button>
            .
          </span>
        </label>
      ) : (
        <p className="hint" style={{ marginTop: '0.75rem' }}>
          Ao continuar, você concorda com nossos{' '}
          <button
            type="button"
            className="link"
            onClick={() => setOpen(true)}
            style={{ display: 'inline', padding: 0, fontSize: 'inherit' }}
          >
            Termos de Uso e Política de Privacidade (LGPD)
          </button>
          .
        </p>
      )}
      <LgpdModal open={open} onClose={() => setOpen(false)} />
    </>
  )
}
