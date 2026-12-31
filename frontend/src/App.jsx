import { useCallback, useState } from 'react'
import { api, session } from './api'
import ErrorMessage from './components/ErrorMessage'
import AppBar from './components/layout/AppBar'
import TabBar from './components/layout/TabBar'
import { useGameData } from './hooks/useGameData'
import AdminScreen from './screens/AdminScreen'
import LessonScreen from './screens/LessonScreen'
import LoginScreen from './screens/LoginScreen'
import PathScreen from './screens/PathScreen'
import ProfileScreen from './screens/ProfileScreen'
import RankingScreen from './screens/RankingScreen'

export default function App() {
  const [lesson, setLesson] = useState(null)
  const [admin, setAdmin] = useState(false)
  const [tab, setTab] = useState('path')

  const resetNavigation = useCallback(() => {
    setLesson(null)
    setAdmin(false)
    setTab('path')
  }, [])

  const { data, loading, error, refresh, enter, call, signOut, deleteAccount } = useGameData(resetNavigation)

  async function openLesson(request) {
    const started = await call(request)
    if (!started) return
    setLesson(started)
    window.scrollTo(0, 0)
  }

  function selectTab(id) {
    setTab(id)
    window.scrollTo(0, 0)
  }

  function backToPath() {
    setLesson(null)
    setAdmin(false)
    void refresh()
  }

  const alert = <ErrorMessage message={error} banner />

  if (loading) return <main className="center">Carregando…</main>
  if (!data) {
    return (
      <main>
        {alert}
        {session.read()
          ? <button className="primary" onClick={() => void refresh()}>Tentar de novo</button>
          : <LoginScreen onLogin={enter} />}
      </main>
    )
  }
  if (lesson) return <main>{alert}<LessonScreen initialLesson={lesson} onExit={backToPath} /></main>
  if (admin) return <main><AdminScreen phases={data.phases} onExit={backToPath} /></main>

  return (
    <>
      <AppBar xp={data.player.xp} />
      <main className="with-nav">
        {alert}
        {tab === 'path' && (
          <PathScreen phases={data.phases} player={data.player}
            onStart={(id) => void openLesson(() => api.startLesson(id))}
            onReview={() => void openLesson(api.startReview)} />
        )}
        {tab === 'ranking' && <RankingScreen ranking={data.ranking} />}
        {tab === 'profile' && (
          <ProfileScreen player={data.player} phases={data.phases} onLogout={signOut} onDelete={deleteAccount}
            onAdmin={() => setAdmin(true)} />
        )}
      </main>
      <TabBar current={tab} onSelect={selectTab} />
    </>
  )
}
