# English Path API

API REST para aprender inglês do básico ao avançado: trilha de fases, correção de respostas, revisão de erros, XP e ranking.

## Funcionalidades

- 18 fases e 360 perguntas em três níveis; cada tentativa sorteia 10 das 20 da fase
- Múltipla escolha, figuras, montar a frase, escrever o que ouviu e falar
- Revisão das perguntas erradas
- Sequência de dias, meta diária e ranking semanal e geral
- Login por e-mail com código de uso único, sem senha
- Painel do administrador para criar, editar e excluir perguntas

## Tecnologias

Java 21, Spring Boot 3.5, Spring Data JPA, Flyway, PostgreSQL (H2 no perfil `local`) e Swagger (springdoc).

## Como rodar

Com JDK 21 e Maven 3.9+:

```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

- API: http://localhost:8080
- **Swagger:** http://localhost:8080/swagger-ui.html
- O código de acesso aparece no terminal.

Com Docker (banco, API e front em http://localhost:3000):

```bash
docker compose up --build
docker compose logs app   # código de acesso
```

No Swagger, peça o código em `/api/auth/code`, envie-o a `/api/auth/verify` (com um apelido no primeiro acesso) e cole o token em **Authorize**.

## Testes

```bash
cd backend && mvn test
```

O GitHub Actions (`.github/workflows/tests.yml`) roda os testes a cada envio.

## Publicar de graça

Serviços usados: **Render** (aplicação), **Neon** (PostgreSQL) e **Brevo** (e-mail). Confira os limites de cada um antes, porque podem mudar.

1. **GitHub:** crie um repositório e envie o conteúdo desta pasta, incluindo `.github`. Espere o fluxo `tests` ficar verde na aba *Actions*.
2. **Neon:** crie um projeto e anote host, banco, usuário e senha.
3. **Brevo:** crie a conta, verifique o e-mail remetente e gere uma chave de API.
4. **Render:** em *New > Blueprint*, escolha o repositório (o `render.yaml` já está pronto) e preencha:

| Variável | Valor |
|---|---|
| `DB_URL` | `jdbc:postgresql://HOST/BANCO?sslmode=require` |
| `DB_USER` / `DB_PASSWORD` | os do Neon |
| `BREVO_API_KEY` | a chave da Brevo |
| `MAIL_FROM` | o remetente verificado |
| `ADMIN_EMAIL` | o seu e-mail, para ver o painel |

5. Abra o endereço `https://...onrender.com`. No celular, use "Adicionar à tela inicial" para instalar.

Limitações do plano gratuito:

- A aplicação dorme depois de 15 minutos sem acesso, e o primeiro acesso seguinte demora.
- A Brevo envia até 300 e-mails por dia. Sem domínio próprio, o código pode cair no spam.
- O limite de pedidos de código vale para uma instância só.

## Configuração

| Variável | Padrão |
|---|---|
| `DB_URL`, `DB_USER`, `DB_PASSWORD` | PostgreSQL local, `english` |
| `APP_MAIL_MODE` | `brevo`; use `log` em desenvolvimento |
| `BREVO_API_KEY`, `MAIL_FROM` | obrigatórias no modo `brevo` |
| `ADMIN_EMAIL` | vazio (sem administrador) |
| `PORT` | `8080` |

## API

| Método | Caminho | Auth | Descrição |
|---|---|---|---|
| POST | `/api/auth/code` | não | Envia o código por e-mail |
| POST | `/api/auth/verify` | não | Devolve o token |
| POST | `/api/auth/logout` | sim | Invalida o token |
| GET / DELETE | `/api/players/me` | sim | Perfil e exclusão da conta |
| GET | `/api/phases` | sim | Trilha com o progresso |
| POST | `/api/phases/{id}/lessons` | sim | Inicia uma fase |
| POST | `/api/reviews` | sim | Inicia a revisão de erros |
| POST | `/api/lessons/{id}/answers` | sim | Responde a pergunta atual |
| GET | `/api/ranking?period=week` | não | Ranking semanal ou geral |
| GET | `/api/admin/phases/{id}/questions` | admin | Lista perguntas |
| POST / PUT / DELETE | `/api/admin/questions` | admin | Gerencia perguntas |

## Regras

- Terminar uma fase libera a próxima, com qualquer nota. As estrelas começam em 7 acertos.
- Acerto vale 10, 20 ou 30 XP conforme o nível; repetir só soma o que melhorar a marca. Na revisão, vale 5 XP.
- A meta diária é de 50 XP; o dia segue o fuso de São Paulo.
- No exercício de ouvir, um erro de digitação em palavra longa é aceito com aviso; contrações (`I'm`, `don't`) valem como a forma por extenso.
- O código expira em 5 minutos e aceita 5 tentativas.

## Banco de dados

O Flyway aplica as migrações em `backend/src/main/resources/db/migration`. A `V3` troca o login de telefone para e-mail e **apaga as contas antigas**.

As perguntas iniciais saem de `tools/content.py` e `content_extra.py`. Depois que uma migração foi aplicada, não a altere: crie uma nova ou use o painel. No painel, informe também a tradução das palavras novas, para elas aparecerem ao toque.

## Frontend de teste

Há um front em React em [`frontend/`](frontend/README.md) para testar a API. As imagens são demonstrativas, com dados simulados.

| Login | Tema claro | Tema escuro | Falar | Perfil |
|---|---|---|---|---|
| <img src="docs/images/login.png" width="160" alt="Login"> | <img src="docs/images/path.png" width="160" alt="Trilha no tema claro"> | <img src="docs/images/path-dark.png" width="160" alt="Trilha no tema escuro"> | <img src="docs/images/lesson.png" width="160" alt="Exercício de fala"> | <img src="docs/images/profile.png" width="160" alt="Perfil"> |
