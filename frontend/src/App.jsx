import { Navigate, Route, Routes } from 'react-router-dom'
import { useAuth } from './context/AuthContext.jsx'
import Login from './pages/Login.jsx'
import Layout from './components/Layout.jsx'
import DashboardAluno from './pages/DashboardAluno.jsx'
import DashboardProfessor from './pages/DashboardProfessor.jsx'
import DashboardSecretaria from './pages/DashboardSecretaria.jsx'

function Home() {
  const { usuario } = useAuth()
  if (usuario.tipo === 'ALUNO') return <DashboardAluno />
  if (usuario.tipo === 'PROFESSOR') return <DashboardProfessor />
  return <DashboardSecretaria />
}

export default function App() {
  const { usuario, carregando } = useAuth()

  if (carregando) {
    return <div className="container">Carregando...</div>
  }

  if (!usuario) {
    return (
      <Routes>
        <Route path="/login" element={<Login />} />
        <Route path="*" element={<Navigate to="/login" replace />} />
      </Routes>
    )
  }

  return (
    <Routes>
      <Route element={<Layout />}>
        <Route path="/" element={<Home />} />
        <Route path="*" element={<Navigate to="/" replace />} />
      </Route>
    </Routes>
  )
}
