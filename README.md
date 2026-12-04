<div align="center">

# GenNOVA

### Sistema de Gerenciamento de Projetos e Requisitos

Aplicação desktop para centralizar projetos, organizar requisitos e acompanhar o histórico de alterações ao longo do desenvolvimento.

![Java 26](https://img.shields.io/badge/Java-26-orange?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)
![Interface](https://img.shields.io/badge/Interface-Java%20Swing-437291)
![Persistência](https://img.shields.io/badge/Persist%C3%AAncia-JSON%20%7C%20Gson-5B8C5A)

</div>

---

## Sumário

- [Sobre o projeto](#sobre-o-projeto)
- [Funcionalidades](#funcionalidades)
- [Perfis e permissões](#perfis-e-permissões)
- [Classificações e status](#classificações-e-status)
- [Regras de negócio](#regras-de-negócio)
- [Arquitetura e organização](#arquitetura-e-organização)
- [Tecnologias utilizadas](#tecnologias-utilizadas)
- [Como executar](#como-executar)
- [Primeiro acesso](#primeiro-acesso)
- [Persistência e segurança dos dados](#persistência-e-segurança-dos-dados)
- [Observações](#observações)

## Sobre o projeto

O **GenNOVA** é um sistema desktop desenvolvido em Java para apoiar o gerenciamento de projetos e seus requisitos. A aplicação reúne em um único ambiente o cadastro de projetos, a definição de responsáveis, a organização dos requisitos e o acompanhamento das modificações realizadas.

Seu objetivo é facilitar a rastreabilidade das informações durante o ciclo de vida dos projetos, permitindo identificar o que foi solicitado, como cada requisito está classificado, qual é sua situação atual e quem realizou as alterações registradas.

A aplicação possui interface gráfica construída com **Java Swing**, componentes visuais estilizados com **FlatLaf** e armazenamento local em arquivos **JSON**.

## Funcionalidades

### Visão geral (Dashboard)

Apresenta um resumo do conteúdo cadastrado no sistema, com indicadores de:

- Projetos registrados;
- Requisitos cadastrados;
- Usuários existentes;
- Alterações registradas nos requisitos.

Também exibe as cinco atividades mais recentes, incluindo o requisito relacionado, a descrição da alteração, o usuário responsável, o projeto e a data/hora.

### Gerenciamento de projetos

Permite consultar e organizar os projetos cadastrados. Cada projeto possui:

- Identificador;
- Nome e descrição;
- Responsável, selecionado entre os usuários cadastrados;
- Status;
- Data de criação;
- Lista de requisitos associados.

O usuário pode pesquisar projetos, consultar seus detalhes, editar informações e excluir projetos, respeitando as permissões do perfil. A tela de detalhes apresenta a quantidade total de requisitos e quantos estão concluídos.

> **Atenção:** excluir um projeto também remove os requisitos associados a ele.

### Gerenciamento de requisitos

Os requisitos são vinculados a um projeto e podem ser classificados como:

- **Funcionais:** identificados pelo prefixo `RF`;
- **Não funcionais:** identificados pelo prefixo `RNF`;
- **Regras de negócio:** identificadas pelo prefixo `RN`.

O sistema gera automaticamente um código para cada requisito, de forma sequencial por projeto e por tipo. Exemplos: `RF001`, `RNF001` e `RN001`.

Cada requisito possui título, descrição, tipo, prioridade, status, data de criação, data da última atualização e histórico de alterações. As operações disponíveis incluem:

- Cadastrar requisitos em um projeto;
- Consultar requisitos de diferentes projetos;
- Filtrar a listagem por projeto e pesquisar registros;
- Editar título, descrição e prioridade;
- Alterar o status;
- Consultar os detalhes e as alterações recentes;
- Excluir requisitos, conforme as permissões do usuário.

O tipo e o código gerado são preservados durante a edição de um requisito.

### Histórico de alterações

O histórico reúne os eventos registrados nos requisitos e apresenta:

- Data e hora da alteração;
- Projeto relacionado;
- Código e título do requisito;
- Nome do usuário responsável;
- Descrição da modificação.

Os registros são exibidos do mais recente para o mais antigo. O sistema registra a criação do requisito, alterações em título, descrição e prioridade, e mudanças de status. O nome do usuário é armazenado no próprio registro para manter a identificação do autor mesmo que sua conta seja removida posteriormente.

### Gerenciamento de usuários

Disponível exclusivamente para o perfil **Gerente de projeto**. Permite cadastrar, consultar, pesquisar, editar e excluir usuários, definindo o nome, login, senha e perfil de acesso.

O sistema valida os logins para evitar duplicidade e aplica regras para preservar a existência de pelo menos um gerente de projeto.

### Autenticação e controle de acesso

A aplicação possui tela de login e mantém a sessão do usuário autenticado. As operações são verificadas na camada de serviços, além do controle visual dos botões e telas, para impedir ações não permitidas pelo perfil.

## Perfis e permissões

O GenNOVA possui quatro perfis de usuário:

| Permissão | Comum | Gerente de projeto | Analista | Desenvolvedor |
|---|:---:|:---:|:---:|:---:|
| Visualizar projetos, requisitos e histórico | ✓ | ✓ | ✓ | ✓ |
| Cadastrar, editar e excluir projetos | — | ✓ | — | — |
| Cadastrar requisitos | — | ✓ | ✓ | ✓ |
| Editar requisitos | — | ✓ | ✓ | ✓ |
| Alterar status de requisitos | — | ✓ | ✓ | ✓ |
| Excluir requisitos | — | ✓ | ✓ | — |
| Gerenciar usuários | — | ✓ | — | — |

**Resumo dos perfis:**

- **Comum:** possui acesso somente para consulta.
- **Gerente de projeto:** possui acesso a todas as funcionalidades, incluindo gerenciamento de projetos e usuários.
- **Analista:** pode criar, editar, alterar o status e excluir requisitos, mas não gerencia projetos nem usuários.
- **Desenvolvedor:** pode criar e editar requisitos e alterar seus status, mas não pode excluí-los nem gerenciar projetos ou usuários.

## Classificações e status

### Status dos projetos

| Status | Significado |
|---|---|
| Planejamento | Projeto em fase de organização. |
| Em andamento | Projeto em execução. |
| Em pausa | Projeto temporariamente interrompido. |
| Concluído | Projeto finalizado. |
| Cancelado | Projeto cancelado. |

### Status dos requisitos

| Status | Significado |
|---|---|
| Em análise | Requisito em avaliação. |
| Em revisão | Requisito em processo de revisão. |
| Em desenvolvimento | Requisito em implementação. |
| Concluído | Requisito marcado como concluído. |
| Aprovado | Requisito aprovado. |
| Rejeitado | Requisito rejeitado. |

### Prioridades

Os requisitos podem receber uma das seguintes prioridades: **Baixa**, **Média** ou **Alta**.

## Regras de negócio

Algumas validações importantes implementadas no sistema:

- O nome de um projeto deve possuir pelo menos três caracteres, sua descrição não pode ficar vazia e deve existir um responsável válido.
- O título de um requisito deve possuir pelo menos três caracteres; a descrição, o tipo, a prioridade e o status também precisam ser informados no cadastro.
- O login de um usuário deve possuir de 3 a 30 caracteres e aceitar somente letras, números, ponto, hífen e sublinhado. Os logins não podem ser duplicados.
- A senha cadastrada deve possuir pelo menos quatro caracteres.
- Um usuário não pode excluir a própria conta enquanto estiver autenticado.
- O último usuário com perfil de Gerente de projeto não pode ser excluído nem perder esse perfil.
- Um usuário que seja responsável por algum projeto não pode ser excluído antes de ter sua responsabilidade transferida.
- Apenas o Gerente de projeto pode cadastrar, editar ou excluir projetos e gerenciar usuários.

## Arquitetura e organização

O projeto está organizado em camadas, separando a interface gráfica, as entidades, as regras de negócio e a persistência dos dados.

```text
src/
└── main/
    ├── java/com/mycompany/gerenciamentorequisitos/
    │   ├── enums/         # Tipos, status, prioridades e perfis
    │   ├── exception/     # Exceções de negócio e de acesso
    │   ├── model/         # Entidades e estrutura dos dados
    │   ├── repository/    # Contrato e implementação da persistência JSON
    │   ├── service/       # Regras de negócio, autenticação e permissões
    │   ├── utils/         # Estilos, mensagens, formatação e senhas
    │   ├── views/         # Telas Swing e formulários do NetBeans (.form)
    │   └── Main.java      # Inicialização da aplicação
    └── resources/
        └── icons/         # Ícones SVG utilizados pela interface
```

### Responsabilidade das camadas

| Camada | Responsabilidade |
|---|---|
| `views` | Apresentar as telas e receber as interações do usuário. |
| `model` | Representar usuários, projetos, requisitos, alterações e a estrutura geral dos dados. |
| `service` | Aplicar validações, executar operações e verificar permissões. |
| `repository` | Definir o contrato de armazenamento e implementar a leitura e gravação em JSON. |
| `enums` | Centralizar os tipos de requisito, prioridades, status e perfis de acesso. |
| `exception` | Representar violações de regras de negócio e tentativas de acesso não permitido. |
| `utils` | Reunir estilos visuais, mensagens, formatação e funções relacionadas a senhas. |

A interface foi construída com o **NetBeans GUI Builder**. Por isso, algumas telas possuem arquivos `.form` associados aos arquivos `.java`.

## Tecnologias utilizadas

| Tecnologia | Utilização |
|---|---|
| Java 26 | Linguagem e plataforma de desenvolvimento. |
| Java Swing | Construção da interface gráfica desktop. |
| NetBeans GUI Builder | Criação e edição visual dos formulários. |
| FlatLaf 3.8 | Tema visual da aplicação. |
| FlatLaf Extras 3.7.2 | Componentes e recursos adicionais do FlatLaf. |
| Gson 2.13.2 | Serialização e desserialização dos dados em JSON. |
| Maven | Gerenciamento de dependências e compilação do projeto. |

As dependências estão declaradas no arquivo `pom.xml`.

## Como executar

### Pré-requisitos

- **JDK 26**, conforme a versão de compilação configurada no `pom.xml` (`maven.compiler.release`);
- **Apache Maven**;
- Conexão com a internet na primeira compilação, caso as dependências ainda não estejam disponíveis no repositório local do Maven.

### 1. Clonar o repositório

Substitua o endereço abaixo pela URL do repositório no GitHub:

```bash
git clone https://github.com/kevmendess/Java_POO.git
cd Java_POO
```

### 2. Compilar e executar

Na raiz do projeto, onde está localizado o `pom.xml`, execute:

```bash
mvn clean compile exec:java
```

A classe principal configurada no Maven é:

```text
com.mycompany.gerenciamentorequisitos.Main
```

### Executar pelo NetBeans

1. Abra o NetBeans.
2. Selecione **Open Project** e escolha a pasta do projeto que contém o `pom.xml`.
3. Aguarde o Maven carregar as dependências.
4. Execute o projeto pela IDE ou rode a classe `Main.java`.

## Primeiro acesso

Na inicialização, o sistema verifica se já existe algum usuário com o perfil **Gerente de projeto**. Caso não exista, cria automaticamente uma conta administrativa inicial:

| Campo | Valor |
|---|---|
| Login | `admin` |
| Senha | `admin123` |

Essa conta é criada somente quando o sistema não encontra um gerente de projeto cadastrado. Após o primeiro login, recomenda-se alterar a senha em **Usuários → Editar usuário**.

## Persistência e segurança dos dados

O GenNOVA utiliza arquivos JSON para armazenar os dados localmente. O arquivo principal é criado no caminho:

```text
dados/genova.json
```

A persistência é implementada pela classe `JsonRepository`, que utiliza Gson e segue o contrato definido por `GenovaRepository`.

O processo de armazenamento possui alguns cuidados:

- Os dados são carregados para a memória e compartilhados pelos serviços durante a execução.
- Ao salvar, o sistema escreve primeiro em um arquivo temporário (`.tmp`).
- A versão anterior do JSON é copiada para um arquivo de segurança (`.bak`).
- O arquivo temporário substitui o arquivo principal, utilizando movimentação atômica quando suportada pelo sistema de arquivos.
- Se o JSON principal não puder ser lido, o repositório tenta recuperar os dados a partir da cópia de segurança.

As senhas não são armazenadas em texto puro. A aplicação utiliza **PBKDF2 com HMAC-SHA-256**, sal aleatório e derivação de hash para armazená-las e verificá-las.

Os arquivos de dados (`dados/genova.json`, `dados/*.bak` e `dados/*.tmp`) estão listados no `.gitignore`, evitando que informações locais sejam adicionadas ao controle de versão por acidente. Para preservar os dados de uma instalação, mantenha uma cópia segura da pasta `dados`.

## Observações

- A persistência atual é local e baseada em arquivos JSON; o projeto não utiliza um banco de dados servidor.
- O histórico apresentado pelo sistema é voltado às alterações dos requisitos. Operações de exclusão de requisitos e de projetos não são registradas como eventos de auditoria.
- A exclusão de um requisito remove também o histórico que estava associado a ele, pois os registros ficam armazenados junto ao próprio requisito.
- O repositório analisado não contém um arquivo `LICENSE`. Antes de distribuir ou permitir a reutilização do código, defina e adicione a licença apropriada.

---

<div align="center">
Desenvolvido por Kevin Iohan Mendes de Sousa e João Victor Oliveira Santos, este projeto é o resultado de estudos aprofundados em Programação Orientada a Objetos e desenvolvido como projeto de Gerenciamento de Requisitos com Java na Universidade Federal do Ceará (UFC), Campus Russas.

</div>
