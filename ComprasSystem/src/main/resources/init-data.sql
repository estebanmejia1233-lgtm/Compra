-- Script de inicialización de datos para el Sistema de Compras

-- Tabla Usuario
INSERT INTO usuario (username, password, correo, nombre_completo, activo, rol, fecha_creacion) 
VALUES 
('admin', '$2a$10$slYQmyNdGzin7olVB3n46OPST9/PgBkqquzi.Ss8MCr6S21sJVgxK', 'admin@compras.com', 'Administrador', true, 'ADMIN', NOW()),
('vendedor1', '$2a$10$slYQmyNdGzin7olVB3n46OPST9/PgBkqquzi.Ss8MCr6S21sJVgxK', 'vendedor1@compras.com', 'Vendedor Uno', true, 'USER', NOW()),
('vendedor2', '$2a$10$slYQmyNdGzin7olVB3n46OPST9/PgBkqquzi.Ss8MCr6S21sJVgxK', 'vendedor2@compras.com', 'Vendedor Dos', true, 'USER', NOW());

-- Tabla Cliente
INSERT INTO cliente (nombre, apellido, correo, fecha_registro, activo)
VALUES
('Juan', 'Pérez', 'juan.perez@email.com', NOW(), true),
('María', 'García', 'maria.garcia@email.com', NOW(), true),
('Carlos', 'López', 'carlos.lopez@email.com', NOW(), true),
('Ana', 'Martínez', 'ana.martinez@email.com', NOW(), true),
('Roberto', 'Sánchez', 'roberto.sanchez@email.com', NOW(), true);

-- Tabla Producto
INSERT INTO producto (nombre, descripcion, valor_unitario, stock, activo)
VALUES
('Laptop Dell 15"', 'Laptop Dell Inspiron 15, Procesador Intel i7, 8GB RAM, 256GB SSD', 2500000, 15, true),
('Mouse Logitech', 'Mouse inalámbrico Logitech MX Master 3', 350000, 50, true),
('Teclado Mecánico RGB', 'Teclado mecánico RGB Corsair K70', 850000, 20, true),
('Monitor LG 27"', 'Monitor LG 27 pulgadas 144Hz para gaming', 1200000, 8, true),
('Auriculares Gamer', 'Auriculares inalámbricos SteelSeries Arctis Pro', 600000, 25, true),
('SSD 1TB', 'Disco sólido interno Samsung 970 EVO 1TB', 400000, 30, true),
('Memoria RAM 16GB', 'Memoria RAM DDR4 16GB Corsair Vengeance', 350000, 40, true),
('Webcam HD', 'Cámara web Logitech C920 Pro HD', 200000, 35, true),
('Hub USB 3.0', 'Concentrador USB 3.0 de 7 puertos Belkin', 150000, 50, true),
('Cable HDMI 2.1', 'Cable HDMI 2.1 de 2 metros', 80000, 100, true);

-- Tabla Encabezado (Facturas de ejemplo)
INSERT INTO encabezado (id_cliente, fecha, subtotal, descuento_total, iva, total, estado)
VALUES
(1, NOW(), 2500000, 0, 475000, 2975000, 'PROCESADO'),
(2, NOW(), 1400000, 100000, 247000, 1547000, 'PROCESADO'),
(3, NOW(), 3500000, 350000, 598000, 3748000, 'PROCESADO');

-- Tabla DetalleEncabezado
INSERT INTO detalle_encabezado (id_encabezado, id_producto, cantidad, valor, descuento)
VALUES
(1, 1, 1, 2500000, 0),
(2, 2, 2, 700000, 0),
(2, 3, 1, 850000, 0),
(2, 8, 1, 200000, 100000),
(3, 1, 1, 2500000, 0),
(3, 6, 1, 400000, 0),
(3, 7, 2, 700000, 0);

-- Nota: Las contraseñas hasheadas anteriores corresponden a: "password123"
-- Usuario: admin | Contraseña: password123
-- Usuario: vendedor1 | Contraseña: password123
-- Usuario: vendedor2 | Contraseña: password123
