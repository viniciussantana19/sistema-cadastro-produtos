# Cadastro de Produtos em Java

## Sobre o projeto

Este projeto foi desenvolvido em Java com o objetivo de praticar e demonstrar conceitos fundamentais de Programação Orientada a Objetos (POO).

A aplicação permite cadastrar diferentes tipos de produtos (comuns, usados e importados), calcular seus respectivos preços e exibir etiquetas com informações específicas de cada categoria.

## Funcionalidades

- Cadastro de produtos comuns.
- Cadastro de produtos usados, incluindo data de fabricação.
- Cadastro de produtos importados, incluindo taxa alfandegária.
- Cálculo do preço total de produtos importados.
- Exibição das informações dos produtos de acordo com seu tipo.

## Conceitos de Programação Orientada a Objetos

O projeto aborda os seguintes conceitos:

- **Herança:** as classes `ImportedProduct` e `UsedProduct` herdam da classe principal `Product`.
- **Encapsulamento:** os atributos são privados e acessados por meio de getters e setters.
- **Polimorfismo:** utilização de uma lista do tipo `List<Product>` para armazenar objetos de diferentes subclasses.
- **Sobrescrita de métodos (Override):** as subclasses sobrescrevem o método `priceTag()` para apresentar informações específicas de cada tipo de produto.

## Estrutura do projeto

```text
src/
├── application/
│   └── Program.java
│
└── model/
    └── entities/
        ├── Product.java
        ├── ImportedProduct.java
        └── UsedProduct.java
