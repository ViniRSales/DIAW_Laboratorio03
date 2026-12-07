import { Outlet } from 'react-router-dom'
import { useAuth } from '../context/AuthContext.jsx'

const rotulos = { ALUNO: 'Aluno', PROFESSOR: 'Professor', SECRETARIA: 'Secretaria' }

export default function Layout() {
  const { usuario, sair } = useAuth()
  return (
    <>
      <header className="topbar">
        <h1>Sistema de Matriculas - PUC Minas</h1>
        <div className="user">
          {usuario.nome} ({rotulos[usuario.tipo]}){' '}
          <button className="secundario" style={{ marginLeft: 12 }} onClick={sair}>
            Sair
          </button>
        </div>
      </header>
      <main className="container">
        <Outlet />
      </main>
    </>
  )
}
