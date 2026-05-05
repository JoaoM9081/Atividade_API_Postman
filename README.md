# API para Testes no Postman

Projeto Spring Boot criado para praticar testes de API no Postman.

## Como Rodar no Windows

Abra o terminal na pasta do projeto e execute a API:

```bat
mvnw.cmd spring-boot:run
```

A API ficará disponível em:

```txt
http://localhost:8080
```

## Endpoints

### Calculadora

Endpoint usado para realizar divisao entre dois numeros:

```txt
GET /calculadora/dividir
```

Endpoint usado para realizar multiplicacao entre dois numeros:

```txt
GET /calculadora/multiplicar
```

### Usuários

Endpoint usado para receber e validar os dados de um usuario:

```txt
POST /usuarios
```

Endpoint usado para testar um metodo nao permitido na rota de usuarios:

```txt
DELETE /usuarios
```

### Produtos

Endpoint usado para listar todos os produtos:

```txt
GET /produtos
```

Endpoint usado para filtrar produtos por categoria:

```txt
GET /produtos?categoria=vestuario
```

### Status

Endpoint usado para verificar se a API esta online:

```txt
GET /status
```