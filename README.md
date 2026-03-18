# 🏥 API de Agendamento de Consultas

API REST desenvolvida em Java com foco em boas práticas de arquitetura, segurança e regras de negócio para gerenciamento de consultas médicas.

---

## 🚀 Tecnologias Utilizadas

* Java
* Spring Boot
* Spring Security
* JPA / Hibernate
* Flyway (migrations de banco)
* JWT (JSON Web Token)
* SpringDoc (Swagger / OpenAPI)
* H2 Database (ambiente de testes)

---

## 🧠 Conceitos e Boas Práticas Aplicadas

* Princípios **SOLID**
* Padrão de projeto **Strategy**
* Arquitetura em camadas:

  * Controller
  * Service
  * Repository
* Tratamento global de exceções
* Validação de regras de negócio desacopladas
* Separação de responsabilidades

---

## 🔐 Segurança

* Autenticação com **Spring Security**
* Geração e validação de **JWT**
* Filtro de autenticação com `OncePerRequestFilter`
* Criptografia de senha com **BCrypt**
* Controle de acesso por perfil (ex: `ROLE_ADMIN`)

---

## 🧪 Testes

* Testes de integração
* Simulação de usuário autenticado
* Uso de banco em memória (H2)
* Validação de cenários de erro (ex: requisição inválida)

---

## 🗄️ Banco de Dados

* Versionamento com **Flyway**
* Scripts de migration controlados
* Controle de histórico com `flyway_schema_history`
* Integração com JPA/Hibernate

---

## 📄 Documentação da API

* Documentação automática com **SpringDoc (Swagger)**
* Endpoints disponíveis via interface web
* Suporte a autenticação JWT nos testes da API

---

## ⚙️ Funcionalidades

### 👨‍⚕️ Médicos

* Cadastro e gerenciamento
* Busca de médico disponível por data

### 🧑‍🤝‍🧑 Pacientes

* Cadastro e controle de dados

### 📅 Consultas

* Agendamento de consultas
* Cancelamento com motivo
* Regras de validação:

  * Horário válido
  * Médico ativo
  * Paciente ativo
  * Disponibilidade do médico

---

## ⭐ Diferenciais do Projeto

* Implementação de regras de negócio reais para agendamento médico
* Escolha automática de médico disponível
* Validações desacopladas usando Strategy Pattern
* Tratamento de exceções customizadas (ex: regras de negócio)
* Controle completo de autenticação e autorização com JWT
* Versionamento de banco profissional com Flyway

---

## 🔄 Fluxo de Autenticação

1. Usuário realiza login
2. API gera um token JWT
3. Cliente envia o token nas requisições
4. Filtro valida o token antes de acessar os endpoints protegidos

---

## ▶️ Como Executar o Projeto

```bash
# Clonar o repositório
git clone <url-do-repositorio>

# Entrar na pasta
cd nome-do-projeto

# Rodar a aplicação
./mvnw spring-boot:run
```

---

## 📌 Configurações

* Perfil `dev` e `prod` disponíveis
* Configuração de banco via `application.properties`
* Scripts de migration em:

```
src/main/resources/db/migration
```

---

## 📬 Exemplos de Requisições

### 🔐 Login

```json
POST /login

{
  "login": "usuario",
  "senha": "123456"
}
```

### 📅 Agendar Consulta

```json
POST /consultas

{
  "idPaciente": 1,
  "idMedico": 2,
  "data": "2026-03-20T10:00:00"
}
```

---

## 🧩 Melhorias Futuras

* Deploy em ambiente cloud
* Integração com frontend
* Logs estruturados
* Monitoramento

---

## 👨‍💻 Autor

Filipe Souza

---

## 📄 Licença

Este projeto é para fins de estudo e demonstração.
