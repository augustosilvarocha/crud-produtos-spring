# API REST de Produtos - Spring Boot

CRUD de produtos em memória (sem banco de dados)

## Classe Produto
### Atributos: 
- `id: Long`, `nome: String`, `preco: double`, `quantidade: int`

## Endpoints
- `GET /produtos` → lista todos os produtos
- `GET /produtos/{id}` → busca por ID o produto
- `POST /produtos` → adiciona novo produto
- `PUT /produtos/{id}` → atualiza o produto com base no id
- `DELETE /produtos/{id}` → remove o produto com base no id
- `GET /produtos/search?nome=` → filtra por nome o produto
