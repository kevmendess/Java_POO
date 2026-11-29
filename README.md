# GenNOVA — Gerenciamento de Requisitos

Aplicação desktop em **Java (Swing + NetBeans GUI Builder)** com tema FlatLaf e persistência em JSON (Gson).

## Como executar
- Requisitos: JDK compatível com o `pom.xml` e Maven (ou abrir no NetBeans e executar `Main`).
- `mvn compile exec:java` (classe principal: `com.mycompany.gerenciamentorequisitos.Main`).
- Os dados ficam em `dados/genova.json` (cópia de segurança automática em `genova.json.bak`).

## Primeiro acesso
Se não existir nenhum **gerente de projeto**, o sistema cria o usuário `admin` / `admin123`
(a tela de login avisa). Troque a senha em *Usuários > Editar*.

## Perfis
| Perfil | Permissões |
|---|---|
| Comum | Apenas visualiza projetos, requisitos e histórico |
| Gerente de projeto | Tudo (inclui projetos e usuários) |
| Analista | Requisitos (criar, editar, status, excluir) |
| Desenvolvedor | Requisitos (criar, editar, status), sem excluir |

## Estrutura
- `enums/` status, prioridade, tipo de requisito e perfis (com rótulos e permissões)
- `model/` entidades · `repository/` persistência JSON · `service/` regras de negócio e permissões
- `views/` telas (cada `.java` tem seu `.form` do NetBeans) · `utils/` estilos, mensagens, formatação, senha
