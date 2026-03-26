# 🌦️ Weather MCP Architecture Example

Este repositório demonstra uma implementação prática de uma arquitetura baseada em **MCP (Model Context Protocol)** para integração segura entre **LLMs** e sistemas externos.

O objetivo é mostrar como expor funcionalidades através de **tools controladas**, evitando acesso direto a dados e mitigando riscos como **prompt injection**.

---

## 🧠 Arquitetura

A solução segue o fluxo:
```
LLM (Cursor / Claude AI / Client)
↓
MCP Client
↓
MCP Server (Node.js)
↓
Spring Boot API
↓
External API (Open-Meteo)
```


### 🔑 Conceitos principais

- **MCP Server**: expõe tools com contratos bem definidos
- **MCP Client**: permite interação via linguagem natural
- **Backend API**: encapsula a lógica de negócio e integrações externas
- **Tools**: interface controlada entre LLM e sistema

---

## 🚀 O que foi implementado

### ✅ API (Spring Boot)

- Java 21 + Spring Boot
- Endpoint REST para consulta de clima
- Integração com API externa (Open-Meteo)
- Estrutura preparada para resiliência e evolução

---

### ✅ MCP Server (Node.js)

- Implementação usando `@modelcontextprotocol/sdk`
- Exposição da tool `getCurrentWeather`
- Validação e controle de inputs
- Comunicação com API backend

---

### ✅ MCP Client

- Utilização via Cursor
- Execução de chamadas via linguagem natural
- Integração com múltiplos MCP Servers (ex: GitHub)

---

## 🔧 Como rodar o projeto

### 1. Subir a API (Spring Boot)

```bash
cd weather-mcp-api
./mvnw spring-boot:run
```


A API estará disponível em: http://localhost:8080


### 2. Subir o MCP Server
```
cd weather-mcp-server
node index.js
```

### 3. Configurar no Cursor

Adicionar no config:

```
{
  "mcpServers": {
    "github": {
      "command": "npx",
      "args": [
        "-y",
        "@modelcontextprotocol/server-github"
      ],
      "env": {
        "GITHUB_PERSONAL_ACCESS_TOKEN": "${env:GITHUB_TOKEN}"
      }
    },
    "weather": {
      "command": "node",
      "args": ["/Users/seu-usuario/Work/estudos/weather-mcp-server/index.js"]
    }
  }
}

```

Exporte o seu PAT do github para conseguir interagir com os repositórios:
`export GITHUB_TOKEN="seu-token-pessoal-aqui"`

### 4. Testar

Exemplo de prompt:

```
Qual a temperatura atual em São Paulo?
```