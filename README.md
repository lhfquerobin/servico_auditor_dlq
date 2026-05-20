# Serviço Auditor DLQ

## Objetivo

Este projeto visa consumir mensagens da Dead Letter Queue (DLQ) da AWS SQS e persistir as informações num banco de dados PostgreSQL para auditoria.

---

# Arquitetura Escolhida

O sistema foi desenvolvido utilizando Layered Architecture (Arquitetura em Camadas) em conjunto com o padrão de modelo anêmico (Anemic Domain Model), centralizando as regras de negócio na camada de serviços.

Escolhi essa arquitetura por ser simples, organizada e adequada para microsserviços pequenos com responsabilidades bem definidas.

A separação em camadas facilita:
- manutenção
- organização do código
- separação de responsabilidade

A utilização do padrão anêmico foi adotada devido à simplicidade da regra de negócio, já que o sistema não possui entidades complexas de domínio, sendo responsável principalmente pelo armazenamento de informações de auditoria, logs e erros provenientes da DLQ.

---

# Estrutura do Projeto

```text
consumer     -> responsável por consumir mensagens da DLQ e realizar o mapeamento do payload
service      -> responsável pelas regras de negócio
repository   -> responsável pela comunicação com o banco de dados
domain       -> responsável pelos DTOs, entidades e enums
exception    -> responsável pelas exceções personalizadas