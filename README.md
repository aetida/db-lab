# DB Lab — космические исследования

Учебный проект на Java 25, Spring Boot 3.5, Spring Data JPA (Hibernate) и PostgreSQL.

## Что реализовано

Пять сущностей:

- `Planet` — планета;
- `Satellite` — спутник;
- `Atmosphere` — атмосфера;
- `Spacecraft` — космический аппарат;
- `Research` — исследование, связывающее аппарат и планету.

Связи:

- **1:N** — `Planet` ↔ `Satellite`: двусторонняя связь, владелец — `Satellite` с `@ManyToOne` и `@JoinColumn`, обратная сторона — `Planet` с `@OneToMany(mappedBy = "planet")`;
- **1:1** — `Planet` ↔ `Atmosphere`: внешний ключ находится в таблице `atmospheres` и имеет ограничение `UNIQUE`;
- **N:M через сущность-связку** — `Spacecraft` ↔ `Planet` через `Research`; у исследования есть собственные атрибуты: дата, статус и примечание.

Для каждой сущности создан свой `JpaRepository`. Показаны три вида запросов:

- запрос из имени метода: `ResearchRepository.findByStatus`;
- JPQL: `PlanetRepository.findWithinDistance`;
- нативный SQL: `ResearchRepository.findBySpacecraftNameNative`.

В `SpaceResearchService.searchResearches` используется Criteria API с необязательными фильтрами.
Транзакции открываются на методах сервиса.

## Требования

- JDK 25;
- Docker с Docker Compose.

Проверить Java:

```bash
java -version
```

## Запуск

1. Создать локальный файл с параметрами базы данных из шаблона:

Windows CMD:

```bat
copy .env.example .env
```

Git Bash/Linux/macOS:

```bash
cp .env.example .env
```

Указать в `.env` свои логин и пароль. Файл `.env` используется и Docker Compose, и Spring Boot, но исключён из Git. В репозитории хранится только безопасный шаблон `.env.example`.

2. Запустить PostgreSQL:

```bash
docker compose up -d
```

3. Запустить приложение:

Windows:

```bash
mvnw.cmd spring-boot:run
```

Git Bash/Linux/macOS:

```bash
./mvnw spring-boot:run
```

Приложение доступно по адресу `http://localhost:8080`.
При первом запуске автоматически создаются таблицы и демонстрационные данные.

Параметры подключения задаются в `.env`:

- `DB_HOST` — адрес PostgreSQL (для локального Docker Compose — `localhost`);
- `DB_PORT` — опубликованный порт PostgreSQL;
- `DB_NAME` — имя базы;
- `DB_USERNAME` — пользователь;
- `DB_PASSWORD` — пароль.

Переменные окружения операционной системы с теми же именами имеют приоритет над значениями из `.env`.

## Проверка задания через REST

### Все планеты, включая атмосферу и спутники

```bash
curl http://localhost:8080/api/planets
```

Ответ демонстрирует связи 1:1 и 1:N.

### JPQL-запрос: планеты не дальше заданного расстояния

```bash
curl "http://localhost:8080/api/planets?maxDistance=300"
```

### Запрос из имени метода: исследования по статусу

```bash
curl "http://localhost:8080/api/researches/by-status?status=IN_PROGRESS"
```

Допустимые статусы: `PLANNED`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`.

### Нативный SQL: исследования аппарата

```bash
curl "http://localhost:8080/api/researches/by-spacecraft?name=Curiosity"
```

### Criteria API: динамические фильтры

Можно передать любое сочетание параметров `planet`, `spacecraft`, `status`, `dateFrom`, `dateTo`:

```bash
curl "http://localhost:8080/api/researches/search?planet=Mars&status=IN_PROGRESS&dateFrom=2020-01-01"
```

Без параметров эндпоинт вернёт все исследования:

```bash
curl http://localhost:8080/api/researches/search
```

Повторно создать демонстрационные данные при пустой базе можно запросом:

```bash
curl -X POST http://localhost:8080/api/demo-data
```

## Остановка базы

```bash
docker compose down
```

Удалить также сохранённые данные:

```bash
docker compose down -v
```
