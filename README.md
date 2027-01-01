
# 🎓 English Path

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21" />
  <img src="https://img.shields.io/badge/Spring%20Boot-3.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/React-SPA-61DAFB?style=for-the-badge&logo=react&logoColor=black" alt="React" />
  <img src="https://img.shields.io/badge/PostgreSQL-Database-4169E1?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL" />
  <img src="https://img.shields.io/badge/Docker-Containerized-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker" />
  <img src="https://img.shields.io/badge/GitHub%20Actions-CI%2FCD-2088FF?style=for-the-badge&logo=githubactions&logoColor=white" alt="GitHub Actions" />
</p>

<p align="center">
  <strong>Uma plataforma interativa para aprendizado de inglês, do nível básico ao avançado.</strong>
</p>

<p align="center">
  Aprendizado gamificado • Revisão inteligente • Pronúncia • Listening • Ranking
</p>

---

## 📌 Sobre o Projeto

O **English Path** é uma plataforma Full Stack de aprendizado de inglês desenvolvida para proporcionar uma experiência de ensino interativa, progressiva e gamificada.

A aplicação organiza o aprendizado em trilhas de conhecimento, permitindo que os usuários avancem por diferentes níveis de dificuldade, pratiquem habilidades linguísticas e acompanhem sua evolução por meio de indicadores de desempenho.

O projeto foi desenvolvido com foco em demonstrar conhecimentos de arquitetura de software, desenvolvimento de APIs REST, persistência de dados, autenticação, integração entre frontend e backend, testes automatizados e implantação em nuvem.

> **Objetivo:** projeto desenvolvido para fins educacionais e de portfólio, demonstrando a construção de uma aplicação Full Stack com tecnologias utilizadas no mercado.

## 🚀 Aplicação e Recursos

| Recurso | Link |
| :--- | :--- |
| 🌐 Aplicação em produção | [Acessar aplicação](https://english-path-ddtx.onrender.com/) |
| 📘 Swagger UI | [Documentação da API](https://english-path-ddtx.onrender.com/swagger-ui.html) |
| 📄 Regras de Negócio | [Documento PDF](docs/regras-de-negocio-english-path.pdf) |
| 💻 Repositório | [GitHub](https://github.com/gilsonramos2026) |
| 🔗 Perfil Profissional | [LinkedIn](https://www.linkedin.com/in/gilsonramos2026) |

---


## ✨ Funcionalidades

### 📚 Aprendizado e gamificação

- **18 fases progressivas:** trilha de aprendizagem dividida em níveis Básico, Intermediário e Avançado.
- **360 questões:** banco de exercícios distribuídos entre as fases.
- **Sessões dinâmicas:** seleção de 10 questões por tentativa.
- **Progressão de níveis:** desbloqueio de novas fases conforme a conclusão das anteriores.
- **Sistema de estrelas:** avaliação de desempenho com base nos acertos.

### 🎧 Exercícios interativos

- Múltipla escolha.
- Associação de palavras e imagens.
- Construção e organização de frases.
- Compreensão auditiva (*Listening*).
- Reconhecimento de fala (*Speaking*).
- Tolerância inteligente a erros de digitação nas atividades de escuta.

### 🧠 Revisão inteligente

- Identificação de questões respondidas incorretamente.
- Sessões específicas para revisar dificuldades.
- Reforço do conteúdo por meio de exercícios direcionados.

### 🏆 Sistema de engajamento

- Pontuação por experiência (XP).
- Sequência diária de atividades (*Streak*).
- Meta diária de 50 XP.
- Ranking semanal e geral.
- Histórico de desempenho.
- Pontuação diferenciada por nível de dificuldade.

### 🔐 Autenticação e segurança

- Autenticação sem senha (*Passwordless*).
- Envio de código OTP de seis dígitos por e-mail.
- Validade de cinco minutos por código.
- Limite de cinco tentativas de validação.
- Token de sessão para autenticação das requisições.
- Controle de acesso ao painel administrativo.

### ⚙️ Painel administrativo

- Gerenciamento de questões.
- Criação, edição e exclusão de perguntas.
- Gerenciamento de traduções.
- Administração do conteúdo de aprendizagem.

---

## 🏗️ Arquitetura e Tecnologias

### Backend

| Tecnologia | Finalidade |
|---|---|
| ![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white) | Linguagem principal |
| ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-6DB33F?logo=springboot&logoColor=white) | Desenvolvimento da API REST |
| ![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-6DB33F?logo=spring&logoColor=white) | Persistência e ORM |
| ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white) | Banco de dados de produção |
| ![H2](https://img.shields.io/badge/H2-Database-blue) | Banco de dados para ambiente local |
| ![Flyway](https://img.shields.io/badge/Flyway-Migrations-CC0200?logo=flyway&logoColor=white) | Versionamento do banco |
| ![Swagger](https://img.shields.io/badge/OpenAPI-Swagger-85EA2D?logo=swagger&logoColor=black) | Documentação da API |
| ![JUnit](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white) | Testes automatizados |
| ![MockMvc](https://img.shields.io/badge/Spring-MockMvc-6DB33F?logo=spring&logoColor=white) | Testes de integração HTTP |

### Frontend

| Tecnologia | Finalidade |
|---|---|
| ![React](https://img.shields.io/badge/React-SPA-61DAFB?logo=react&logoColor=black) | Interface de usuário |
| ![JavaScript](https://img.shields.io/badge/JavaScript-ES6%2B-F7DF1E?logo=javascript&logoColor=black) | Interatividade |
| ![Web Speech API](https://img.shields.io/badge/Web%20Speech-API-blue) | Recursos de áudio e reconhecimento de voz |
| ![PWA](https://img.shields.io/badge/PWA-Support-5A0FC8?logo=pwa&logoColor=white) | Instalação em dispositivos compatíveis |

### Infraestrutura e DevOps

| Tecnologia | Finalidade |
|---|---|
| ![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white) | Containerização |
| ![Render](https://img.shields.io/badge/Render-Cloud-46E3B7?logo=render&logoColor=black) | Hospedagem da aplicação |
| ![Neon](https://img.shields.io/badge/Neon-PostgreSQL-00E699?logo=neon&logoColor=black) | PostgreSQL serverless |
| ![GitHub Actions](https://img.shields.io/badge/GitHub%20Actions-CI%2FCD-2088FF?logo=githubactions&logoColor=white) | Automação de testes |
| ![Google Apps Script](https://img.shields.io/badge/Google%20Apps%20Script-4285F4?logo=google&logoColor=white) | Integração para envio de e-mails |

---

## 🧩 Regras de Negócio

### Progressão

- A plataforma possui 18 fases.
- Cada sessão de aprendizagem apresenta 10 questões.
- A conclusão de uma fase desbloqueia a seguinte, independentemente da pontuação.
- O sistema concede estrelas a partir de sete respostas corretas.

### Sistema de XP

| Dificuldade | XP por acerto |
|---|---:|
| Básico | 10 XP |
| Intermediário | 20 XP |
| Avançado | 30 XP |
| Revisão | 5 XP |

**Regras adicionais:**

- Ao repetir uma fase, o jogador recebe somente a diferença positiva em relação ao seu recorde anterior.
- A meta diária é de 50 XP.
- O sistema considera o fuso horário de São Paulo.
- O ranking disponibiliza períodos semanal e geral.

### Autenticação OTP

1. O usuário informa seu endereço de e-mail.
2. A aplicação solicita a geração de um código de acesso.
3. O código de seis dígitos é enviado por e-mail.
4. O usuário informa o código recebido.
5. O backend valida o código e suas condições de utilização.
6. Após a validação, é emitido um token de sessão.

---

## 🔌 Principais Endpoints da API

| Método | Endpoint | Acesso | Descrição |
|---|---|---|---|
| `POST` | `/api/auth/code` | Público | Solicita código OTP |
| `POST` | `/api/auth/verify` | Público | Valida OTP e autentica |
| `POST` | `/api/auth/logout` | Autenticado | Encerra sessão |
| `GET` | `/api/players/me` | Autenticado | Consulta perfil e progresso |
| `DELETE` | `/api/players/me` | Autenticado | Exclui conta |
| `GET` | `/api/phases` | Autenticado | Consulta fases e progresso |
| `POST` | `/api/phases/{id}/lessons` | Autenticado | Inicia uma lição |
| `POST` | `/api/reviews` | Autenticado | Inicia revisão |
| `POST` | `/api/lessons/{id}/answers` | Autenticado | Envia resposta |
| `GET` | `/api/ranking?period=week` | Público | Consulta ranking |
| `GET` | `/api/admin/phases/{id}/questions` | Admin | Lista questões da fase |
| `POST` | `/api/admin/questions` | Admin | Cadastra questão |
| `PUT` | `/api/admin/questions` | Admin | Atualiza questão |
| `DELETE` | `/api/admin/questions` | Admin | Remove questão |

> A autenticação e as permissões são verificadas no backend, não apenas na interface.

---

## 🗄️ Banco de Dados e Migrações

O projeto utiliza PostgreSQL no ambiente de produção e H2 no perfil local.

O gerenciamento da estrutura do banco de dados é realizado pelo Flyway.

**Localização das migrações:**

```text
backend/
└── src/
    └── main/
        └── resources/
            └── db/
                └── migration/
                    ├── V1__initial_schema.sql
                    └── ...
```

**Boas práticas adotadas:**

- Controle de versão do schema.
- Migrações incrementais.
- Separação entre ambiente local e produção.
- Preservação das migrações já aplicadas.
- Novas alterações estruturais devem ser adicionadas por novos scripts.

---

## ⚙️ Como Executar Localmente

### Pré-requisitos

Antes de iniciar, tenha instalado:

- JDK 21.
- Maven 3.9 ou superior.
- Node.js e npm compatíveis com o frontend.
- Docker e Docker Compose (opcional, para execução containerizada).
- Git.

### 1. Clonar o repositório

```bash
git clone INSERIR_URL_REPOSITORIO
cd english-path
```

### 2. Executar o backend

Acesse a pasta do backend:

```bash
cd backend
```

Execute a aplicação com o perfil local:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

O perfil local utiliza H2 e registra os códigos de autenticação no console.

**Endereços:**

- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html

### 3. Executar com Docker Compose

Na raiz do projeto:

```bash
docker compose up --build
```

Para acompanhar os logs do backend:

```bash
docker compose logs -f app
```

Para encerrar os containers:

```bash
docker compose down
```

**Frontend:** http://localhost:3000

### 4. Executar os testes

Dentro da pasta `backend`:

```bash
mvn test
```

Os testes são executados também pelo pipeline de CI do GitHub Actions a cada `push`.

---

## 🔐 Variáveis de Ambiente

Configure as variáveis necessárias no ambiente de execução.

| Variável | Descrição |
|---|---|
| `DB_URL` | URL JDBC do PostgreSQL |
| `DB_USER` | Usuário do banco |
| `DB_PASSWORD` | Senha do banco |
| `APP_MAIL_MODE` | Modo de envio de e-mail |
| `GMAIL_WEBHOOK_URL` | Endpoint HTTPS do Google Apps Script |
| `ADMIN_EMAIL` | E-mail autorizado para administração |
| `PORT` | Porta HTTP da aplicação |

**Valores padrão informados para o ambiente local:**

```properties
DB_URL=jdbc:postgresql://localhost:5433/english
DB_USER=postgres
DB_PASSWORD=postgres
APP_MAIL_MODE=log
PORT=8080
```

> **Segurança:** não versionar senhas, tokens, credenciais ou URLs privadas de integração. Utilize variáveis de ambiente e mantenha arquivos `.env` fora do repositório.

---

## 🔄 Integração Contínua

O projeto utiliza GitHub Actions para automatizar a execução dos testes.

**Workflow:**

```text
.github/
└── workflows/
    └── tests.yml
```

A cada envio de alterações (`push`), o pipeline realiza a validação automatizada configurada para o backend.

---

## 📁 Estrutura do Projeto

```text
english-path/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   │       └── db/
│   │   │           └── migration/
│   │   └── test/
│   └── pom.xml
│
├── frontend/
│   └── ...
│
├── .github/
│   └── workflows/
│       └── tests.yml
│
├── docker-compose.yml
└── README.md
```

*Estrutura resumida para apresentar a organização principal do projeto.*

---

## 🛠️ Boas Práticas de Desenvolvimento

O projeto demonstra a aplicação de práticas importantes no desenvolvimento Full Stack:

- Separação de responsabilidades entre frontend e backend.
- API REST com endpoints organizados por domínio.
- Persistência relacional com Spring Data JPA.
- Migrações de banco controladas com Flyway.
- Autenticação e controle de acesso.
- Documentação de API com OpenAPI/Swagger.
- Testes automatizados com JUnit 5 e MockMvc.
- Configurações específicas por ambiente.
- Containerização com Docker.
- Integração contínua com GitHub Actions.
- Gerenciamento de configurações sensíveis por variáveis de ambiente.

---

## 🎯 Objetivos Técnicos do Projeto

O desenvolvimento do English Path permitiu trabalhar conceitos e tecnologias relevantes para aplicações profissionais:

- Desenvolvimento de aplicações Full Stack.
- Construção e consumo de APIs REST.
- Integração entre React e Spring Boot.
- Modelagem e persistência de dados relacionais.
- Autenticação baseada em OTP.
- Implementação de regras de negócio.
- Testes unitários e de integração.
- Documentação técnica.
- Deploy e infraestrutura em nuvem.
- Automação de processos de desenvolvimento.

---

## 📄 Licença e Direitos Autorais

© 2027 **Gilson Ramos** — Todos os direitos reservados.

Este projeto foi desenvolvido exclusivamente para fins educacionais, estudos e composição de portfólio profissional.

A reprodução, redistribuição, comercialização ou utilização não autorizada deste projeto não é permitida sem autorização expressa do autor.

---

<p align="center">
  Desenvolvido por <strong>Gilson Ramos</strong>
</p>

<p align="center">
  <a href="https://github.com/gilsonramos2026">GitHub</a>
</p>
<p align="center">
  <a href="https://www.linkedin.com/in/gilsonramos2026">Linkedin</a>
</p>
