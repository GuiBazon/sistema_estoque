# Stock Management System (Java + SQLite)

Sistema de controle de estoque via console (CLI) desenvolvido em Java. Este projeto implementa persistência de dados local utilizando SQLite e segue padrões de arquitetura para separação entre regras de negócio e acesso a dados.

Diferente de sistemas que operam apenas em memória volátil, esta aplicação mantém os registros salvos em disco (`estoque.db`), garantindo a durabilidade das informações entre execuções.

## Funcionalidades

* **CRUD Completo:**
  * **Create:** Cadastro de novos produtos.
  * **Read:** Listagem de todo o inventário recuperado do banco de dados.
  * **Update:** Atualização de preços e quantidades (com validação de existência do ID).
  * **Delete:** Remoção de produtos com confirmação de segurança.
* **Persistência Automática:** O banco de dados e as tabelas são criados automaticamente na primeira execução, sem necessidade de instalação de servidores SQL externos.
* **Tratamento de Entradas:** Camada utilitária (`InputHelper`) que previne falhas de execução (runtime exceptions) causadas por tipos de dados incorretos ou entradas nulas.

## Tecnologias e Dependências

* **Java JDK:** Linguagem base.
* **SQLite JDBC:** Driver para comunicação com o banco de dados.
* **Maven:** Gerenciamento de dependências e build do projeto.
* **SQL:** Linguagem de consulta estruturada para manipulação dos registros.

## Arquitetura e Padrões de Projeto

O projeto foi estruturado para garantir desacoplamento e organização:

### 1. Data Access Object (DAO)
A interação com o banco de dados é isolada na classe `ProdutoDAO`. Isso encapsula as instruções SQL (INSERT, UPDATE, DELETE, SELECT), impedindo que o código de interface (`Main`) tenha conhecimento direto da linguagem de banco de dados.

### 2. Modelo de Domínio (POJO)
A classe `Produto` representa a entidade de negócio pura, sem dependências de frameworks, facilitando o transporte de dados entre a camada de persistência e a interface.

### 3. Gerenciamento de Conexão
A classe `ConexaoDB` implementa a lógica de conexão JDBC. Ela é responsável por verificar a existência do arquivo do banco e inicializar a estrutura de tabelas caso necessário.
