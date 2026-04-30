# 🛠️ COMANDOS Y REFERENCIAS ÚTILES

## 📦 Comandos Maven

### Compilación y Ejecución
```bash
# Compilar el proyecto
mvn clean compile

# Compilar e instalar dependencias
mvn clean install

# Compilar saltando tests
mvn clean install -DskipTests

# Ejecutar la aplicación
mvn spring-boot:run

# Ejecutar con propiedades personalizadas
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=9090"

# Empaquetar como JAR
mvn clean package

# Empaquetar y ejecutar JAR
java -jar target/compras-system-1.0.0-SNAPSHOT.jar
```

### Testing
```bash
# Ejecutar todos los tests
mvn test

# Ejecutar un test específico
mvn test -Dtest=ClienteServiceTest

# Ejecutar tests de un paquete
mvn test -Dtest=com.universidad.compras.service.*Test
```

### Dependencias
```bash
# Ver árbol de dependencias
mvn dependency:tree

# Ver dependencias no resueltas
mvn dependency:analyze

# Actualizar dependencias
mvn versions:display-dependency-updates
```

---

## 🗄️ Comandos PostgreSQL

### Crear Base de Datos
```sql
-- Conectar a PostgreSQL
psql -U postgres

-- Crear base de datos
CREATE DATABASE compras_db;

-- Conectar a la BD
\c compras_db

-- Ver tablas
\dt

-- Ver estructura de tabla
\d cliente

-- Ejecutar script SQL
\i src/main/resources/init-data.sql

-- Salir
\q
```

### Consultas Útiles
```sql
-- Ver todas las tablas
SELECT * FROM information_schema.tables WHERE table_schema = 'public';

-- Contar registros
SELECT COUNT(*) FROM cliente;

-- Ver compras con detalles
SELECT e.id, c.nombre, e.total, e.estado 
FROM encabezado e
JOIN cliente c ON e.id_cliente = c.id
ORDER BY e.fecha DESC;

-- Stock bajo
SELECT nombre, stock FROM producto WHERE stock < 10;

-- Facturación por cliente
SELECT c.nombre, SUM(e.total) AS total_gastado
FROM cliente c
JOIN encabezado e ON c.id = e.id_cliente
GROUP BY c.id, c.nombre
ORDER BY total_gastado DESC;
```

---

## 🔍 Debugging con VS Code

### Launch Configuration (`.vscode/launch.json`)
```json
{
  "version": "0.2.0",
  "configurations": [
    {
      "type": "java",
      "name": "ComprasSystemApplication",
      "request": "launch",
      "mainClass": "com.universidad.compras.ComprasSystemApplication",
      "projectName": "compras-system",
      "cwd": "${workspaceFolder}",
      "console": "integratedTerminal",
      "env": {
        "SPRING_PROFILES_ACTIVE": "dev"
      }
    }
  ]
}
```

### Tasks (`.vscode/tasks.json`)
```json
{
  "version": "2.0.0",
  "tasks": [
    {
      "label": "Build with Maven",
      "type": "shell",
      "command": "mvn",
      "args": ["clean", "install", "-DskipTests"],
      "group": {
        "kind": "build",
        "isDefault": true
      },
      "problemMatcher": ["$tsc"]
    },
    {
      "label": "Run Spring Boot",
      "type": "shell",
      "command": "mvn",
      "args": ["spring-boot:run"],
      "isBackground": true,
      "problemMatcher": {
        "pattern": {
          "regexp": "^.*Error.*$",
          "file": 1,
          "location": 2,
          "message": 3
        },
        "background": {
          "activeOnStart": true,
          "beginsPattern": "^.*Starting ComprasSystemApplication.*",
          "endsPattern": "^.*Started ComprasSystemApplication.*"
        }
      }
    }
  ]
}
```

---

## 📡 Pruebas con cURL

### Crear Cliente
```bash
curl -X POST http://localhost:8080/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "correo": "juan@example.com"
  }'
```

### Crear Producto
```bash
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop",
    "descripcion": "Laptop de 15 pulgadas",
    "valorUnitario": 2500000,
    "stock": 10
  }'
```

### Crear Compra
```bash
curl -X POST "http://localhost:8080/api/compras/crear?idCliente=1" \
  -H "Content-Type: application/json"
```

### Agregar Producto a Compra
```bash
curl -X POST "http://localhost:8080/api/compras/1/agregar-producto?idProducto=1&cantidad=2&descuentoPorcentaje=5" \
  -H "Content-Type: application/json"
```

### Obtener Compra
```bash
curl -X GET http://localhost:8080/api/compras/1
```

### Procesar Compra
```bash
curl -X POST http://localhost:8080/api/compras/1/procesar
```

---

## 🔧 Configuración de Propiedades

### `application.properties` - Configuraciones Principales

```properties
# Puerto del servidor
server.port=8080

# Contexto de la aplicación
server.servlet.context-path=/api

# Base de datos
spring.datasource.url=jdbc:postgresql://localhost:5432/compras_db
spring.datasource.username=postgres
spring.datasource.password=password
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true

# Logging
logging.level.root=INFO
logging.level.com.universidad.compras=DEBUG

# JWT
jwt.secret=mi-clave-super-secreta-para-jwt
jwt.expiration=86400000

# CORS
spring.web.cors.allowed-origins=http://localhost:3000,http://localhost:5173
spring.web.cors.allowed-methods=GET,POST,PUT,DELETE,OPTIONS
```

---

## 📝 Estructura de Respuestas API

### Éxito (201 Created)
```json
{
  "id": 1,
  "nombre": "Juan",
  "apellido": "Pérez",
  "correo": "juan@example.com",
  "fecha": "2024-01-01T10:30:00",
  "activo": true
}
```

### Éxito - Listado (200 OK)
```json
[
  {
    "id": 1,
    "nombre": "Juan",
    "apellido": "Pérez",
    "correo": "juan@example.com"
  },
  {
    "id": 2,
    "nombre": "María",
    "apellido": "García",
    "correo": "maria@example.com"
  }
]
```

### Error (400 Bad Request)
```json
{
  "error": "Stock insuficiente. Disponible: 5",
  "timestamp": "2024-01-01T10:30:00",
  "status": 400
}
```

### Error - No Encontrado (404 Not Found)
```json
{
  "error": "Cliente no encontrado",
  "timestamp": "2024-01-01T10:30:00",
  "status": 404
}
```

---

## 🔐 Variables de Entorno

Crear archivo `.env`:
```bash
# Base de datos
DB_URL=jdbc:postgresql://localhost:5432/compras_db
DB_USER=postgres
DB_PASSWORD=password

# JWT
JWT_SECRET=mi-clave-super-secreta-muy-larga-1234567890
JWT_EXPIRATION=86400000

# Aplicación
APP_PORT=8080
APP_ENV=development

# CORS
FRONTEND_URL=http://localhost:3000
FRONTEND_VITE_URL=http://localhost:5173
```

---

## 📚 Estructura de Solicitud - Crear Compra Completa

```bash
# Paso 1: Crear cliente
curl -X POST http://localhost:8080/api/clientes \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Juan", "apellido": "Pérez", "correo": "juan@email.com"}'
# Respuesta: { "id": 1, ... }

# Paso 2: Crear productos
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Laptop", "valorUnitario": 2500000, "stock": 10}'
# Respuesta: { "id": 1, ... }

curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Mouse", "valorUnitario": 350000, "stock": 50}'
# Respuesta: { "id": 2, ... }

# Paso 3: Crear compra (encabezado)
curl -X POST "http://localhost:8080/api/compras/crear?idCliente=1"
# Respuesta: { "id": 1, "estado": "PENDIENTE", ... }

# Paso 4: Agregar productos
curl -X POST "http://localhost:8080/api/compras/1/agregar-producto?idProducto=1&cantidad=1&descuentoPorcentaje=0"
# Respuesta: actualizado con detalles

curl -X POST "http://localhost:8080/api/compras/1/agregar-producto?idProducto=2&cantidad=2&descuentoPorcentaje=5"
# Respuesta: actualizado con nuevos detalles

# Paso 5: Procesar compra
curl -X POST "http://localhost:8080/api/compras/1/procesar"
# Respuesta: Compra con estado "PROCESADO" y totales calculados

# Paso 6: Ver factura
curl -X GET "http://localhost:8080/api/compras/1"
# Respuesta: Factura completa con detalles
```

---

## 🚀 Ciclo de Desarrollo

```bash
# 1. Hacer cambios en el código
# 2. Guardar archivos (DevTools recarga automáticamente)
# 3. Ver cambios en:
#    - Backend: localhost:8080/api/...
#    - Logs: consola de Maven

# Para cambios en base de datos:
mvn spring-boot:run

# Para ver errores de compilación:
mvn clean compile

# Para ejecutar tests después de cambios:
mvn test
```

---

## 📊 Monitoreo de Aplicación

### Logs en Tiempo Real
```bash
# Ver todos los logs
mvn spring-boot:run 2>&1 | tee app.log

# Filtrar por nivel
tail -f app.log | grep ERROR

# Ver últimas líneas
tail -100 app.log
```

### Health Check
```bash
curl http://localhost:8080/actuator/health
```

---

## 💾 Backup y Restauración BD

```bash
# Backup completo
pg_dump -U postgres compras_db > backup_compras.sql

# Restaurar desde backup
psql -U postgres compras_db < backup_compras.sql

# Backup comprimido
pg_dump -U postgres compras_db | gzip > backup_compras.sql.gz

# Restaurar desde comprimido
gunzip -c backup_compras.sql.gz | psql -U postgres compras_db
```

---

## 🎯 Checklist Pre-Producción

- [ ] Tests pasen: `mvn test`
- [ ] No hay warnings: `mvn clean compile`
- [ ] Base de datos inicializada
- [ ] Variables de entorno configuradas
- [ ] Logs configurados correctamente
- [ ] CORS configurado para dominio
- [ ] JWT secret actualizado
- [ ] Passwords encriptados con BCrypt
- [ ] Backup de BD realizado
- [ ] Documentation actualizada

---

**¡Listo para desarrollar!** 🎉
