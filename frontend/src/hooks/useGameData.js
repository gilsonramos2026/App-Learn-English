import { useCallback, useEffect, useState } from 'react'
import { api, session } from '../api'

/** Sessão e dados do jogador. onSessionEnd limpa o estado de navegação de quem usa o hook. */
export function useGameData(onSessionEnd) {
  const [data, setData] = useState(null)
  const [loading, setLoading] = useState(() => !!session.read())
  const [error, setError] = useState('')

  const endSession = useCallback(() => {
    session.clear()
    setData(null)
    setError('')
    onSessionEnd()
  }, [onSessionEnd])

  const handleError = useCallback((e) => {
    if (e.status === 401) endSession()
    else setError(e.message)
  }, [endSession])

  const refresh = useCallback(async () => {
    setError('')
    try {
      const [player, phases, week, all] = await Promise.all([api.me(), api.path(), api.ranking('week'), api.ranking('all')])
      setData({ player, phases, ranking: { week, all } })
    } catch (e) {
      handleError(e)
    } finally {
      setLoading(false)
    }
  }, [handleError])

  useEffect(() => {
    if (session.read()) void refresh()
  }, [refresh])

  const enter = useCallback(() => {
    setLoading(true)
    void refresh()
  }, [refresh])

  /** Executa uma chamada à API tratando o erro; devolve undefined quando falha. */
  const call = useCallback(async (request) => {
    setError('')
    try {
      return await request()
    } catch (e) {
      handleError(e)
    }
  }, [handleError])

  // só apaga o token do aparelho depois que o servidor confirmar
  const signOut = () => call(async () => { await api.logout(); endSession() })
  const deleteAccount = () => call(async () => { await api.deleteAccount(); endSession() })

  return { data, loading, error, refresh, enter, call, signOut, deleteAccount }
}
