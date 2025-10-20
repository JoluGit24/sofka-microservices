
# Reto Técnico – Gestión de Clientes, Cuentas y Movimientos

Este proyecto es parte de un reto técnico. Consiste en una aplicación desarrollada con Spring Boot para gestionar cuentas bancarias y sus transacciones. Incluye operaciones CRUD, validaciones, manejo de errores, y despliegue automatizado con Docker Compose.




## 🧰 Tecnologías utilizadas

- Java 21

- Spring Boot 3

- Maven

- Flyway

- Testcontainers

- MySQL

- RabbitMQ

- Docker




## ⚙️ Cómo ejecutar el proyecto

El proyecto raíz incluye:

- Customer-service
- Transaction-service
- Archivos init.sql a nivel de la carpeta Docker para la creación de las bases de datos de ambos servicios
- Archivo BaseDatos.sql
- Archivo de colección Postman de todos los endpoints
- Archivo docker-compose.yml


La ejecución del archivo docker compose iniciará:

Ambos microservicios customer en el puerto 8080 y transaction en el puerto 8081.

Las bases de datos MySQL con datos preestablecidos listo para pruebas de consumo.

RabbitMQ como broker de mensajes para gestionar la comunicación asíncrona entre los servicios.


## 📮 Endpoints

### Clientes

Creación de clientes: POST /clientes

Obtención de todos los clientes: GET /clientes

Obtención de cliente por ID: GET /clientes/{id}

Actualización de cliente: PATCH /clientes/{id}

Eliminación de cliente: DELETE /clientes/{id}

### Cuentas

Creación de cuentas: POST /cuentas

Obtención de todas las cuentas: GET /cuentas

Obtención de cuenta por ID: GET /cuentas/{id}

Actualización de cuenta: PATCH /cuentas/{id}

Eliminación de cuenta: DELETE /cuentas/{id}

### Movimientos

Creación de movimientos: POST /movimientos

Obtención de movimiento por ID: GET /movimientos/{id}

Obtención de movimiento por cuenta ID: GET /movimientos?accountId={accountId}

Actualización de movimiento: PATCH /movimientos/{id}

Eliminación de movimiento: DELETE /movimientos/{id}

### Reporte

Consulta de reporte por cliente y rango de fechas:

GET /reportes?customerId={customerId}&startDate={startDate}&endDate={endDate}

## 🧪 Pruebas

Se incluyen Pruebas unitarias con JUnit y Mockito en el servicio Customer, además de Pruebas de Integración en los dos servicios con el uso de TestContainers librería la cual permite:

- Arrancar de forma automática los contenedores de los servicios necesarios en un entorno aislado.

- Configurar la aplicación para que se conecte a esos contenedores efímeros.

- Garantizar que cada prueba se ejecuta en un estado inicial limpio.

- Eliminar los contenedores automáticamente al finalizar, evitando la acumulación de recursos.
## ⚠️ Manejo de Excepciones

Se ha implementado una estrategia de manejo global de excepciones con el objetivo de centralizar el tratamiento de errores, interceptando las excepciones personalizadas y colocando respuestas de error consistentes con la reducción de código try-catch repetitivo. A nivel de consumos APIs se controla:

- Valores válidos para tipos enum, como género o tipo de cuenta.

- Campos mal escritos enviados en la petición.

- Campos obligatorios.

- Campos únicos.

- Validaciones de saldo y cantidad en movimientos.
## 📊 Datos

Este proyecto utiliza Flyway para gestionar y versionar los cambios en el esquema de la base de datos de manera controlada y automatizada. Por cada servicio constan dos archivos de versionado para iniciar la creación de tablas e insertar datos de pruebas listos para usar inmediatamente después del arraque.

## ➡️ Comunicación

Se establece comunicación asíncrona en los procesos de actualizar el estado del Cliente, el cual envía un mensaje a la cola para que sea procesada por el servicio de Transaction y actualice los estados de las cuentas respectivas. También existe una cola para el mensaje en eventos de eliminación de cliente, de modo que el servicio de Transacción propague la eliminación de cuentas y movimientos del cliente eliminado.

Para comunicación síncrona se usa consumos de REST API que complementa la creación del reporte de movimientos. El servicio de Customer consulta todos los movimientos de ese cliente y dependiendo de un rango de fechas. Una vez finalizado se construye la respuesta según el requerimiento técnico.
## 📚 Documentación

Los dos servicios incorporan especificación OpenAPI para describir sus API de forma estandarizada y legible. La documentación se genera de forma automática a partir del código de la aplicación, garantizando que esté siempre actualizada y sincronizada con la lógica del negocio.

Para visualizar e interactuar con esta especificación, se ha integrado Swagger UI, para Customer-service en el puerto 8080 y para Transaction-service en el puerto 8081 con el path /swagger-ui.html

