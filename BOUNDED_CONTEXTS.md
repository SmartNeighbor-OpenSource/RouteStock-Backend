# RouteStock — Backend (DDD + Spring Boot + PostgreSQL)

Backend de **RouteStock** (startup *SmartNeighbor*) construido replicando la arquitectura
del proyecto de referencia `learning-center-platform`: **Domain-Driven Design por bounded
context**, con separación estricta entre el modelo de dominio y la persistencia JPA
(aggregates de dominio puros + persistence entities + assemblers).

## Bounded Contexts

Se identificaron 4 bounded contexts a partir del *Ubiquitous Language* y las épicas (EP02–EP05)
del informe TB1, más un módulo `shared`.

| Contexto | Responsabilidad | Ubiquitous Language cubierto | Épicas |
|----------|-----------------|------------------------------|--------|
| **iam** | Identidad y acceso: registro, login, perfiles de comerciante/consumidor | Comerciante, Consumidor, Perfil | EP02 (US07–US13, US36) |
| **commerce** | Comercios: bodegas, comercios locales, vendedores ambulantes, ubicación, calificaciones | Bodega/Comercio Local, Vendedor Ambulante, Ubicación, Calificación, Digitalización | EP03/EP04 (US08, US14, US20–US23, US33) |
| **inventory** | Inventario y productos: stock, disponibilidad, precios, búsqueda | Inventario, Producto, Disponibilidad, Búsqueda por Cercanía | EP03/EP04 (US15–US19) |
| **ordering** | Pedidos y carrito: ítems, estado del pedido, tipo de entrega, dirección | Pedido, Ruta de Entrega, Disponibilidad | EP05 (US24–US30) |
| **shared** | Componentes transversales: Result, ApplicationError, auditoría, OpenAPI, i18n, manejo de errores | — | EP07 |

### Relaciones entre contextos (ACL)

Se respeta el aislamiento mediante **Anti-Corruption Layers** (`interfaces/acl` + `application/acl`):

- `commerce` → consulta a `iam` (`IamContextFacade.isMerchant`) al registrar una tienda.
- `inventory` → consulta a `commerce` (`CommerceContextFacade.existsStoreById`) al añadir un producto.
- `ordering` → consulta a `iam` (consumidor existe) y a `commerce` (tienda existe) al confirmar un pedido.

## Estructura de cada contexto (idéntica al proyecto de referencia)

```
<contexto>/
├── domain/
│   ├── model/
│   │   ├── aggregates/      # Aggregate root (extiende AbstractDomainAggregateRoot)
│   │   ├── entities/        # Entidades hijas (p.ej. OrderItem)
│   │   ├── commands/        # Records de comando
│   │   ├── queries/         # Records de consulta
│   │   ├── events/          # Domain events
│   │   └── valueobjects/    # Value objects (records / enums)
│   └── repositories/        # Interfaces de repositorio del dominio
├── application/
│   ├── commandservices/     # Interfaces de servicios de comando
│   ├── queryservices/       # Interfaces de servicios de consulta
│   ├── acl/                 # Implementación del facade ACL
│   └── internal/
│       ├── commandservices/ # Implementaciones (@Service)
│       └── queryservices/
├── infrastructure/
│   └── persistence/jpa/
│       ├── entities/        # Persistence entities (extienden AuditableAbstractPersistenceEntity)
│       ├── embeddables/     # @Embeddable de value objects
│       ├── converters/      # AttributeConverter de value objects simples
│       ├── assemblers/      # Mapeo dominio <-> persistencia
│       ├── repositories/    # Spring Data JpaRepository
│       └── adapters/        # Implementación del repositorio de dominio
└── interfaces/
    ├── rest/                # Controllers
    │   ├── resources/       # DTOs request/response
    │   └── transform/       # Assemblers resource <-> command/entity
    └── acl/                 # Interface del facade ACL (published language)
```

## Endpoints REST principales

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | `/api/v1/authentication/sign-up` | Registro de comerciante/consumidor |
| POST | `/api/v1/authentication/sign-in` | Inicio de sesión |
| GET  | `/api/v1/users/{id}` · `/api/v1/users` | Consulta de usuarios |
| POST | `/api/v1/stores` | Registrar comercio |
| PUT  | `/api/v1/stores/{id}` | Editar comercio |
| POST | `/api/v1/stores/{id}/ratings` | Calificar comercio (1–5) |
| GET  | `/api/v1/stores?type=BODEGA` | Listar/filtrar comercios |
| POST | `/api/v1/products` | Añadir producto al inventario |
| PATCH| `/api/v1/products/{id}/price` · `/stock` | Editar precio / stock |
| DELETE | `/api/v1/products/{id}` | Eliminar producto |
| GET  | `/api/v1/products?storeId=` · `?name=` | Inventario por tienda / búsqueda |
| POST | `/api/v1/orders` | Confirmar carrito y crear pedido |
| PATCH| `/api/v1/orders/{id}/status` | Actualizar estado del pedido |
| GET  | `/api/v1/orders?consumerId=` · `?storeId=` | Mis pedidos / pedidos entrantes |

Documentación interactiva: **Swagger UI** en `http://localhost:8080/swagger-ui.html`.

## Base de datos (PostgreSQL)

A diferencia del proyecto de referencia (que usa MySQL), RouteStock usa **PostgreSQL** con
**Spring Data JPA**. La configuración está en `application.properties` + perfiles `dev`/`prod`.

> Nota: PostgREST es una herramienta distinta (genera una API directamente desde Postgres y
> reemplazaría el backend Spring). Aquí se usa **PostgreSQL como motor de base de datos** junto
> con el backend Spring Boot, que es lo coherente con la arquitectura DDD del curso.

### Variables de entorno (con defaults de desarrollo)

| Variable | Default dev |
|----------|-------------|
| `DATABASE_URL` | `localhost` |
| `DATABASE_PORT` | `5432` |
| `DATABASE_NAME` | `routestock` |
| `DATABASE_USER` | `postgres` |
| `DATABASE_PASSWORD` | `postgres` |

### Crear la base de datos local

```bash
# con Docker
docker run --name routestock-db -e POSTGRES_DB=routestock \
  -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 -d postgres:16
```

En perfil `dev`, Hibernate crea/actualiza el esquema automáticamente (`ddl-auto=update`).
En `prod` solo valida (`ddl-auto=validate`).

## Ejecutar

```bash
./gradlew bootRun                 # perfil dev por defecto
./gradlew bootRun --args='--spring.profiles.active=prod'
```

Requiere **JDK 26** (definido en `build.gradle`).

## Dependencias (build.gradle)

Las mismas que el proyecto de referencia, adaptadas a Gradle y Postgres:
`spring-boot-starter-data-jpa`, `-validation`, `-webmvc`, `springdoc-openapi-starter-webmvc-ui`,
`pluralize` (naming strategy), `lombok`, `devtools`, y el driver `org.postgresql:postgresql`.
