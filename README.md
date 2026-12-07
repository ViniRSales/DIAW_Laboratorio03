# 🎓 Sistema de Matrículas Universitárias 👨‍💻

> [!NOTE]
> Sistema web para informatizar o processo de matrículas de uma universidade: a secretaria mantém cursos, disciplinas e usuários; os alunos se matriculam e cancelam matrículas dentro do período aberto; os professores consultam os alunos de cada disciplina. Desenvolvido para o **Laboratório 03 da disciplina DIAW** (Engenharia de Software — PUC Minas).

---

## 🚧 Status do Projeto

![Java](https://img.shields.io/badge/Java-25-007ec6?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.x-007ec6?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9-007ec6?style=for-the-badge&logo=apachemaven&logoColor=white)
![React](https://img.shields.io/badge/React-19-007ec6?style=for-the-badge&logo=react&logoColor=white)
![Vite](https://img.shields.io/badge/Vite-7-007ec6?style=for-the-badge&logo=vite&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB_Atlas-47A248?style=for-the-badge&logo=mongodb&logoColor=white)

Protótipo funcional: back-end, front-end, autenticação e persistência implementados.

---

## 📚 Índice
- [Sobre o Projeto](#-sobre-o-projeto)
- [Modelo de Análise](#-modelo-de-análise)
  - [Diagrama de Casos de Uso](#diagrama-de-casos-de-uso)
  - [Histórias de Usuário](#histórias-de-usuário)
- [Projeto Estrutural](#-projeto-estrutural)
  - [Diagrama de Classes](#diagrama-de-classes)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
- [Instalação e Execução](#-instalação-e-execução)
  - [Pré-requisitos](#pré-requisitos)
  - [Variáveis de Ambiente](#variáveis-de-ambiente)
  - [Back-end (Spring Boot)](#back-end-spring-boot)
  - [Front-end (React + Vite)](#front-end-react--vite)
  - [Primeiro Acesso](#primeiro-acesso)
- [Endpoints da API](#-endpoints-da-api)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Testes](#-testes)
- [Documentações Utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Licença](#-licença)

---

## 📝 Sobre o Projeto

Uma universidade pretende informatizar seu sistema de matrículas. A secretaria gera o currículo de cada semestre e mantém as informações sobre disciplinas, professores e alunos.

Regras de negócio atendidas pelo sistema:

- Cada **curso** tem um nome, um número de créditos e é constituído por diversas **disciplinas**.
- Um **aluno** pode se matricular em até **4 disciplinas obrigatórias** (1ª opção) e em até **2 optativas** (alternativas).
- Existem **períodos de matrícula**; durante eles o aluno pode se matricular e/ou cancelar matrículas.
- Uma disciplina só fica **ativa** (ocorre no semestre seguinte) se tiver **pelo menos 3 inscritos** ao final do período. Caso contrário, é **cancelada**.
- O número **máximo é de 60 inscritos** por disciplina; ao atingir esse número, as matrículas na disciplina são encerradas.
- Após o aluno se inscrever em um semestre, o **sistema de cobranças é notificado** para que o aluno possa ser cobrado pelas disciplinas.
- Os **professores** consultam os alunos matriculados em cada disciplina.
- Todos os usuários possuem **senha**, validada no login.

---

## 🔎 Modelo de Análise

### Diagrama de Casos de Uso

<p align="center">
  <img src="docs/diagramas/casos-de-uso.png" alt="Diagrama de Casos de Uso" width="720px">
</p>

> Fonte editável: [`docs/diagramas/casos-de-uso.puml`](docs/diagramas/casos-de-uso.puml)

### Histórias de Usuário

**Autenticação (todos os usuários)**

- **US01 —** Como **usuário** (aluno, professor ou secretaria), quero **efetuar login com usuário e senha** para acessar as funcionalidades do meu perfil com segurança.
- **US02 —** Como **usuário autenticado**, quero **encerrar minha sessão (logout)** para proteger meu acesso.

**Aluno**

- **US03 —** Como **aluno**, quero **ver as disciplinas disponíveis** no semestre, com créditos, número de inscritos e situação, para decidir minhas matrículas.
- **US04 —** Como **aluno**, quero **me matricular em disciplinas obrigatórias (até 4)** para compor minha 1ª opção de semestre.
- **US05 —** Como **aluno**, quero **me matricular em disciplinas optativas (até 2)** para complementar minha grade.
- **US06 —** Como **aluno**, quero **cancelar uma matrícula** durante o período para ajustar minha grade.
- **US07 —** Como **aluno**, quero **consultar minha matrícula do semestre corrente** para conferir as disciplinas em que estou inscrito.
- **US08 —** Como **aluno**, quero **consultar minhas cobranças** para saber o valor devido pelas disciplinas do semestre.

**Professor**

- **US09 —** Como **professor**, quero **consultar os alunos matriculados em cada uma das minhas disciplinas** para acompanhar a turma.

**Secretaria**

- **US10 —** Como **secretaria**, quero **cadastrar usuários** (alunos, professores e secretaria), definindo login e senha.
- **US11 —** Como **secretaria**, quero **cadastrar e manter cursos** (nome e créditos).
- **US12 —** Como **secretaria**, quero **cadastrar e manter disciplinas**, associando-as a um curso e a um professor.
- **US13 —** Como **secretaria**, quero **abrir um período de matrículas** para um semestre.
- **US14 —** Como **secretaria**, quero **fechar o período e apurar as disciplinas** (ativar as que têm ≥ 3 inscritos e cancelar as demais).

**Regras automáticas do sistema**

- **US15 —** Como **sistema**, devo **encerrar as matrículas de uma disciplina ao atingir 60 inscritos**.
- **US16 —** Como **sistema**, devo **notificar o sistema de cobranças** sempre que a matrícula de um aluno é criada ou alterada.

---

## 🏗 Projeto Estrutural

### Diagrama de Classes

<p align="center">
  <img src="docs/diagramas/diagrama-de-classes.png" alt="Diagrama de Classes" width="820px">
</p>

> Fonte editável: [`docs/diagramas/diagrama-de-classes.puml`](docs/diagramas/diagrama-de-classes.puml)

As classes, atributos e assinaturas de métodos modelados no diagrama estão implementados no projeto Spring Boot em [`backend/src/main/java/br/pucminas/diaw/matriculas/model`](backend/src/main/java/br/pucminas/diaw/matriculas/model).

---

## 🎥 Demonstração

Telas do protótipo em execução, com dados reais persistidos no **MongoDB Atlas**.

| Tela de Login | Painel da Secretaria |
| :---: | :---: |
| <img src="docs/telas/01-login.png" alt="Tela de login" width="420px"> | <img src="docs/telas/02-secretaria.png" alt="Painel da secretaria" width="420px"> |
| **Painel do Aluno** | **Painel do Professor** |
| <img src="docs/telas/03-aluno.png" alt="Painel do aluno" width="420px"> | <img src="docs/telas/04-professor.png" alt="Painel do professor" width="420px"> |

- **Secretaria:** cadastro de usuários, cursos, disciplinas e abertura/fechamento de períodos.
- **Aluno:** matrícula e cancelamento (limites 4 obrigatórias / 2 optativas), grade e cobrança gerada automaticamente.
- **Professor:** consulta dos alunos matriculados em cada disciplina.

---

## ✨ Funcionalidades Principais

- 🔐 **Autenticação por sessão** com usuário e senha (senha persistida em BCrypt) para alunos, professores e secretaria.
- 🧑‍🎓 **Matrícula e cancelamento** de disciplinas pelo aluno, respeitando os limites de 4 obrigatórias e 2 optativas.
- 📋 **Gestão acadêmica** pela secretaria: usuários, cursos, disciplinas e períodos de matrícula.
- 🧮 **Regras de disciplina**: encerramento ao atingir 60 inscritos; apuração de ATIVA/CANCELADA (mínimo de 3) ao fechar o período.
- 💰 **Integração com cobrança**: geração automática da cobrança do aluno a cada alteração de matrícula.
- 👩‍🏫 **Consulta do professor**: lista de alunos matriculados por disciplina.
- 🛡️ **Autorização por perfil** com Spring Security.

---

## 🛠 Tecnologias Utilizadas

### 🖥️ Back-end
- **Linguagem:** Java 25 (JDK 25)
- **Framework:** Spring Boot 4.0.x (Web, Data MongoDB, Security, Validation)
- **Build:** Apache Maven
- **Banco de dados:** MongoDB Atlas (Spring Data MongoDB)
- **Autenticação:** Spring Security + BCrypt (sessão)

### 💻 Front-end
- **Biblioteca:** React 19
- **Build tool:** Vite 7
- **Roteamento:** React Router
- **HTTP:** Fetch API com cookie de sessão

---

## 🏗 Arquitetura

Arquitetura em camadas no back-end (Controller → Service → Repository), com o front-end desacoplado consumindo a API REST.

<p align="center">
  <img src="docs/diagramas/arquitetura.png" alt="Diagrama de Arquitetura" width="640px">
</p>

- **Controllers** expõem a API REST e aplicam as regras de autorização (Spring Security).
- **Services** concentram as regras de negócio (limites de matrícula, status de disciplina, notificação de cobrança).
- **Repositories** (Spring Data MongoDB) persistem os documentos no MongoDB Atlas.
- O **sistema de cobranças** é acionado pelo `MatriculaService` a cada alteração de matrícula, conforme a especificação.

---

## 🔧 Instalação e Execução

### Pré-requisitos
- **Java JDK 25**
- **Apache Maven 3.9+**
- **Node.js 18+** e **npm**
- Uma conta no **MongoDB Atlas** (ou um MongoDB local para desenvolvimento)

### Variáveis de Ambiente

**Back-end** — copie [`backend/.env.example`](backend/.env.example) e defina as variáveis (ou exporte no sistema):

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `MONGODB_URI` | URI de conexão com o MongoDB Atlas. | `mongodb+srv://usuario:senha@cluster0.xxxx.mongodb.net/matriculas` |
| `SERVER_PORT` | Porta do back-end. | `8080` |
| `FRONTEND_ORIGIN` | Origem liberada no CORS. | `http://localhost:5173` |

**Front-end** — copie [`frontend/.env.example`](frontend/.env.example). Em desenvolvimento, o Vite faz proxy de `/api` para `http://localhost:8080`.

### Back-end (Spring Boot)

```bash
cd backend
# defina MONGODB_URI no ambiente antes de rodar
mvn spring-boot:run
```
🚀 Disponível em **http://localhost:8080**.

### Front-end (React + Vite)

```bash
cd frontend
npm install
npm run dev
```
🎨 Disponível em **http://localhost:5173**.

### Primeiro Acesso

O sistema inicia sem usuários. Na tela de login, clique em **"Inicializar sistema (primeiro acesso)"** (ou faça `POST /api/setup/seed`) para criar a conta inicial da secretaria:

- **Usuário:** `secretaria`
- **Senha:** `secretaria123`

Com essa conta, cadastre os demais usuários, cursos, disciplinas e abra um período de matrículas.

---

## 🔌 Endpoints da API

| Método | Rota | Perfil | Descrição |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/login` | público | Autentica e abre a sessão |
| `POST` | `/api/auth/logout` | autenticado | Encerra a sessão |
| `GET` | `/api/auth/me` | autenticado | Usuário logado |
| `POST` | `/api/setup/seed` | público | Cria a secretaria inicial (apenas se não houver usuários) |
| `GET/POST/DELETE` | `/api/usuarios` | Secretaria | Gestão de usuários |
| `GET` | `/api/cursos` | autenticado | Lista cursos |
| `POST/PUT/DELETE` | `/api/cursos` | Secretaria | Gestão de cursos |
| `GET` | `/api/disciplinas` | autenticado | Lista disciplinas |
| `POST/PUT/DELETE` | `/api/disciplinas` | Secretaria | Gestão de disciplinas |
| `GET/POST` | `/api/periodos` | Secretaria | Lista/abre período |
| `POST` | `/api/periodos/fechar` | Secretaria | Fecha período e apura disciplinas |
| `POST` | `/api/matriculas/inscrever` | Aluno | Matrícula em disciplina |
| `DELETE` | `/api/matriculas/cancelar/{disciplinaId}` | Aluno | Cancela matrícula |
| `GET` | `/api/matriculas/minha` | Aluno | Matrícula do semestre corrente |
| `GET` | `/api/matriculas/disciplina/{id}` | Professor/Secretaria | Alunos da disciplina |
| `GET` | `/api/cobrancas/minhas` | Aluno | Cobranças do aluno |

---

## 📂 Estrutura de Pastas

```
.
├── README.md
├── .gitignore
├── docs/
│   └── diagramas/              # Modelos UML (.puml editáveis + .png renderizados)
│       ├── casos-de-uso.puml / .png
│       ├── diagrama-de-classes.puml / .png
│       └── arquitetura.puml / .png
├── backend/                    # Aplicação Spring Boot
│   ├── pom.xml
│   ├── .env.example
│   └── src/main/java/br/pucminas/diaw/matriculas/
│       ├── model/              # Entidades MongoDB e enums
│       ├── repository/         # Spring Data MongoDB
│       ├── service/            # Regras de negócio
│       ├── controller/         # Endpoints REST
│       ├── dto/                # Objetos de requisição/resposta
│       ├── security/           # Spring Security + BCrypt
│       └── exception/          # Tratamento de erros
└── frontend/                   # Aplicação React + Vite
    ├── package.json
    ├── vite.config.js
    ├── .env.example
    └── src/
        ├── pages/              # Login e dashboards por perfil
        ├── components/         # Layout
        ├── context/            # Contexto de autenticação
        ├── services/           # Cliente HTTP da API
        └── styles/             # CSS global
```

---

## 🧪 Testes

Testes unitários das regras de matrícula (limites de obrigatórias/optativas e disciplina lotada):

```bash
cd backend
mvn test
```

---

## 🔗 Documentações Utilizadas

- [Documentação do Spring Boot](https://docs.spring.io/spring-boot/index.html)
- [Spring Data MongoDB](https://docs.spring.io/spring-data/mongodb/reference/)
- [MongoDB Atlas](https://www.mongodb.com/docs/atlas/)
- [React](https://react.dev/)
- [Vite](https://vite.dev/)

---

## 👥 Autores

| Nome | GitHub |
|------|--------|
| Vinícius Ramos Sales | [@ViniRSales](https://github.com/ViniRSales) |

---

## 📄 Licença

Projeto acadêmico distribuído sob a **Licença MIT**.
