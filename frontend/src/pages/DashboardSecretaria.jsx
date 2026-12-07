import { useEffect, useState } from 'react'
import { api } from '../services/api'

export default function DashboardSecretaria() {
  const [erro, setErro] = useState('')
  const [info, setInfo] = useState('')

  const [usuarios, setUsuarios] = useState([])
  const [cursos, setCursos] = useState([])
  const [disciplinas, setDisciplinas] = useState([])
  const [periodos, setPeriodos] = useState([])

  const [novoUsuario, setNovoUsuario] = useState({
    nome: '', username: '', senha: '', tipo: 'ALUNO', matricula: '', departamento: '',
  })
  const [novoCurso, setNovoCurso] = useState({ nome: '', creditos: 0 })
  const [novaDisc, setNovaDisc] = useState({
    codigo: '', nome: '', creditos: 4, cursoId: '', professorId: '',
  })
  const [novoPeriodo, setNovoPeriodo] = useState({ semestre: '', dataInicio: '', dataFim: '' })

  async function carregar() {
    setErro('')
    try {
      const [u, c, d, p] = await Promise.all([
        api.get('/usuarios'),
        api.get('/cursos'),
        api.get('/disciplinas'),
        api.get('/periodos'),
      ])
      setUsuarios(u || [])
      setCursos(c || [])
      setDisciplinas(d || [])
      setPeriodos(p || [])
    } catch (e) {
      setErro(e.message)
    }
  }

  useEffect(() => {
    carregar()
  }, [])

  function feedback(fn) {
    return async (e) => {
      e.preventDefault()
      setErro('')
      setInfo('')
      try {
        await fn()
        setInfo('Operacao realizada com sucesso.')
        await carregar()
      } catch (err) {
        setErro(err.message)
      }
    }
  }

  const professores = usuarios.filter((u) => u.tipo === 'PROFESSOR')

  return (
    <>
      {erro && <p className="erro">{erro}</p>}
      {info && <p className="sucesso">{info}</p>}

      <div className="card">
        <h2>Periodos de matricula</h2>
        <form
          className="row"
          onSubmit={feedback(() => api.post('/periodos', novoPeriodo))}
        >
          <div>
            <label>Semestre</label>
            <input
              value={novoPeriodo.semestre}
              placeholder="2026/1"
              onChange={(e) => setNovoPeriodo({ ...novoPeriodo, semestre: e.target.value })}
              required
            />
          </div>
          <div>
            <label>Inicio</label>
            <input
              type="date"
              value={novoPeriodo.dataInicio}
              onChange={(e) => setNovoPeriodo({ ...novoPeriodo, dataInicio: e.target.value })}
              required
            />
          </div>
          <div>
            <label>Fim</label>
            <input
              type="date"
              value={novoPeriodo.dataFim}
              onChange={(e) => setNovoPeriodo({ ...novoPeriodo, dataFim: e.target.value })}
              required
            />
          </div>
          <div style={{ flex: '0 0 auto' }}>
            <label>&nbsp;</label>
            <button type="submit">Abrir periodo</button>
          </div>
        </form>
        <table style={{ marginTop: 12 }}>
          <thead>
            <tr>
              <th>Semestre</th>
              <th>Inicio</th>
              <th>Fim</th>
              <th>Situacao</th>
              <th></th>
            </tr>
          </thead>
          <tbody>
            {periodos.map((p) => (
              <tr key={p.id}>
                <td>{p.semestre}</td>
                <td>{p.dataInicio}</td>
                <td>{p.dataFim}</td>
                <td>{p.aberto ? 'Aberto' : 'Fechado'}</td>
                <td>
                  {p.aberto && (
                    <button
                      className="perigo"
                      onClick={feedback(() => api.post('/periodos/fechar'))}
                    >
                      Fechar e apurar
                    </button>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      <div className="card">
        <h2>Cadastrar usuario</h2>
        <form onSubmit={feedback(() => api.post('/usuarios', normalizarUsuario(novoUsuario)))}>
          <div className="row">
            <div>
              <label>Nome</label>
              <input
                value={novoUsuario.nome}
                onChange={(e) => setNovoUsuario({ ...novoUsuario, nome: e.target.value })}
                required
              />
            </div>
            <div>
              <label>Usuario (login)</label>
              <input
                value={novoUsuario.username}
                onChange={(e) => setNovoUsuario({ ...novoUsuario, username: e.target.value })}
                required
              />
            </div>
          </div>
          <div className="row">
            <div>
              <label>Senha</label>
              <input
                type="password"
                value={novoUsuario.senha}
                onChange={(e) => setNovoUsuario({ ...novoUsuario, senha: e.target.value })}
                required
              />
            </div>
            <div>
              <label>Perfil</label>
              <select
                value={novoUsuario.tipo}
                onChange={(e) => setNovoUsuario({ ...novoUsuario, tipo: e.target.value })}
              >
                <option value="ALUNO">Aluno</option>
                <option value="PROFESSOR">Professor</option>
                <option value="SECRETARIA">Secretaria</option>
              </select>
            </div>
          </div>
          {novoUsuario.tipo === 'ALUNO' && (
            <>
              <label>Matricula</label>
              <input
                value={novoUsuario.matricula}
                onChange={(e) => setNovoUsuario({ ...novoUsuario, matricula: e.target.value })}
              />
            </>
          )}
          {novoUsuario.tipo === 'PROFESSOR' && (
            <>
              <label>Departamento</label>
              <input
                value={novoUsuario.departamento}
                onChange={(e) => setNovoUsuario({ ...novoUsuario, departamento: e.target.value })}
              />
            </>
          )}
          <button type="submit" style={{ marginTop: 14 }}>Cadastrar usuario</button>
        </form>

        <table style={{ marginTop: 16 }}>
          <thead>
            <tr>
              <th>Nome</th>
              <th>Usuario</th>
              <th>Perfil</th>
            </tr>
          </thead>
          <tbody>
            {usuarios.map((u) => (
              <tr key={u.id}>
                <td>{u.nome}</td>
                <td>{u.username}</td>
                <td>{u.tipo}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      <div className="card">
        <h2>Cadastrar curso</h2>
        <form
          className="row"
          onSubmit={feedback(() =>
            api.post('/cursos', { ...novoCurso, creditos: Number(novoCurso.creditos) })
          )}
        >
          <div>
            <label>Nome do curso</label>
            <input
              value={novoCurso.nome}
              onChange={(e) => setNovoCurso({ ...novoCurso, nome: e.target.value })}
              required
            />
          </div>
          <div>
            <label>Creditos</label>
            <input
              type="number"
              value={novoCurso.creditos}
              onChange={(e) => setNovoCurso({ ...novoCurso, creditos: e.target.value })}
              required
            />
          </div>
          <div style={{ flex: '0 0 auto' }}>
            <label>&nbsp;</label>
            <button type="submit">Adicionar</button>
          </div>
        </form>
        <table style={{ marginTop: 12 }}>
          <thead>
            <tr>
              <th>Curso</th>
              <th>Creditos</th>
            </tr>
          </thead>
          <tbody>
            {cursos.map((c) => (
              <tr key={c.id}>
                <td>{c.nome}</td>
                <td>{c.creditos}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      <div className="card">
        <h2>Cadastrar disciplina</h2>
        <form
          onSubmit={feedback(() =>
            api.post('/disciplinas', { ...novaDisc, creditos: Number(novaDisc.creditos) })
          )}
        >
          <div className="row">
            <div>
              <label>Codigo</label>
              <input
                value={novaDisc.codigo}
                onChange={(e) => setNovaDisc({ ...novaDisc, codigo: e.target.value })}
                required
              />
            </div>
            <div>
              <label>Nome</label>
              <input
                value={novaDisc.nome}
                onChange={(e) => setNovaDisc({ ...novaDisc, nome: e.target.value })}
                required
              />
            </div>
            <div>
              <label>Creditos</label>
              <input
                type="number"
                value={novaDisc.creditos}
                onChange={(e) => setNovaDisc({ ...novaDisc, creditos: e.target.value })}
                required
              />
            </div>
          </div>
          <div className="row">
            <div>
              <label>Curso</label>
              <select
                value={novaDisc.cursoId}
                onChange={(e) => setNovaDisc({ ...novaDisc, cursoId: e.target.value })}
              >
                <option value="">-- selecione --</option>
                {cursos.map((c) => (
                  <option key={c.id} value={c.id}>{c.nome}</option>
                ))}
              </select>
            </div>
            <div>
              <label>Professor</label>
              <select
                value={novaDisc.professorId}
                onChange={(e) => setNovaDisc({ ...novaDisc, professorId: e.target.value })}
              >
                <option value="">-- selecione --</option>
                {professores.map((p) => (
                  <option key={p.id} value={p.id}>{p.nome}</option>
                ))}
              </select>
            </div>
          </div>
          <button type="submit" style={{ marginTop: 14 }}>Adicionar disciplina</button>
        </form>
        <table style={{ marginTop: 16 }}>
          <thead>
            <tr>
              <th>Codigo</th>
              <th>Disciplina</th>
              <th>Creditos</th>
              <th>Inscritos</th>
              <th>Status</th>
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
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </>
  )
}

function normalizarUsuario(u) {
  return {
    nome: u.nome,
    username: u.username,
    senha: u.senha,
    tipo: u.tipo,
    matricula: u.tipo === 'ALUNO' ? u.matricula : null,
    departamento: u.tipo === 'PROFESSOR' ? u.departamento : null,
  }
}
