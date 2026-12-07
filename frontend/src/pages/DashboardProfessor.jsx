import { useEffect, useState } from 'react'
import { api } from '../services/api'

export default function DashboardProfessor() {
  const [disciplinas, setDisciplinas] = useState([])
  const [selecionada, setSelecionada] = useState('')
  const [matriculas, setMatriculas] = useState([])
  const [alunos, setAlunos] = useState({})
  const [erro, setErro] = useState('')

  useEffect(() => {
    api
      .get('/disciplinas')
      .then((d) => setDisciplinas(d || []))
      .catch((e) => setErro(e.message))
  }, [])

  async function verAlunos(disciplinaId) {
    setErro('')
    setSelecionada(disciplinaId)
    try {
      const mats = await api.get(`/matriculas/disciplina/${disciplinaId}`)
      setMatriculas(mats || [])
      // Resolve nomes de alunos consultando a colecao de usuarios.
      const mapa = {}
      await Promise.all(
        (mats || []).map(async (m) => {
          if (!mapa[m.alunoId]) {
            try {
              const u = await api.get(`/usuarios/${m.alunoId}`)
              mapa[m.alunoId] = u.nome
            } catch {
              mapa[m.alunoId] = m.alunoId
            }
          }
        })
      )
      setAlunos(mapa)
    } catch (e) {
      setErro(e.message)
      setMatriculas([])
    }
  }

  return (
    <>
      <div className="card">
        <h2>Minhas disciplinas</h2>
        <p className="muted">Selecione uma disciplina para ver os alunos matriculados.</p>
        {erro && <p className="erro">{erro}</p>}
        <table>
          <thead>
            <tr>
              <th>Codigo</th>
              <th>Disciplina</th>
              <th>Inscritos</th>
              <th>Status</th>
              <th></th>
            </tr>
          </thead>
          <tbody>
            {disciplinas.map((d) => (
              <tr key={d.id}>
                <td>{d.codigo}</td>
                <td>{d.nome}</td>
                <td>{d.inscritos}/60</td>
                <td>
                  <span className={`badge ${d.status}`}>{d.status}</span>
                </td>
                <td>
                  <button className="secundario" onClick={() => verAlunos(d.id)}>
                    Ver alunos
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {selecionada && (
        <div className="card">
          <h2>Alunos matriculados</h2>
          <table>
            <thead>
              <tr>
                <th>Aluno</th>
                <th>Semestre</th>
              </tr>
            </thead>
            <tbody>
              {matriculas.map((m) => (
                <tr key={m.id}>
                  <td>{alunos[m.alunoId] || m.alunoId}</td>
                  <td>{m.semestre}</td>
                </tr>
              ))}
              {matriculas.length === 0 && (
                <tr>
                  <td colSpan="2" className="muted">
                    Nenhum aluno matriculado nesta disciplina.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      )}
    </>
  )
}
