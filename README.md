# wp-labs-234004

Репозиториум за лабораториските вежби по Веб програмирање (2026).

Секоја вежба е во посебна папка:

| Папка | Опис |
|---|---|
| `Lab1` | Spring Boot апликација за регистрација на работилници (Servlets + Thymeleaf) |
| `Lab2` | Иста апликација со Spring MVC контролери, инструктори и CRUD за работилници |
| `Lab3` | Перзистенција со Spring Data JPA + Hibernate (H2/PostgreSQL профили) |

## Апликацијата се стартува:

Потребно е: JDK 25 и Maven. За `prod` профилот потребен е PostgreSQL (Docker Compose е вклучен во `Lab3`).

```bash
cd Lab3
docker compose up -d
mvn spring-boot:run
```

За H2 (`dev` профил):

```bash
cd Lab3
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

http://localhost:8080/
