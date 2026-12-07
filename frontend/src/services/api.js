// Cliente HTTP minimalista para a API do back-end.
// Usa cookies de sessao (credentials: 'include') para manter o login.

const BASE = import.meta.env.VITE_API_URL || '/api'

async function request(path, { method = 'GET', body } = {}) {
  const options = {
    method,
    credentials: 'include',
    headers: { 'Content-Type': 'application/json' },
  }
  if (body !== undefined) {
    options.body = JSON.stringify(body)
  }

  const res = await fetch(`${BASE}${path}`, options)

  if (res.status === 204) return null

  let data = null
  const text = await res.text()
  if (text) {
    try {
      data = JSON.parse(text)
    } catch {
      data = text
    }
  }

  if (!res.ok) {
    const mensagem = (data && data.mensagem) || `Erro ${res.status}`
    throw new Error(mensagem)
  }
  return data
}

export const api = {
  get: (path) => request(path),
  post: (path, body) => request(path, { method: 'POST', body }),
  put: (path, body) => request(path, { method: 'PUT', body }),
  del: (path) => request(path, { method: 'DELETE' }),
}

// Endpoints de autenticacao.
export const auth = {
  login: (username, senha) => api.post('/auth/login', { username, senha }),
  logout: () => api.post('/auth/logout'),
  me: () => api.get('/auth/me'),
  seed: () => api.post('/setup/seed'),
}
