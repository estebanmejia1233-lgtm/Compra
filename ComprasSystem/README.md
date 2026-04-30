# Sistema de Gestión de Compras con Facturación

Un sistema completo de e-commerce con gestión de stock y facturación integrada, desarrollado con **Spring Boot** y **PostgreSQL**.

## 🎯 Características Principales

### 1. Gestión de Productos
- CRUD completo de productos
- Control de stock automático
- Validación de disponibilidad

### 2. Gestión de Clientes
- Registro y administración de clientes
- Validación de correo único
- Historial de compras

### 3. Sistema de Compras
- Creación de órdenes de compra
- Agregación de productos con cantidades
- Descuentos por ítem o porcentaje
- Cálculo automático de totales con IVA (19%)

### 4. Facturación
- Generación de encabezados de factura
- Detalles de cada producto comprado
- Cálculos automáticos:
  - Subtotal
  - Descuentos totales
  - IVA (19%)
  - Total a pagar

### 5. Seguridad
- Autenticación con JWT
- Validación de sesión
- Roles de usuario (USER, ADMIN)

## 📋 Arquitectura

```
ComprasSystem/
├── src/main/java/com/universidad/compras/
│   ├── model/              # Entidades JPA
│   ├── repository/         # Repositorios Spring Data JPA
│   ├── service/            # Lógica de negocio
│   ├── controller/         # Controladores REST
│   ├── dto/                # Data Transfer Objects
│   └── ComprasSystemApplication.java
├── src/main/resources/
│   ├── application.properties
│   └── static/
└── pom.xml
```

## 🗄️ Modelo de Datos

### Entidades Principales

#### Cliente
- `id` (PK)
- `nombre` 
- `apellido`
- `correo` (UNIQUE)
- `fecha_registro`
- `activo`

#### Producto
- `id` (PK)
- `nombre`
- `descripción`
- `valor_unitario`
- `stock`
- `activo`

#### Encabezado (Factura)
- `id` (PK)
- `id_cliente` (FK)
- `fecha`
- `subtotal`
- `descuento_total`
- `iva`
- `total`
- `estado` (PENDIENTE, PROCESADO, CANCELADO)

#### DetalleEncabezado
- `id` (PK)
- `id_encabezado` (FK)
- `id_producto` (FK)
- `cantidad`
- `valor`
- `descuento`

#### Usuario
- `id` (PK)
- `username` (UNIQUE)
- `password`
- `correo` (UNIQUE)
- `nombre_completo`
- `rol` (USER, ADMIN)
- `activo`
- `fecha_creacion`

## 🚀 Instalación

### Requisitos
- Java 17+
- Maven 3.6+
- PostgreSQL 12+

### Pasos

1. **Clonar el repositorio**
```bash
cd ComprasSystem
```

2. **Configurar la base de datos**

Crear la base de datos en PostgreSQL:
```sql
CREATE DATABASE compras_db;
```

3. **Actualizar `application.properties`**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/compras_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

4. **Instalar dependencias y compilar**
```bash
mvn clean install
```

5. **Ejecutar la aplicación**
```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080/api`

## 📡 API REST Endpoints

### Autenticación
- `POST /api/auth/login` - Iniciar sesión
- `POST /api/auth/registro` - Registrar nuevo usuario

### Productos
- `GET /api/productos` - Obtener todos los productos
- `GET /api/productos/{id}` - Obtener producto por ID
- `POST /api/productos` - Crear nuevo producto
- `PUT /api/productos/{id}` - Actualizar producto
- `DELETE /api/productos/{id}` - Eliminar producto

### Clientes
- `GET /api/clientes` - Obtener todos los clientes
- `GET /api/clientes/{id}` - Obtener cliente por ID
- `POST /api/clientes` - Crear nuevo cliente
- `PUT /api/clientes/{id}` - Actualizar cliente
- `DELETE /api/clientes/{id}` - Eliminar cliente

### Compras
- `POST /api/compras/crear` - Crear nueva compra
- `POST /api/compras/{id}/agregar-producto` - Agregar producto a compra
- `DELETE /api/compras/{id}/producto/{idDetalle}` - Eliminar producto de compra
- `POST /api/compras/{id}/procesar` - Procesar/confirmar compra
- `GET /api/compras/{id}` - Obtener compra por ID
- `GET /api/compras/cliente/{idCliente}` - Obtener compras de un cliente
- `POST /api/compras/{id}/cancelar` - Cancelar compra

## 💡 Lógica de Negocio Implementada

### 1. Gestión de Stock
```
Cuando se agrega un producto a una compra:
1. Validar stock disponible
2. Descontar cantidad del stock
3. Guardar el registro en base de datos

Cuando se elimina un producto:
1. Restaurar cantidad al stock
2. Eliminar el registro del detalle
```

### 2. Cálculo de Totales
```
Subtotal = Σ(cantidad * valor_unitario)
Descuento Total = Σ(descuentos aplicados)
Base Imponible = Subtotal - Descuento Total
IVA = Base Imponible * 0.19
Total = Base Imponible + IVA
```

### 3. Estados de Compra
- **PENDIENTE**: Compra en edición
- **PROCESADO**: Compra confirmada y facturada
- **CANCELADO**: Compra cancelada (stock restaurado)

## 🔐 Seguridad

### JWT (JSON Web Tokens)
- Token generado al login
- Incluir en header: `Authorization: Bearer {token}`
- Expira después de 24 horas

### Validaciones
- Correo único para clientes y usuarios
- Contraseña encriptada con BCrypt
- Stock no puede ser negativo
- Cantidad mínima en compras: 1

## 📦 Dependencias Principales

```xml
- Spring Boot 3.1.5
- Spring Data JPA
- Spring Security
- PostgreSQL Driver
- JWT (JJWT)
- Lombok
- Validation API
```

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|----------|
| Java | 17 | Lenguaje de programación |
| Spring Boot | 3.1.5 | Framework web |
| PostgreSQL | 12+ | Base de datos |
| JPA/Hibernate | - | ORM |
| JWT | 0.12.3 | Autenticación |
| Lombok | 1.18.x | Generación de código |
| Maven | 3.6+ | Gestor de dependencias |

## 📝 Ejemplos de Uso

### Crear Cliente
```bash
POST /api/clientes
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "correo": "juan@example.com"
}
```

### Crear Producto
```bash
POST /api/productos
{
  "nombre": "Laptop",
  "descripcion": "Laptop 15 pulgadas",
  "valorUnitario": 2500000,
  "stock": 10
}
```

### Crear Compra
```bash
POST /api/compras/crear
{
  "idCliente": 1
}
```

### Agregar Producto a Compra
```bash
POST /api/compras/1/agregar-producto
{
  "idProducto": 1,
  "cantidad": 2,
  "descuentoPorcentaje": 5
}
```

## 📊 Diagrama de Base de Datos

```
Cliente
  ↓
  ├─→ Encabezado
       ├─→ DetalleEncabezado
       └─→ Producto

Usuario (Autenticación)
```

## ✅ Validaciones Implementadas

- ✓ Stock no puede ser negativo
- ✓ Correo debe ser único
- ✓ Usuario debe tener contraseña
- ✓ Cantidad mínima: 1
- ✓ Valor unitario debe ser positivo
- ✓ Token JWT válido para operaciones
- ✓ Cliente debe existir para crear compra

## 🐛 Manejo de Errores

Todos los errores retornan JSON estructurado:
```json
{
  "mensaje": "Descripción del error",
  "codigo": 400,
  "timestamp": "2024-01-01T12:00:00"
}
```

## 📈 Próximas Mejoras

- [ ] Implementar reportes de ventas
- [ ] Sistema de devoluciones
- [ ] Promociones y cupones
- [ ] Integración con pasarelas de pago
- [ ] Notificaciones por email
- [ ] Dashboard administrativo
- [ ] Auditoría de cambios

## 👨‍💻 Autor

Desarrollado como proyecto universitario de gestión de compras y facturación.

## 📄 Licencia

MIT License

---

**Nota**: Este proyecto es un avance educativo para validar conceptos de arquitectura Full Stack, gestión de stock y facturación electrónica.
