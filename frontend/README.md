$repoUrl = (git remote get-url origin) -replace '\.git$', ''
$appUrl = "https://english-path-ddtx" + ".onrender.com"
$swaggerUrl = $appUrl + "/swagger-ui.html"

$readme = @"
# English Path

Plataforma completa e interativa para aprendizado de inglês do nível básico ao avançado, estruturada com trilha gamificada de fases, revisão inteligente de erros, exercícios de pronúncia e escuta, sistema de XP, sequência diária e painel administrativo.

> **Aviso:** Este projeto foi desenvolvido exclusivamente para **fins didáticos** e de portfólio, demonstrando a arquitetura completa de uma aplicação full stack em nuvem.

---

## 🌐 Acesse a Aplicação em Produção

### 👉 **[Acessar English Path Online ($appUrl)]($appUrl)**

| Recurso | Endereço Direto |
| :--- | :--- |
| **Aplicação Web (Produção)** | [$appUrl]($appUrl) |
| **Documentação Interativa da API (Swagger UI)** | [$swaggerUrl]($swaggerUrl) |
| **Repositório Oficial (GitHub)** | [$repoUrl]($repoUrl) |

---

## Principais Funcionalidades

* **Trilha Gamificada de Aprendizagem:** 18 fases progressivas com 360 questões divididas em três níveis (`Básico`, `Intermediário` e `Avançado`), sorteando 10 perguntas dinâmicas a cada tentativa.
* **Múltiplos Formatos de Exercícios:** Múltipla escolha, associação com imagens, montagem de frases, compreensão auditiva (*listening*) com tolerância inteligente a erros de digitação e reconhecimento de fala (*speaking*).
* **Revisão Inteligente de Erros:** Modo dedicado para praticar especificamente as questões erradas em lições anteriores.
* **Engajamento e Ranking:** Sistema de pontuação por XP (10, 20 ou 30 XP por acerto conforme a dificuldade), estrelas por desempenho, ofensiva de dias consecutivos (*streak*), meta diária de 50 XP (fuso horário de São Paulo) e ranking semanal e geral.
* **Autenticação Passwordless:** Login seguro via e-mail com código de uso único (OTP) de 6 dígitos (validade de 5 minutos e limite de 5 tentativas) e emissão de token de sessão.
* **Painel Administrativo:** Interface protegida para criação, edição e exclusão de perguntas e traduções interativas de vocabulário (incluindo cadastro de tradução por palavra ao toque).

---

## Arquitetura e Tecnologias

### Backend

| Tecnologia | Versão | Papel |
| :--- | :--- | :--- |
| **Java** | 21 | Linguagem de programação principal. |
| **Spring Boot** | 3.5 | Framework para desenvolvimento da API REST e segurança. |
| **Spring Data JPA** | 3.x | Camada de persistência e mapeamento objeto-relacional. |
| **PostgreSQL / H2** | 14+ | Banco de dados relacional em produção (Neon) e banco em arquivo (`./data`) no perfil local. |
| **Flyway** | — | Versionamento e migração automatizada do schema do banco de dados. |
| **Springdoc OpenAPI** | — | Documentação interativa da API REST via Swagger UI. |
| **JUnit 5 / MockMvc** | 5.x | Suíte de testes automatizados unitários e de integração HTTP. |

### Frontend & Infraestrutura

* **Frontend:** React (`frontend/`) com suporte a temas claro e escuro, Web Speech API para síntese de voz e reconhecimento de pronúncia, e instalação como aplicativo (PWA) em dispositivos móveis.
* **Hospedagem e Banco:** Docker, Render (aplicação), Neon (PostgreSQL serverless) e Google Apps Script Webhook (disparo transacional via HTTPS).
* **CI/CD:** GitHub Actions (`.github/workflows/tests.yml`) executando a validação automatizada dos testes a cada envio.

---

## Como Executar Localmente

### 1. Executando com JDK 21 e Maven 3.9+

No perfil `local`, a aplicação utiliza banco H2 embarcado e imprime os códigos de verificação diretamente no terminal:

```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

* **API:** `http://localhost:8080`
* **Swagger UI:** `http://localhost:8080/swagger-ui.html`

### 2. Executando com Docker Compose

Sobe o banco PostgreSQL, o backend e o frontend simultaneamente:

```bash
docker compose up --build
docker compose logs app   # Exibe os códigos de acesso gerados no terminal
```

* **Frontend:** `http://localhost:3000`
* **Fluxo rápido no Swagger:** peça o código em `POST /api/auth/code`, valide em `POST /api/auth/verify` (informando um apelido no primeiro acesso) e cole o token em **Authorize**.

### 3. Executando os Testes Automatizados

```bash
cd backend
mvn test
```

---

## Variáveis de Ambiente (Produção)

| Variável | Descrição | Padrão |
| :--- | :--- | :--- |
| `DB_URL` | String JDBC de conexão com o PostgreSQL | `jdbc:postgresql://localhost:5433/english` |
| `DB_USER` | Usuário do banco de dados | `postgres` |
| `DB_PASSWORD` | Senha do banco de dados | `postgres` |
| `APP_MAIL_MODE` | Modo de envio de e-mail (`webhook` em produção ou `log` em dev) | `webhook` |
| `GMAIL_WEBHOOK_URL` | Endpoint HTTPS do Google Apps Script para disparo de códigos | — |
| `ADMIN_EMAIL` | E-mail com permissão de acesso ao painel administrativo | — |
| `APP_RATE_LIMIT_PER_IP` | Limite de pedidos de código por IP | `10` |
| `APP_RATE_LIMIT_TOTAL` | Limite global de pedidos de código | `100` |
| `PORT` | Porta HTTP exposta pelo servidor | `8080` |

---

## Endpoints Principais da API

| Método | Endpoint | Autenticação | Descrição |
| :--- | :--- | :---: | :--- |
| `POST` | `/api/auth/code` | Pública | Envia o código OTP de 6 dígitos para o e-mail informado. |
| `POST` | `/api/auth/verify` | Pública | Valida o código OTP (com apelido no primeiro acesso) e retorna o token. |
| `POST` | `/api/auth/logout` | Bearer | Invalida a sessão atual do usuário. |
| `GET / DELETE` | `/api/players/me` | Bearer | Consulta dados do perfil/progresso ou exclui a conta. |
| `GET` | `/api/phases` | Bearer | Retorna a trilha de fases e o progresso do jogador. |
| `POST` | `/api/phases/{id}/lessons` | Bearer | Inicia uma nova sessão de lição na fase escolhida. |
| `POST` | `/api/reviews` | Bearer | Inicia uma sessão de revisão com base nas perguntas erradas. |
| `POST` | `/api/lessons/{id}/answers` | Bearer | Submete a resposta da pergunta atual e retorna a correção. |
| `GET` | `/api/ranking?period=week` | Pública | Retorna o ranking semanal (`week`) ou geral (`all`). |
| `GET` | `/api/admin/phases/{id}/questions` | Admin | Lista todas as questões cadastradas em uma fase. |
| `POST / PUT / DELETE` | `/api/admin/questions` | Admin | Cria, atualiza ou remove perguntas e traduções no banco. |

---

## Regras de Negócio e Banco de Dados

* **Progressão:** Concluir uma fase desbloqueia a seguinte com qualquer nota; as estrelas são concedidas a partir de **7 acertos** em 10 questões.
* **Pontuação:** Cada acerto concede **10 XP** (Básico), **20 XP** (Intermediário) ou **30 XP** (Avançado). Repetir fases soma apenas a diferença caso o jogador supere seu recorde anterior; sessões de revisão concedem **5 XP** por acerto.
* **Meta Diária e Segurança:** Meta diária de **50 XP** seguindo o fuso de São Paulo (`America/Sao_Paulo`). O código de acesso expira em **5 minutos** e aceita até **5 tentativas**.
* **Exercício de Escuta (*Listening*):** Um erro de digitação em palavra longa é aceito com aviso, e contrações (`I'm`, `don't`) são reconhecidas como equivalentes à forma por extenso.
* **Migrações:** Gerenciadas pelo Flyway em `backend/src/main/resources/db/migration` (com carga inicial originada de `tools/content.py` e `content_extra.py`). Nunca altere migrações já aplicadas: crie uma nova migração incremental ou utilize o painel administrativo.

---

## Licença e Direitos Autorais

© 2027 **Gilson Ramos** — Todos os direitos reservados.  
Projeto desenvolvido exclusivamente para **fins didáticos** e de estudo. É proibida a reprodução comercial, redistribuição ou uso não autorizado sem a permissão expressa do autor.
"@

$utf8NoBom = New-Object System.Text.UTF8Encoding($false)
[System.IO.File]::WriteAllText((Join-Path (Get-Location) "README.md"), $readme, $utf8NoBom)

git add README.md
git commit -m "docs: create complete unified README with featured live link and copyright"
git push
