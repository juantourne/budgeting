
# Spring AI — Gerenciamento Financeiro

> Projeto desenvolvido a partir do Desafio de Projeto da Digital Innovation One (DIO) e Itaú, com o objetivo de explorar a integração entre Spring Boot e inteligência artificial utilizando Spring AI.

## Sumário

- [Sobre o Projeto](#sobre-o-projeto)
- [Objetivo](#objetivo)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Arquitetura da Aplicação](#arquitetura-da-aplicação)
- [Fluxo Principal da API](#fluxo-principal-da-api)
- [Melhorias Implementadas](#melhorias-implementadas)
- [Como Executar](#como-executar)
- [Aprendizados](#aprendizados)
- [Referências](#referências)

---

## Sobre o Projeto

Este projeto faz parte do desafio do curso do Itaú de Java com Inteligência Artificial.

A aplicação utiliza recursos de inteligência artificial para permitir a interação com funcionalidades de gerenciamento financeiro por meio de linguagem natural (NLP).

**Contexto do desenvolvimento:**

Inicialmente, o projeto era uma estrutura de transação em que o modelo de IA recebia um áudio e por meio dele era possível preencher as informações necessárias para fazer o cadastro da transação.
Entretanto, havia uma limitação em "Categorias", que acabava obrigando o desenvolvedor a ter que sempre preencher código para conseguir cadastrar áudios em que as transações não se encaixassem nas categorias cadastradas.

## Objetivo

O objetivo principal da aplicação é registrar gastos e transferências, ajudando o usuário a organizar melhor suas finanças.

Além de implementar a proposta original, este repositório busca explorar possibilidades de evolução do projeto por meio de melhorias incrementais, aplicando conceitos de desenvolvimento backend e integração com inteligência artificial.

## Tecnologias Utilizadas

As principais tecnologias utilizadas no desenvolvimento são:

- **Java:** linguagem de programação.
- **Spring Boot:** estrutura principal da aplicação.
- **Spring AI:** integração com modelos de inteligência artificial.
- **Spring Data JPA:** persistência e comunicação com o banco de dados.
- **MySQL:** banco de dados relacional.
- **Docker:** gerenciamento do ambiente de banco de dados.

## Arquitetura da Aplicação

A aplicação está organizada em camadas, buscando separar responsabilidades e facilitar a manutenção e evolução do código.

O projeto foi dividido da seguinte maneira:

```text
src/
├── main/
│   ├── java/
│   │   └── org/example/budgeting/
│   │       ├── application/
│   │       │       └── exceptions
│   │       ├── domain/
│   │       └── infrastructure/
│   │                ├── exception-handler
│   │                ├── dtos
│   │                └── persistence
│   │                        ├── entities
│   │                        └── repositories
│   └── resources/
│        │
│        ├── prompts 
│        │     └── system-message.st 
│        └── application.properties/
└── test/
    ├── java/
    └── resources/
            └── audio
```
 
A camada **domain** é responsável por armazenar as regras de negócio, objetos de valor e contratos de repositórios que serão utilizadas nas Use Cases da application.
Já a camada **application**, responsável por intermediar as duas camadas: coordenando as regras de negócio do domain enquanto utiliza implementações mais externas para se comunicar com a camada mais externa, a infrastructure.
Por último, a **infrastructure** que trata diretamente da persistência utilizando JPA, além de conter os controllers e handler que fazem a comunicação HTTP do cliente com o servidor.

## Fluxo Principal da API

## Fluxo principal da API

A aplicação segue uma arquitetura em camadas, separando as responsabilidades de entrada, processamento das regras de negócio e persistência dos dados.

1. **Recebimento da requisição:** a API recebe a solicitação do cliente por meio dos endpoints REST ou de uma interação com o assistente de IA.
2. **Camada de aplicação:** a requisição é encaminhada ao caso de uso correspondente, responsável por coordenar a operação e aplicar as regras necessárias.
3. **Camada de domínio:** as entidades e interfaces de repositório representam as regras e os conceitos centrais do sistema, sem dependência de tecnologias externas.
4. **Camada de infraestrutura:** implementa a comunicação com os bancos de dados por meio dos repositórios, utilizando Spring Data JPA e MySQL.
5. **Retorno:** o resultado do processamento é convertido em um DTO de saída e retornado ao cliente.

### Integração com inteligência artificial

O Spring AI permite que o assistente utilize ferramentas (*Tool Calling*) para executar operações disponibilizadas pela aplicação, como registrar transações e consultar informações financeiras. Essas ferramentas delegam o processamento aos casos de uso correspondentes, preservando a separação de responsabilidades.

## Melhorias Implementadas

A melhoria principal é a adição da entidade 'Category', que passou a responsabilidade de adicionar categorias novas do desenvolvedor para o cliente ou mesmo para o modelo de IA.
Então, sem essa nova entidade, áudios antes eram barrados por conta da falta de uma categoria específica cadastrada no código. Agora, é possível enviar um áudio pedindo a persistência de uma transação e pela IA ter tools de persistência de categoria, ela consegue cadastrar a categoria e depois a transação, sem devolver um áudio avisando que houve um erro interno no sistema.
Além de ser uma tool para a IA, vale ressaltar que um controller de categorias foi implementado para que o próprio cliente possa enviar requisições HTTP solicitando cadastro ou lista de categorias.

### Problema Identificado

O problema principal foi a limitação do cadastro de categorias. No entanto, ainda existem melhorias pendentes que poderiam ser adicionadas no futuro:
- formatação de categorias (padrão seria com todas as letras garrafais e em inglês);
- melhor formatação dos valores das transações;
- metadados de transações para registrar formato de arquivo, linguagem, modelo etc;
- validação de áudio recebido;
- ampliar verbos HTTP que faltaram nos controllers (DELETE, PUT ou PATCH).

A melhoria dos metadados acho interessante, pois poderia aumentar o escopo do projeto para que no futuro fosse possível ler outros tipos de entrada, como texto e imagens.

### Solução Proposta

Decidi utilizar de uma relação de muitos para um no banco (N:1), entre Transação e Categoria, permitindo que múltiplas transações estejam relacionadas a um id de categoria.

Essa mudança permitiu um certo desacoplamento de categorias das transações, permitindo que ambas sejam gerenciadas com entidades independentes.

### Implementação

Foram adicionadas entidade, classe e casos de uso referentes à Categoria, além de um novo caso de uso para transação em que se soma, todas as transações referentes a uma categoria.

Para a criação da entidade Categoria, houve a necessidade de se alterar a forma em que as transações eram registradas e manipuladas, contendo principalmente mudanças nos casos de uso para validação de categorias.

### Resultado Obtido

No momento, a aplicação recebe áudios ou requisições HTTP para o cadastro de transações e/ou categorias, sendo possível realizar tal tanto com áudios enviados para a transactions/ai como em requisições comum HTTP para outros endpoints.

## Como Executar

Para a execução, dois componentes são necessários: 
- o cadastro de uma chave de API da OpenAI como variável de ambiente;
- aplicativo Docker aberto.

Após o cadastro da chave de API, é possível utilizar de áudios de exemplo na pasta budgeting/test/resources/audio.
Outra possibilidade é de cadastrar áudios nessa pasta e registrá-las como "recording-n", sendo 'n' o número desejado.

### Pré-requisitos

- Java 25
- Docker e Docker Compose
- Chave de API da OpenAI Platform

### Inicialização

1. Clone este repositório.
2. Configure as variáveis de ambiente necessárias.
3. Inicialize os serviços com Docker Compose.
4. Execute o docker com docker compose up -d. 
5. Execute a aplicação Spring Boot.


## Aprendizados

Durante o desenvolvimento, foram explorados conceitos relacionados a:

- Integração de modelos de IA com aplicações Spring Boot;
- Utilização de ferramentas disponibilizadas ao modelo;
- Organização de aplicações em camadas;
- Persistência de dados com Spring Data JPA;
- Utilização de conceitos de containers e imagens com Docker;
- Configurações de banco de dados em ambiente Spring.

## Referências

- [Desafio Spring AI — Digital Innovation One](https://github.com/digitalinnovationone/dio-spring-boot-learning-track/blob/main/05-spring-ai/README.md)
- [Repositório original da trilha](https://github.com/digitalinnovationone/dio-spring-boot-learning-track)
- [Documentação oficial do Spring AI](https://docs.spring.io/spring-ai/reference/)
