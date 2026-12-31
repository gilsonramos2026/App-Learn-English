# English Path Web

Front em React 19 (JavaScript) e Vite 7 para testar a [API](../README.md).

## Telas

- Login por e-mail
- Trilha rolável, com meta do dia, sequência e revisão de erros
- Exercícios de escolha, figura, montar, ouvir e falar
- Ranking semanal e geral, perfil e painel do administrador
- Temas claro e escuro, com botão no topo
- Instalável no celular (PWA)

## Como rodar

Requisitos: Node 22+ e a API rodando em http://localhost:8080.

```bash
npm install
npm run dev
```

Abra http://localhost:5173.

### No celular

Com o celular na mesma rede Wi-Fi, use `npm run phone` e abra o endereço `https://` mostrado. O certificado é próprio, então o navegador pede confirmação. O microfone só funciona em página segura.

O reconhecimento de fala depende do navegador (use Chrome ou Safari) e, em alguns deles, o áudio é processado nos servidores do fabricante.

## Scripts

| Comando | O que faz |
|---|---|
| `npm run dev` | Servidor de desenvolvimento |
| `npm run phone` | Desenvolvimento com HTTPS, acessível pela rede |
| `npm test` | Testes |
| `npm run build` | Gera a versão de produção em `dist/` |

## Estrutura

```
src/screens/                telas
src/components/             peças reutilizáveis (estrelas, erro, áudio, frase, microfone)
src/components/exercises/   um componente por formato de exercício
src/components/lesson/      correção da resposta
src/components/admin/       lista e formulário de perguntas
src/components/layout/      barra superior e abas
src/hooks/                  sessão e dados do jogador
src/api.js                  chamadas à API
```
