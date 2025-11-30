# Documentação da API REST de Gerenciamento de Tarefas

## Visão Geral

Esta API REST foi desenvolvida seguindo os padrões REST e utiliza Spring Boot com Spring Data JPA para manipulação de dados em banco MySQL.

## Acesso à Documentação Interativa

### Swagger UI

Após iniciar a aplicação, acesse a documentação interativa do Swagger em:

```
http://localhost:8080/swagger-ui.html
```

### OpenAPI JSON

O arquivo OpenAPI/Swagger em formato JSON está disponível em:

```
http://localhost:8080/api-docs
```

## Exportando para Postman

### Método 1: Importar do OpenAPI

1. Acesse `http://localhost:8080/api-docs` no navegador
2. Copie o conteúdo JSON
3. No Postman:
   - Clique em **Import**
   - Selecione **Raw text**
   - Cole o JSON copiado
   - Clique em **Continue** e depois em **Import**

### Método 2: Importar via URL

1. No Postman:
   - Clique em **Import**
   - Selecione a aba **Link**
   - Cole a URL: `http://localhost:8080/api-docs`
   - Clique em **Continue** e depois em **Import**

## Endpoints da API

### Base URL
```
http://localhost:8080/api/tarefas
```

### Endpoints Disponíveis

#### 1. Listar todas as tarefas
- **Método:** `GET`
- **URL:** `/api/tarefas`
- **Resposta:** Lista de todas as tarefas

#### 2. Buscar tarefa por ID
- **Método:** `GET`
- **URL:** `/api/tarefas/{id}`
- **Parâmetros:** `id` (Long) - ID da tarefa
- **Resposta:** Dados da tarefa ou 404 se não encontrada

#### 3. Criar nova tarefa
- **Método:** `POST`
- **URL:** `/api/tarefas`
- **Body (JSON):**
```json
{
  "nome": "Nome da tarefa",
  "dataEntrega": "2024-12-31",
  "responsavel": "Nome do responsável"
}
```
- **Resposta:** Tarefa criada com status 201

#### 4. Atualizar tarefa
- **Método:** `PUT`
- **URL:** `/api/tarefas/{id}`
- **Parâmetros:** `id` (Long) - ID da tarefa
- **Body (JSON):** Mesmo formato do POST
- **Resposta:** Tarefa atualizada ou 404 se não encontrada

#### 5. Remover tarefa
- **Método:** `DELETE`
- **URL:** `/api/tarefas/{id}`
- **Parâmetros:** `id` (Long) - ID da tarefa
- **Resposta:** 204 (No Content) se removida ou 404 se não encontrada

## Padrões REST Implementados

✅ Uso correto dos verbos HTTP (GET, POST, PUT, DELETE)
✅ URLs semânticas e intuitivas
✅ Códigos de status HTTP apropriados:
   - 200: Sucesso
   - 201: Criado
   - 204: Sem conteúdo (sucesso na remoção)
   - 404: Não encontrado
   - 400: Requisição inválida
✅ Respostas em formato JSON
✅ Validação de dados de entrada
✅ Estrutura de recursos RESTful

## Configuração do Banco de Dados

A aplicação está configurada para usar MySQL. Certifique-se de:

1. Ter o MySQL instalado e rodando
2. Criar o banco de dados (ou deixar que a aplicação crie automaticamente)
3. Configurar as credenciais no arquivo `application.properties`

### Exemplo de configuração:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/demo_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=sua_senha
```

## Tecnologias Utilizadas

- **Java** com Spring Boot
- **Spring Data JPA** para manipulação de dados
- **MySQL** como banco de dados relacional
- **SpringDoc OpenAPI** para documentação da API
- **Bean Validation** para validação de dados

