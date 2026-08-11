# API de Gerenciamento de Clientes

API REST completa para gerenciamento de clientes, desenvolvida com Java Spring Boot e PostgreSQL, com deploy em AWS EC2.

🔗 **[Testar o Frontend Online](https://henriquesebben.github.io/api-gerenciamento-clientes/)**

---

## Sobre o Projeto

Sistema CRUD completo que permite cadastrar, consultar, editar e excluir clientes através de uma API REST. O projeto inclui um frontend web para interação com todos os endpoints da API.

**Funcionalidades:**
- Cadastro de clientes com validação de dados
- Consulta por ID, CPF, nome e sexo
- Listagem de todos os clientes
- Edição e exclusão de registros
- Documentação interativa com Swagger UI

---

## Tecnologias Utilizadas

| Camada | Tecnologia |
|--------|-----------|
| Linguagem | Java 17 |
| Framework | Spring Boot |
| API REST | Spring Web |
| Persistência | Spring Data JPA / Hibernate |
| Banco de Dados | PostgreSQL |
| Documentação | Swagger / OpenAPI (springdoc) |
| Redução de Boilerplate | Lombok |
| Build | Maven |
| Deploy | AWS EC2 (Ubuntu) |
| Frontend | HTML, CSS, JavaScript |

---

## Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/clientes` | Cadastrar novo cliente |
| GET | `/clientes` | Listar todos os clientes |
| GET | `/clientes/{id}` | Buscar cliente por ID |
| GET | `/clientes/cpf/{cpf}` | Buscar cliente por CPF |
| GET | `/clientes/nome/{nome}` | Buscar clientes por nome |
| GET | `/clientes/sexo/{sexo}` | Buscar clientes por sexo |
| PUT | `/clientes/{id}` | Atualizar cliente |
| DELETE | `/clientes/{id}` | Excluir cliente |

---

## Entidade Cliente

```json
{
  "id": 1,
  "nome": "João Silva",
  "cpf": "123.456.789-00",
  "email": "joao@email.com",
  "telefone": "(51) 99999-9999",
  "sexo": "Masculino",
  "dataNascimento": "1990-05-15"
}
```

---

## Como Executar Localmente

**Pré-requisitos:** Java 17, Maven e PostgreSQL instalados.

**1. Clone o repositório:**
```bash
git clone https://github.com/henriquesebben/api-gerenciamento-clientes.git
cd api-gerenciamento-clientes
```

**2. Crie o banco de dados no PostgreSQL:**
```sql
CREATE DATABASE api_clientes;
```

**3. Configure o `application.properties`:**

Ajuste as credenciais do banco em `src/main/resources/application.properties` conforme seu ambiente local.

**4. Execute a aplicação:**
```bash
./mvnw spring-boot:run
```

**5. Acesse:**
- API: `http://localhost:8182`
- Swagger UI: `http://localhost:8182/swagger-ui.html`
- Frontend: abra o arquivo `docs/index.html` no navegador e conecte em `http://localhost:8182`

---

## Deploy

A aplicação está hospedada em uma instância AWS EC2 (Ubuntu, t3.micro) com PostgreSQL rodando na porta 8182.

---

## Frontend

O frontend está hospedado via GitHub Pages e permite testar todos os endpoints da API diretamente pelo navegador.

🔗 **[Acessar Frontend](https://henriquesebben.github.io/api-gerenciamento-clientes/)**

Para usar: abra o link, vá em **"Conexão com Backend"**, insira a URL do backend e clique em **"Conectar"**.

---

## Autor

**Henrique Sebben**

[![GitHub](https://img.shields.io/badge/GitHub-henriquesebben-181717?style=flat&logo=github)](https://github.com/henriquesebben)
