import { useState } from 'react'
import { useAuth } from '../context/AuthContext.jsx'
import { auth } from '../services/api'

export default function Login() {
  const { entrar } = useAuth()
  const [username, setUsername] = useState('')
  const [senha, setSenha] = useState('')
  const [erro, setErro] = useState('')
  const [info, setInfo] = useState('')
  const [enviando, setEnviando] = useState(false)

  async function handleSubmit(e) {
    e.preventDefault()
    setErro('')
    setEnviando(true)
    try {
      await entrar(username, senha)
    } catch {
      setErro('Usuario ou senha invalidos.')
    } finally {
      setEnviando(false)
    }
  }

  async function inicializar() {
    setErro('')
    setInfo('')
    try {
      const r = await auth.seed()
      setInfo(
        r.username
          ? `Conta inicial criada. Login: ${r.username} / Senha: ${r.senha}`
          : r.mensagem
      )
    } catch (e) {
      setErro(e.message)
    }
  }

  return (
    <div className="login-wrapper">
      <form className="card login-card" onSubmit={handleSubmit}>
        <h2>Acessar o sistema</h2>
        <p className="muted">Informe seu usuario e senha para continuar.</p>

        <label htmlFor="username">Usuario</label>
        <input
          id="username"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
          autoComplete="username"
          required
        />

        <label htmlFor="senha">Senha</label>
        <input
          id="senha"
          type="password"
          value={senha}
          onChange={(e) => setSenha(e.target.value)}
          autoComplete="current-password"
          required
        />

        {erro && <p className="erro">{erro}</p>}
        {info && <p className="sucesso">{info}</p>}

        <button type="submit" disabled={enviando} style={{ width: '100%', marginTop: 16 }}>
          {enviando ? 'Entrando...' : 'Entrar'}
        </button>

        <button
          type="button"
          className="secundario"
          style={{ width: '100%', marginTop: 10 }}
          onClick={inicializar}
        >
          Inicializar sistema (primeiro acesso)
        </button>
      </form>
    </div>
  )
}
