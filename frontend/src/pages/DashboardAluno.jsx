import { useEffect, useState } from 'react'
import { api } from '../services/api'

export default function DashboardAluno() {
  const [disciplinas, setDisciplinas] = useState([])
  const [matricula, setMatricula] = useState(null)
  const [cobrancas, setCobrancas] = useState([])
  const [periodo, setPeriodo] = useState(null)
  const [erro, setErro] = useState('')
  const [info, setInfo] = useState('')

  async function carregar() {
    setErro('')
    try {
      const [disc, per] = await Promise.all([
        api.get('/disciplinas'),
        api.get('/periodos/aberto').catch(() => null),
      ])
      setDisciplinas(disc || [])
      setPeriodo(per)
      setMatricula(await api.get('/matriculas/minha').catch(() => null))
      setCobrancas(await api.get('/cobrancas/minhas').catch(() => []))
    } catch (e) {
      setErro(e.message)
    }
  }

  useEffect(() => {
    carregar()
  }, [])

  const matriculadas = new Set((matricula?.itens || []).map((i) => i.disciplinaId))
  const nomeDisciplina = (id) => disciplinas.find((d) => d.id === id)?.nome || id

  async function inscrever(disciplinaId, tipo) {
    setErro('')
    setInfo('')
    try {
      await api.post('/matriculas/inscrever', { disciplinaId, tipo })
      setInfo('Inscricao realizada com sucesso.')
      await carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  async function cancelar(disciplinaId) {
    setErro('')
    setInfo('')
    try {
      await api.del(`/matriculas/cancelar/${disciplinaId}`)
      setInfo('Matricula cancelada.')
      await carregar()
    } catch (e) {
      setErro(e.message)
    }
  }

  const obrigatorias = (matricula?.itens || []).filter((i) => i.tipo === 'OBRIGATORIA').length
  const optativas = (matricula?.itens || []).filter((i) => i.tipo === 'OPTATIVA').length

  return (
    <>
      <div className="card">
        <h2>Periodo de matriculas</h2>
        {periodo ? (
          <p>
            Semestre <strong>{periodo.semestre}</strong> aberto para matriculas.
          </p>
        ) : (
          <p className="muted">Nenhum periodo de matriculas aberto no momento.</p>
        )}
        <p className="muted">
          Obrigatorias: {obrigatorias}/4 &nbsp;|&nbsp; Optativas: {optativas}/2
        </p>
      </div>

      {erro && <p className="erro">{erro}</p>}
      {info && <p className="sucesso">{info}</p>}

      <div className="card">
        <h2>Disciplinas disponiveis</h2>
        <table>
          <thead>
            <tr>
              <th>Codigo</th>
              <th>Disciplina</th>
              <th>Creditos</th>
              <th>Inscritos</th>
              <th>Status</th>
              <th>Acoes</th>
            </tr>
          </thead>
          <tbody>
            {disciplinas.map((d) => (
              <tr key={d.id}>
                <td>{d.codigo}</td>
                <td>{d.nome}</td>
                <td>{d.creditos}</td>
                <td>{d.inscritos}/60</td>
                <td>
                  <span className={`badge ${d.status}`}>{d.status}</span>
                </td>
                <td>
                  {matriculadas.has(d.id) ? (
                    <button className="perigo" onClick={() => cancelar(d.id)} disabled={!periodo}>
                      Cancelar
                    </button>
                  ) : (
                    <div className="row" style={{ gap: 6 }}>
                      <button
                        onClick={() => inscrever(d.id, 'OBRIGATORIA')}
                        disabled={!periodo || d.status !== 'ABERTA'}
                      >
                        Obrigatoria
                      </button>
                      <button
                        className="secundario"
                        onClick={() => inscrever(d.id, 'OPTATIVA')}
                        disabled={!periodo || d.status !== 'ABERTA'}
                      >
                        Optativa
                      </button>
                    </div>
                  )}
                </td>
              </tr>
            ))}
            {disciplinas.length === 0 && (
              <tr>
                <td colSpan="6" className="muted">
                  Nenhuma disciplina cadastrada.
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>

      <div className="card">
        <h2>Minhas cobrancas</h2>
        <table>
          <thead>
            <tr>
              <th>Semestre</th>
              <th>Valor</th>
              <th>Status</th>
            </tr>
          </thead>
          <tbody>
            {cobrancas.map((c) => (
              <tr key={c.id}>
                <td>{c.semestre}</td>
                <td>R$ {c.valor.toFixed(2)}</td>
                <td>{c.status}</td>
              </tr>
            ))}
            {cobrancas.length === 0 && (
              <tr>
                <td colSpan="3" className="muted">
                  Nenhuma cobranca gerada ainda.
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>
    </>
  )
}
