[README (1).md](https://github.com/user-attachments/files/29910881/README.1.md)
# User Register API

API REST para cadastro e gerenciamento de usuários, desenvolvida em Java com Spring Boot como projeto de estudo. Foco em boas práticas de segurança (senha criptografada) e organização em camadas.

## Tecnologias

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security (usado para criptografia de senha com BCrypt)
- H2 Database (banco em memória)
- Lombok
- Maven

## Como rodar o projeto

1. Clone o repositório:
```bash
git clone https://github.com/Ph1Tec/user-register-api.git
cd user-register-api
```

2. Rode a aplicação:
```bash
./mvnw spring-boot:run
```

3. A aplicação sobe em `http://localhost:8080`

4. Console do banco H2 disponível em `http://localhost:8080/h2-console`

## Endpoints

Base URL: `http://localhost:8080/users`

| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/users` | Cadastra um novo usuário |
| GET | `/users` | Lista todos os usuários (sem senha) |
| GET | `/users/{id}` | Busca um usuário pelo id (sem senha) |
| PUT | `/users/{id}` | Atualiza o username de um usuário |
| DELETE | `/users/{id}` | Remove um usuário |

### Exemplo de criação (POST)

**Request:**
```json
{
    "username": "joaosilva",
    "email": "joao@email.com",
    "password": "senha123"
}
```

**Response:**
```json
{
    "id": 1,
    "username": "joaosilva",
    "email": "joao@email.com",
    "createdAt": "2026-07-10T14:30:00"
}
```

A senha nunca é retornada nas respostas da API, e é armazenada no banco como hash (BCrypt), nunca em texto puro.

## Tratamento de erros

| Situação | Status HTTP |
|----------|-------------|
| Usuário não encontrado | 404 Not Found |
| Email já cadastrado | 409 Conflict |

## Estrutura do projeto

```
src/main/java/com/exemplo/userservice/
 ├── model/         # Entidades JPA
 ├── dto/           # Objetos de entrada (create, update) e saída (response)
 ├── repository/    # Interfaces de acesso ao banco
 ├── service/       # Regras de negócio e criptografia de senha
 ├── controller/    # Endpoints REST
 ├── exception/     # Exceções customizadas e tratamento global de erros
 └── config/        # Configuração do Spring Security / PasswordEncoder
```

## Próximos passos

- [ ] Endpoint de login (autenticação por email + senha)
- [ ] Endpoint dedicado para troca de senha
- [ ] Validação de campos (email válido, tamanho mínimo de senha)
- [ ] Migração para banco de dados persistente (PostgreSQL)
