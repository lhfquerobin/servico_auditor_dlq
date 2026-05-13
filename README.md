# Serviço Auditor DLQ

## Objetivo

Este projeto tem como objetivo consumir mensagens da Dead Letter Queue (DLQ) da AWS SQS e persistir as informações em um banco de dados PostgreSQL para auditoria.

---

# Arquitetura Escolhida

A arquitetura escolhida foi Layered Architecture (Arquitetura em Camadas).

Escolhi essa arquitetura por ser simples, organizada e adequada para microsserviços pequenos com responsabilidades bem definidas.

A separação em camadas facilita:
- manutenção
- organização do código
- separação de responsabilidades

---

# Estrutura do Projeto

```text
consumer     -> responsável por consumir mensagens da DLQ
service      -> responsável pelas regras de negócio
repository   -> responsável pela comunicação com o banco
domain       -> DTOs, entidades e enums
exception    -> exceções personalizadas