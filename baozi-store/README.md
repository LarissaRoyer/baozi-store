# Baozi Store – API REST

Trabalho da disciplina **Desenvolvimento Web Back-End** (Profa. Luciane Kanashiro).
Autora: **Larissa Royer – RU 5274854**

API REST simples para a Baozi Store, uma pequena loja de pão chinês (baozi), com cadastro de
clientes, produtos e pedidos.

## Tecnologias

- Java 17+
- Spring Boot 3 (Spring Web / MVC)
- Spring Data JPA (Hibernate)
- Banco relacional H2 em arquivo (opção de MySQL comentada no `application.properties`)
- JSON nos endpoints
- Postman para os testes

## Estrutura (padrão MVC)

```
src/main/java/br/com/baozistore
├── BaoziStoreApplication.java   (classe principal)
├── model        -> Cliente, Produto, Pedido (entidades JPA)
├── repository   -> ClienteRepository, ProdutoRepository, PedidoRepository
└── controller   -> ClienteController, ProdutoController, PedidoController
```

## Entidades

| Entidade | Campos |
|----------|--------|
| Cliente  | id (Long), nome (String), clienteDesde (LocalDate) |
| Produto  | id (Long), nome (String), preco (BigDecimal), estoque (Boolean) |
| Pedido   | id (Long), clienteId (Long), produtoId (Long), quantidade (Integer) |

## Endpoints

| Método | URL | Descrição |
|--------|-----|-----------|
| POST   | /clientes      | Cadastra cliente |
| GET    | /clientes      | Lista clientes |
| GET    | /clientes/{id} | Consulta cliente por ID |
| PUT    | /clientes/{id} | Atualiza cliente (opcional) |
| DELETE | /clientes/{id} | Apaga cliente |
| POST   | /produtos      | Cadastra produto |
| GET    | /produtos      | Lista produtos |
| GET    | /produtos/{id} | Consulta produto por ID |
| PUT    | /produtos/{id} | Atualiza produto (opcional) |
| DELETE | /produtos/{id} | Apaga produto |
| POST   | /pedidos       | Registra pedido |
| GET    | /pedidos       | Lista pedidos |
| GET    | /pedidos/{id}  | Consulta pedido por ID |
| PUT    | /pedidos/{id}  | Atualiza pedido (opcional) |
| DELETE | /pedidos/{id}  | Apaga pedido |

## Como executar

1. Importar no Eclipse: *File > Import > Maven > Existing Maven Projects*.
2. Executar `BaoziStoreApplication` (*Run As > Java Application*).
3. A API sobe em `http://localhost:8080`.
4. Importar no Postman o arquivo `postman/BaoziStore.postman_collection.json`.

Console do banco H2: `http://localhost:8080/h2-console`
(JDBC URL `jdbc:h2:file:./data/baozidb`, usuário `sa`, senha em branco).

## Exemplos de JSON

```json
POST /clientes
{ "nome": "Larissa5274854", "clienteDesde": "2026-11-23" }

POST /produtos
{ "nome": "Baozi de Carne de Porco", "preco": 6.50, "estoque": true }

POST /pedidos
{ "clienteId": 1, "produtoId": 1, "quantidade": 12 }
```
