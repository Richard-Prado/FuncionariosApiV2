# 🏢 Funcionários API - V2

![Java](https://img.shields.io/badge/Java-25%2B-blue?logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0-green?logo=springboot)
![SQLite](https://img.shields.io/badge/SQLite-3.x-blue?logo=sqlite)
![Gradle](https://img.shields.io/badge/Gradle-7.x-green?logo=gradle)
![License](https://img.shields.io/badge/License-MIT-yellow)

API RESTful para gerenciamento de funcionários desenvolvida com **Spring Boot 4** e **SQLite**. O projeto implementa boas práticas de desenvolvimento como validação de dados, arquitetura em camadas, DTOs e documentação interativa via Swagger.

---

## 📋 Índice

- [Tecnologias](#-tecnologias-utilizadas)
- [Endpoints](#-endpoints-da-api)
- [Schemas](#-schemas-de-dto)
- [Boas Práticas](#-boas-práticas-implementadas)
- [Como Executar](#-como-rodar-a-api)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Contribuição](#-contribuição)
- [Licença](#-licença)

---

## 🛠 Tecnologias Utilizadas

| Tecnologia | Descrição |
|------------|-----------|
| **Java 17+** | Linguagem principal de desenvolvimento |
| **Spring Boot 4** | Framework para criação de aplicações stand-alone e produtivas |
| **Spring Data JPA** | Facilita a implementação de repositórios baseados em JPA |
| **SQLite** | Banco de dados relacional leve, ideal para desenvolvimento e testes |
| **Lombok** | Reduz código boilerplate (Getters, Setters, Builders) |
| **OpenAPI 3 / Springdoc** | Geração automática de documentação interativa (Swagger UI) |
| **Jakarta Validation** | Validação de dados com anotações como `@NotBlank`, `@Positive` e `@Email` |

---

## 📌 Endpoints da API

| Método | Endpoint | Descrição | Status HTTP |
|--------|----------|-----------|-------------|
| `GET` | `/funcionarios` | Lista todos os funcionários | 200 OK |
| `GET` | `/funcionarios/{id}` | Busca funcionário por ID | 200 OK / 404 Not Found |
| `POST` | `/funcionarios/criar` | Registra um novo funcionário | 201 Created / 400 Bad Request |
| `PUT` | `/funcionarios/{id}` | Atualiza dados de um funcionário | 200 OK / 404 Not Found |
| `DELETE` | `/funcionarios/{id}` | Remove um funcionário do sistema | 204 No Content / 404 Not Found |

---

## 📐 Schemas de DTO

### FuncionarioRequest / Response

```json
{
  "nome": "string",
  "cargo": "string",
  "salario": 0.0,
  "email": "string"
}
```

---

## 📋 Validações dos Campos

| Campo | Validação | Mensagem de erro | Exemplo válido |
|-------|-----------|------------------|----------------|
| `nome` | `@NotBlank` | Nome não pode estar vazio | "João Silva" |
| `cargo` | `@NotBlank` | Cargo não pode estar vazio | "Desenvolvedor" |
| `salario` | `@Positive` | Salário deve ser positivo | 3500.00 |
| `email` | `@Email` | E-mail deve ser válido | "joao@empresa.com" |

> 💡 **Dica**: Todos os campos são obrigatórios e passam por validação antes de serem processados pela API.

---

## 🔑 Boas práticas implementadas

| Prática | Descrição | Benefício |
|---------|-----------|-----------|
| **Arquitetura DTO** | Separação clara entre camada de persistência (Entity) e representação (DTO) | Segurança e flexibilidade na exposição dos dados |
| **Validação de Bean** | Integridade dos dados garantida no recebimento da requisição | Redução de erros e consistência dos dados |
| **Padrão Builder** | Construção de objetos imutáveis e legíveis com Lombok | Código mais limpo e menos propenso a erros |
| **Status HTTP Semânticos** | Uso correto de 201 (Created), 204 (No Content) e 404 (Not Found) | APIs mais intuitivas e RESTful |
| **Tratamento de Exceções** | Global exception handler para respostas padronizadas | Respostas de erro consistentes e informativas |
| **Documentação Automática** | Swagger UI para testes e referência da API | Facilita integração e testes manuais |

---

## ⚡ Como rodar a API (Gradle Kotlin DSL)

### 📦 Pré-requisitos

- ☕ **Java 17** ou superior  
- 🧰 **Gradle Wrapper** (recomendado)  
- 🐙 **Git**

### 🚀 Passos para execução

#### 1. Clone o repositório
```bash
git clone https://github.com/Richard-Prado/FuncionariosApiV2.git
cd FuncionariosApiV2
```

#### 2. Execute a aplicação com Gradle Wrapper
```bash
# Linux/macOS
./gradlew bootRun

# Windows (PowerShell)
.gradlew.bat bootRun
```

Se preferir gerar o jar:
```bash
./gradlew clean build
java -jar build/libs/*-SNAPSHOT.jar
```

#### 3. Acesse a documentação interativa
- Swagger UI: http://localhost:8080/swagger-ui.html  
- OpenAPI JSON: http://localhost:8080/v3/api-docs

#### 4. Teste a API
- A API estará disponível em http://localhost:8080

---

## 📁 Estrutura do Projeto

```
FuncionariosApiV2/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle/
├── gradlew
├── gradlew.bat
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/funcionarios/
│   │   │       ├── controllers/
│   │   │       ├── dtos/
│   │   │       │   ├── responses
│   │   │       │   └── requests
│   │   │       ├── models/
│   │   │       ├── repository/
│   │   │       └── config/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── build/
└── README.md
```

---

## 🤝 Contribuição

Contribuições são bem-vindas!  

1. Faça um fork do projeto  
2. Crie uma branch para sua feature (`git checkout -b feature/nova-feature`)  
3. Commit suas mudanças (`git commit -m 'Adiciona nova feature'`)  
4. Push para a branch (`git push origin feature/nova-feature`)  
5. Abra um Pull Request  

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

---

Desenvolvido com ❤️ usando Spring Boot e Java
