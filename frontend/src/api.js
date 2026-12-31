const TOKEN_KEY = 'learn-english.token'
let cachedToken = null

export const session = {
  read() {
    if (cachedToken) return cachedToken
    try { cachedToken = localStorage.getItem(TOKEN_KEY) } catch { /* armazenamento indisponível */ }
    return cachedToken
  },
  save(token) {
    cachedToken = token
    try { localStorage.setItem(TOKEN_KEY, token) } catch { /* vale só nesta aba */ }
  },
  clear() {
    cachedToken = null
    try { localStorage.removeItem(TOKEN_KEY) } catch { /* armazenamento indisponível */ }
  },
}

export class ApiError extends Error {
  constructor(status, message) {
    super(message)
    this.status = status
  }
}

async function request(path, method = 'GET', body) {
  const token = session.read()
  let response
  try {
    response = await fetch(`/api${path}`, {
      method,
      headers: {
        ...(body === undefined ? {} : { 'Content-Type': 'application/json' }),
        ...(token ? { Authorization: `Bearer ${token}` } : {}),
      },
      body: body === undefined ? undefined : JSON.stringify(body),
    })
  } catch {
    throw new ApiError(0, 'Sem conexão com o servidor.')
  }
  const text = await response.text()
  let data = null
  try { data = text ? JSON.parse(text) : null } catch { /* resposta que não é JSON */ }
  if (!response.ok) throw new ApiError(response.status, data?.detail ?? 'Algo deu errado. Tente de novo.')
  return data
}

export const api = {
  requestCode: (email) => request('/auth/code', 'POST', { email }),
  verify: (email, code, nickname) => request('/auth/verify', 'POST', { email, code, nickname }),
  logout: () => request('/auth/logout', 'POST'),
  me: () => request('/players/me'),
  deleteAccount: () => request('/players/me', 'DELETE'),
  path: () => request('/phases'),
  ranking: (period) => request(`/ranking?period=${period}`),
  startLesson: (phaseId) => request(`/phases/${phaseId}/lessons`, 'POST', {}),
  startReview: () => request('/reviews', 'POST', {}),
  answer: (lessonId, body) => request(`/lessons/${lessonId}/answers`, 'POST', body),
  adminQuestions: (phaseId) => request(`/admin/phases/${phaseId}/questions`),
  saveQuestion: (id, form) => request(id ? `/admin/questions/${id}` : '/admin/questions', id ? 'PUT' : 'POST', form),
  removeQuestion: (id) => request(`/admin/questions/${id}`, 'DELETE'),
}
