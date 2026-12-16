# Encurtador de URL

API REST que encurta URLs longas e redireciona quem acessa o link curto para o endereço original.

## Tecnologias

- Java 21
- Spring Boot (Web MVC, Data JPA, Validation)
- PostgreSQL 16
- Docker Compose
- Maven
- JUnit 5 e AssertJ

## Como funciona

1. O cliente envia a URL original para `POST /url/shorten`.
2. A URL é salva no banco e o `id` gerado é convertido para **Base62**, formando o código curto (por exemplo, `1E`).
3. A API devolve o código e o link completo.
4. Ao acessar `GET /{shortCode}`, a API busca o código no banco e responde com um redirecionamento `302` para a URL original.

O banco guarda só o código curto. O domínio é montado na hora, a partir de uma configuração, então trocar de `localhost` para um domínio real não exige mudar o código nem os dados.

## Como rodar

### Pré-requisitos

- Java 21
- Docker e Docker Compose

### Passo a passo

1. Clone o repositório:

   ```bash
   git clone https://github.com/yLuan-f/Encurtador_url.git
   cd Encurtador_url
   ```

2. Crie o arquivo `.env` a partir do exemplo e preencha usuário e senha do banco:

   ```bash
   cp .env.example .env
   ```

   ```
   DB_USER=seu_usuario
   DB_PASSWORD=sua_senha
   ```

3. Suba o banco de dados (PostgreSQL na porta `9090`):

   ```bash
   docker compose up -d
   ```

4. Rode a aplicação:

   ```bash
   ./mvnw spring-boot:run
   ```

   No Windows (PowerShell): `.\mvnw.cmd spring-boot:run`

A API fica disponível em `http://localhost:8080`.

### Configuração do domínio

O endereço base dos links curtos fica no `application.properties`, **sem barra no final**:

```properties
api.domain=http://localhost:8080
```

## Endpoints

### Encurtar uma URL

`POST /url/shorten`

Requisição:

```json
{
  "originalUrl": "https://www.exemplo.com/uma/url/bem/longa?com=parametros"
}
```

Resposta `201 Created`:

```json
{
  "shortCode": "1E",
  "shortUrl": "http://localhost:8080/1E"
}
```

Somente URLs que começam com `http://` ou `https://` são aceitas.

### Acessar um link curto

`GET /{shortCode}`

Resposta `302 Found`, com o cabeçalho `Location` apontando para a URL original.

```bash
curl.exe -i http://localhost:8080/1E
```

## Respostas de erro

Os erros seguem sempre o mesmo formato:

```json
{
  "status": 404,
  "error": "URL não encontrada",
  "message": "URL não encontrada pelo código curto: ZZZZ",
  "timestamp": "2026-12-10T13:44:15.785273500Z"
}
```

| Situação | Status |
|---|---|
| Campo `originalUrl` vazio, ausente ou com formato inválido | `422 Unprocessable Entity` |
| Código curto que não existe | `404 Not Found` |

## Testes

```bash
./mvnw test
```

Os testes cobrem a geração do código curto, a busca pela URL original e o caso de código inexistente.

## Licença

Distribuído sob a licença MIT. Veja o arquivo [LICENSE](LICENSE).
