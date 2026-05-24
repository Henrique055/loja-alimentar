# Loja Alimentar – Spring Boot

---

## Pré-requisitos

- Java 17 ou superior
- MySQL 8
- Maven

---

## Base de dados

Criar a base de dados e carregar os dados iniciais:

```bash
mysql -u root -p < database/basedados.sql
```

---

## Execução

```bash
./mvnw spring-boot:run
```

A aplicação fica disponível em `http://localhost:8080`.

---

## Resumo rápido

```bash
mysql -u root -p < database/basedados.sql
./mvnw spring-boot:run
```

Abrir no browser: `http://localhost:8080/login.html`

---

## Utilizadores de teste

| Username | Password | Role  |
|----------|----------|-------|
| admin    | admin123 | ADMIN |
| joao     | 1234     | USER  |
| maria    | 1234     | USER  |
