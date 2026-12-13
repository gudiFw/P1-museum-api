# Museum API

Autor/a: Nombre Apellido · 2º DAW · DWES · Proyecto 1

# Tema

API REST para gestionar museos y las exposiciones (obras) que tienen. El recurso principal es el **museo** (`Museum`) y el secundario es la **exposición** (`Exhibit`). Cada exposición pertenece a un museo y guarda su id en el campo `museumId`. Los datos se guardan en memoria.

# Cómo arrancarla

```
./mvnw spring-boot:run   (en PowerShell: .\mvnw.cmd spring-boot:run)
```

La API queda en http://localhost:8080. Los datos de ejemplo (6 museos y 10 exposiciones) se cargan al arrancar; los museos 5 y 6 no tienen exposiciones.

# Endpoints

| Método | Ruta | Qué hace | Respuestas |
|--------|------|----------|------------|
| GET | /api/v1/museums | Lista todos los museos | 200 |
| GET | /api/v1/museums/{id} | Un museo | 200 · 404 |
| POST | /api/v1/museums | Crea un museo | 201 + Location · 409 · 400 |
| PUT | /api/v1/museums/{id} | Reemplaza los datos de un museo | 200 · 404 · 409 · 400 |
| DELETE | /api/v1/museums/{id} | Borra un museo | 204 · 404 · 409 |
| GET | /api/v1/museums/{id}/exhibits | Exposiciones de un museo | 200 · 404 |
| GET | /api/v1/exhibits?category=PAINTING | Lista exposiciones; filtro opcional por categoría | 200 |
| GET | /api/v1/exhibits/{id} | Una exposición | 200 · 404 |
| POST | /api/v1/exhibits | Crea una exposición (`museumId` en el cuerpo) | 201 + Location · 404 · 400 |
| DELETE | /api/v1/exhibits/{id} | Borra una exposición | 204 · 404 |
| PATCH | /api/v1/exhibits/{id} | Cambia solo el estado (`{"status": "ON_LOAN"}`) | 200 · 404 · 400 |
| GET | /api/v1/museums/{id}/stats | Resumen: nº de exposiciones, por categoría, valor asegurado total, año medio | 200 · 404 |
| PUT | /api/v1/exhibits/{id} | Reemplaza una exposición | 200 · 404 · 400 |
| GET | /api/v1/exhibits?category=SCULPTURE&museumId=4 | Los dos filtros opcionales, por separado o juntos | 200 |

Valores de los enums: `MuseumType` (ART, HISTORY, SCIENCE, ARCHAEOLOGY), `ExhibitCategory` (PAINTING, SCULPTURE, ARTIFACT, PHOTOGRAPHY), `ExhibitStatus` (ON_DISPLAY, IN_STORAGE, ON_LOAN).

# Reglas de negocio

- 404 cuando se pide, modifica o borra un museo o una exposición que no existe, y cuando se crea o modifica una exposición con un `museumId` que no existe.
- 409 cuando se crea o modifica un museo con un nombre que ya tiene otro museo (sin distinguir mayúsculas).
- 409 cuando se borra un museo que todavía tiene exposiciones.
- 400 cuando el valor asegurado de una exposición es negativo, o su año es posterior al año actual, o faltan título, categoría o `museumId`.
- 400 cuando un museo no tiene nombre o tipo, o tiene un precio de entrada negativo.

# Ampliaciones hechas

- PATCH del estado de una exposición.
- Endpoint de resumen (`/museums/{id}/stats`) calculado con Streams.
- PUT del recurso secundario.
- Dos filtros opcionales combinados (`category` y `museumId`).

# Decisiones

- Las reglas de validación se comprueban a mano en el servicio y cada error es una excepción de dominio con `@ResponseStatus`, que heredan de `DomainException`.
- El filtro de exposiciones se aplica en el servicio con Streams, no en el controller.
- Si al crear una exposición no se indica estado, queda como `ON_DISPLAY`.
- La colección de Bruno está en `bruno/` y sus peticiones están numeradas en el orden en que hay que ejecutarlas con la aplicación recién arrancada; el número de cada petición indica el endpoint de la tabla.
