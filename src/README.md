# API de Atendimento - Rafaella Brunorio

Este projeto é uma API REST desenvolvida em **Java** utilizando **Spring Boot**, com o objetivo de gerenciar **pacientes**, **condições de saúde (CID-10)** e **atendimentos**.  
O projeto faz parte de uma atividade prática, demonstrando a criação de endpoints, integração entre entidades e persistência de dados utilizando o banco em memória **H2**.

---

## Tecnologias Utilizadas

- Java 17  
- Spring Boot 3  
- Maven  
- H2 Database  
- Swagger (OpenAPI 3)  
- Postman (para testes dos endpoints)

---

## Endpoints Principais

### Pacientes
- `GET /pacientes` – Lista todos os pacientes  
- `GET /pacientes/{id}` – Busca um paciente específico  
- `POST /pacientes` – Cria um novo paciente  
- `PUT /pacientes/{id}` – Atualiza um paciente existente  
- `DELETE /pacientes/{id}` – Exclui um paciente

### Condições
- `GET /condicoes` – Lista todas as condições cadastradas  

### Atendimentos
- `GET /atendimentos` – Lista todos os atendimentos  
- `GET /atendimentos/{id}` – Detalha um atendimento específico  
- `POST /atendimentos` – Cadastra um novo atendimento

---

## Banco de Dados (H2)

O projeto utiliza o **H2 Database** em arquivo.

- Console H2 disponível em:  
  `http://localhost:8080/h2-console`  
- JDBC URL padrão: `jdbc:h2:file:./atendimento_db`  
- Usuário: `sa`  
- Senha: *(em branco)*

---

## Como Executar o Projeto

1. Clone este repositório:
   ```bash
   git clone https://github.com/./.git
Acesse a pasta do projeto:

bash
Copiar código
cd SEU_REPOSITORIO
Execute o projeto com Maven:

bash
Copiar código
mvn spring-boot:run
Acesse a documentação Swagger:

bash
Copiar código
http://localhost:8080/swagger-ui/index.html
Testes com Postman
O arquivo de coleção do Postman está disponível neste repositório (postman_collection.json).
Para testar:

Abra o Postman.

Vá em Importar → Arquivos → selecione postman_collection.json.

Execute as requisições na ordem indicada.

Autora
Rafaella Brunorio
Desenvolvedora em formação | Foco em Back-end com Java e Spring Boot
