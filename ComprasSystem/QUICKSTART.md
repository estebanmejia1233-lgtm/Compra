# ⚡ GUÍA RÁPIDA DE INICIO

## 🎯 Objetivo
Sistema de gestión de compras con facturación automática, control de stock y autenticación.

---

## 📂 ¿Dónde está el proyecto?

```
c:\Users\castr\Desktop\Tacos (4)\ComprasSystem\
```

---

## ⚙️ Configuración Inicial (5 minutos)

### 1️⃣ Crear Base de Datos
```bash
# Abre PostgreSQL (pgAdmin o psql)
CREATE DATABASE compras_db;
```

### 2️⃣ Actualizar `application.properties`
Ruta: `src/main/resources/application.properties`

```properties
# Cambiar estas líneas según tu PostgreSQL:
spring.datasource.url=jdbc:postgresql://localhost:5432/compras_db
spring.datasource.username=postgres  # Tu usuario
spring.datasource.password=password  # Tu contraseña
```

### 3️⃣ Ejecutar la Aplicación
```bash
cd c:\Users\castr\Desktop\Tacos (4)\ComprasSystem
mvn clean install
mvn spring-boot:run
```

✅ El backend está listo en: `http://localhost:8080/api`

---

## 🧪 Probar la API (1 minuto)

### Opción 1: Thunder Client (VS Code)
1. Instalar extensión "Thunder Client"
2. Crear nueva solicitud
3. GET: `http://localhost:8080/api/productos`

### Opción 2: cURL
```bash
# Ver todos los productos
curl http://localhost:8080/api/productos

# Crear producto
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Laptop","valorUnitario":2500000,"stock":10}'
```

---

## 📊 Estructura Principal

```
Backend (Spring Boot)
├── Entidades ✅
│   ├── Cliente
│   ├── Producto
│   ├── Encabezado (Factura)
│   ├── DetalleEncabezado
│   └── Usuario
├── Repositorios ✅
├── Servicios ✅
├── Controladores ✅
└── DTOs ✅

Base de Datos ✅
└── PostgreSQL (5 tablas)

Frontend ⏳
└── React + Tailwind (próximo paso)
```

---

## 🎮 Casos de Uso

### Caso 1: Crear Cliente
```bash
POST http://localhost:8080/api/clientes
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "correo": "juan@email.com"
}
```

### Caso 2: Crear Producto
```bash
POST http://localhost:8080/api/productos
{
  "nombre": "Laptop Dell",
  "descripcion": "15 pulgadas",
  "valorUnitario": 2500000,
  "stock": 10
}
```

### Caso 3: Realizar Compra (3 pasos)

**Paso 1: Crear compra**
```bash
POST http://localhost:8080/api/compras/crear?idCliente=1
```

**Paso 2: Agregar productos**
```bash
POST http://localhost:8080/api/compras/1/agregar-producto?idProducto=1&cantidad=2&descuentoPorcentaje=5
```

**Paso 3: Procesar compra**
```bash
POST http://localhost:8080/api/compras/1/procesar
```

**Ver factura generada:**
```bash
GET http://localhost:8080/api/compras/1
```

---

## 🧮 Cálculos Automáticos

La API calcula automáticamente:

| Concepto | Fórmula |
|----------|---------|
| **Subtotal** | Σ(Cantidad × Valor Unitario) |
| **Descuentos** | Σ(Descuentos aplicados) |
| **Base Imponible** | Subtotal - Descuentos |
| **IVA (19%)** | Base Imponible × 0.19 |
| **TOTAL** | Base Imponible + IVA |

---

## ✅ Features Implementados

- ✅ CRUD Clientes
- ✅ CRUD Productos
- ✅ Gestión de Stock (automática)
- ✅ Sistema de Compras
- ✅ Generación de Facturas
- ✅ Cálculo de Totales + IVA
- ✅ Descuentos por Item
- ✅ Validaciones
- ✅ Transacciones
- ✅ Logging
- ✅ CORS configurado

---

## 📚 Documentación Disponible

```
📄 README.md           → Documentación completa
📄 RESUMEN_EJECUTIVO.md → Resumen del proyecto
📄 ARCHITECTURE.md      → Arquitectura técnica
📄 FRONTEND_GUIDE.md    → Guía para React
📄 COMANDOS_UTILES.md   → Comandos y referencias
📄 QUICKSTART.md        → Este archivo
```

---

## 🚀 Próximo Paso: Frontend React

Cuando estés listo, crea el frontend:

```bash
# Crear proyecto React
npm create vite@latest compras-frontend -- --template react-ts
cd compras-frontend

# Instalar dependencias
npm install axios react-router-dom

# Instalar Tailwind
npm install -D tailwindcss postcss autoprefixer
npx tailwindcss init -p

# Ejecutar
npm run dev
```

Ver: `FRONTEND_GUIDE.md` para detalles

---

## 🆘 Troubleshooting

### Error: "Connection to localhost:5432 refused"
```bash
# Verificar que PostgreSQL está corriendo
# Windows: Services → PostgreSQL
# Linux: sudo service postgresql status
# macOS: brew services list
```

### Error: "Schema 'public' does not exist"
```bash
# Recrear la base de datos
DROP DATABASE compras_db;
CREATE DATABASE compras_db;
```

### Error: "Port 8080 already in use"
```bash
# Cambiar puerto en application.properties:
server.port=9090
```

---

## 📱 Extensiones VS Code Instaladas

✅ Extension Pack for Java
✅ Spring Boot Dashboard
✅ Tailwind CSS IntelliSense
✅ ESLint
✅ Prettier
✅ GitLens
✅ Dev Containers

---

## 🎓 Aprendizajes Clave

1. **JPA/Hibernate**: Mapeo objeto-relacional
2. **Spring Data**: Repositorios automáticos
3. **Transacciones**: Atomicidad en operaciones
4. **REST API**: Endpoints HTTP bien diseñados
5. **DTOs**: Separación datos interno/externo
6. **Validaciones**: En modelo y entrada
7. **Stock Management**: Lógica de negocio compleja
8. **Facturas**: Cálculos automáticos precisos

---

## 💡 Tips Profesionales

- ✅ Siempre validar stock antes de restar
- ✅ Usar @Transactional para operaciones críticas
- ✅ Logging de operaciones importantes
- ✅ DTOs para API segura
- ✅ Encapsular lógica en servicios
- ✅ Tests desde el inicio
- ✅ Versionado de API (v1, v2, etc)
- ✅ Documentación de endpoints

---

## 🎯 Checklist

- [ ] BD creada: `compras_db`
- [ ] PostgreSQL corriendo
- [ ] `application.properties` actualizado
- [ ] `mvn clean install` sin errores
- [ ] `mvn spring-boot:run` exitoso
- [ ] Endpoints respondiendo en `http://localhost:8080/api`
- [ ] Datos iniciales cargados (opcional)
- [ ] Ready para desarrollo frontend

---

## 📞 Resumen Rápido

| Recurso | URL |
|---------|-----|
| Backend | `http://localhost:8080/api` |
| Frontend (próximo) | `http://localhost:5173` |
| Base de Datos | PostgreSQL localhost:5432 |
| Documentación | Ver carpeta raíz (*.md) |

---

**¡Proyecto listo para trabajar!** 🚀

Próximo paso: Crear frontend React o pruebas adicionales.

Para más detalles, consulta los archivos `.md` en la carpeta raíz.
