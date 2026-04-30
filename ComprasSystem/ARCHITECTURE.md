ComprasSystem/
│
├── src/
│   ├── main/
│   │   ├── java/com/universidad/compras/
│   │   │   ├── ComprasSystemApplication.java          # Clase principal de Spring Boot
│   │   │   │
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java                # Configuración de seguridad y CORS
│   │   │   │
│   │   │   ├── model/                                 # Entidades JPA
│   │   │   │   ├── Cliente.java
│   │   │   │   ├── Producto.java
│   │   │   │   ├── Encabezado.java
│   │   │   │   ├── DetalleEncabezado.java
│   │   │   │   └── Usuario.java
│   │   │   │
│   │   │   ├── repository/                            # Spring Data JPA Repositories
│   │   │   │   ├── ClienteRepository.java
│   │   │   │   ├── ProductoRepository.java
│   │   │   │   ├── EncabezadoRepository.java
│   │   │   │   ├── DetalleEncabezadoRepository.java
│   │   │   │   └── UsuarioRepository.java
│   │   │   │
│   │   │   ├── service/                               # Lógica de negocio
│   │   │   │   ├── CompraService.java                 # Servicio principal de compras
│   │   │   │   ├── ProductoService.java               # Gestión de productos
│   │   │   │   └── ClienteService.java                # Gestión de clientes
│   │   │   │
│   │   │   ├── controller/                            # Controladores REST
│   │   │   │   ├── CompraController.java              # Endpoints de compras
│   │   │   │   ├── ProductoController.java            # Endpoints de productos
│   │   │   │   └── ClienteController.java             # Endpoints de clientes
│   │   │   │
│   │   │   └── dto/                                   # Data Transfer Objects
│   │   │       ├── CompraRequestDTO.java
│   │   │       ├── CompraResponseDTO.java
│   │   │       ├── ClienteDTO.java
│   │   │       ├── ProductoDTO.java
│   │   │       ├── AuthRequestDTO.java
│   │   │       └── AuthResponseDTO.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties                 # Configuración de la aplicación
│   │       └── init-data.sql                          # Script de datos iniciales
│   │
│   └── test/                                          # Pruebas unitarias
│       └── java/com/universidad/compras/
│
├── pom.xml                                            # Configuración de Maven
├── .gitignore                                         # Archivos a ignorar en Git
├── README.md                                          # Documentación del proyecto
└── .mvn/wrapper/                                      # Maven Wrapper


═══════════════════════════════════════════════════════════════════════════════

DESCRIPCIÓN DE CAPAS:

1. CONTROLLERS (Capa de Presentación)
   └─ Endpoints REST que reciben solicitudes HTTP
   └─ Convierten DTOs a entidades y viceversa
   └─ Manejo de excepciones y respuestas HTTP

2. SERVICES (Capa de Lógica de Negocio)
   └─ Implementan la lógica principal del sistema
   └─ Gestión de stock automática
   └─ Cálculo de totales y descuentos
   └─ Manejo de transacciones

3. REPOSITORIES (Capa de Acceso a Datos)
   └─ Interfieren con la base de datos
   └─ Métodos de consulta personalizados
   └─ Operaciones CRUD

4. MODELS (Capa de Datos)
   └─ Entidades JPA mapeadas a tablas
   └─ Validaciones de datos
   └─ Métodos de negocio en entidades

5. DTOs (Objetos de Transferencia)
   └─ Estructuras de datos para API REST
   └─ Separación entre modelo interno y externo
   └─ Validaciones de entrada


═══════════════════════════════════════════════════════════════════════════════

FLUJO DE COMPRA:

1. Cliente solicita crear compra
   └─ POST /api/compras/crear?idCliente=1

2. Sistema crea Encabezado
   └─ Estado: PENDIENTE
   └─ Sin detalles

3. Cliente agrega productos
   └─ POST /api/compras/1/agregar-producto
   └─ Sistema valida stock
   └─ Descuenta del stock
   └─ Crea DetalleEncabezado

4. Cliente pueden eliminar productos
   └─ DELETE /api/compras/1/producto/detailId
   └─ Sistema restaura stock

5. Cliente procesa compra
   └─ POST /api/compras/1/procesar
   └─ Sistema calcula totales
   └─ Estado: PROCESADO

6. Sistema genera factura
   └─ ID, Cliente, Fecha, Detalles
   └─ Subtotal, Descuentos, IVA, Total


═══════════════════════════════════════════════════════════════════════════════

CÁLCULOS AUTOMÁTICOS:

Subtotal = Σ(Cantidad_i × Valor_Unitario_i)

Descuento Total = Σ(Descuento_i)

Base Imponible = Subtotal - Descuento Total

IVA (19%) = Base Imponible × 0.19

TOTAL = Base Imponible + IVA


═══════════════════════════════════════════════════════════════════════════════

TECNOLOGÍAS UTILIZADAS:

Frontend:
├─ React 18 (con Tailwind CSS)
├─ Axios para peticiones HTTP
└─ TypeScript

Backend:
├─ Java 17
├─ Spring Boot 3.1.5
├─ Spring Data JPA
├─ Spring Security
├─ Hibernate
└─ JWT para autenticación

Base de Datos:
├─ PostgreSQL
├─ Dialecto SQL PostgreSQL
└─ DDL automático con Hibernate

Herramientas:
├─ Maven
├─ Lombok
├─ VS Code
└─ Git

═══════════════════════════════════════════════════════════════════════════════
