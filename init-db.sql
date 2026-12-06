-- ============================================================
-- init-db.sql para pagoflex-microservicios
-- ============================================================
-- Este script se ejecuta AUTOMÁTICAMENTE la primera vez que
-- el contenedor MySQL de Docker arranca.
-- ============================================================

-- Crear las 3 bases de datos para los microservicios de PagoFlex
CREATE DATABASE IF NOT EXISTS pagoflex_usuarios
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

CREATE DATABASE IF NOT EXISTS pagoflex_compromisos
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

CREATE DATABASE IF NOT EXISTS pagoflex_pagos
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

-- Asignar permisos completos al usuario root desde cualquier host ('%')
GRANT ALL PRIVILEGES ON pagoflex_usuarios.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON pagoflex_compromisos.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON pagoflex_pagos.* TO 'root'@'%';

FLUSH PRIVILEGES;

-- 1. BASE DE DATOS Y TABLA USUARIOS
USE pagoflex_usuarios;

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50),
    rut VARCHAR(20),
    nombres VARCHAR(100),
    apellidos VARCHAR(100),
    correo VARCHAR(100),
    password VARCHAR(100),
    telefono VARCHAR(30),
    comuna VARCHAR(50)
);

INSERT IGNORE INTO usuarios (id, codigo, rut, nombres, apellidos, correo, password, telefono, comuna) VALUES
(1, 'UF-8137', '22.222.222-2', 'constanza', 'lopez', 'conilopez@gmail.com', 'admin123', '+56 9 0000 0000', 'Maipú'),
(2, 'UF-02', '12.476.318-5', 'Luis Alberto', 'Muñoz Tapia', 'lmunoz@correo.ejemplo', '123456', '+56 9 0000 0102', 'Puente Alto'),
(3, 'UF-03', '6.893.541-5', 'Rosa Elena', 'Contreras Díaz', 'rcontreras@correo.ejemplo', '123456', '+56 9 0000 0103', 'San Miguel'),
(4, 'UF-04', '21.045.873-5', 'Matías Ignacio', 'Soto Vergara', 'msoto@correo.ejemplo', '123456', '+56 9 0000 0104', 'La Florida'),
(5, 'UF-05', '17.562.904-1', 'Fernanda Paz', 'Godoy Lagos', 'fgodoy@correo.ejemplo', '123456', '+56 9 0000 0105', 'Ñuñoa'),
(6, 'UF-06', '10.318.265-4', 'Héctor Manuel', 'Pizarro Campos', 'hpizarro@correo.ejemplo', '123456', '+56 9 0000 0106', 'Quilicura'),
(7, 'UF-07', '19.287.430-0', 'Javiera Constanza', 'Reyes Molina', 'jreyes@correo.ejemplo', '123456', '+56 9 0000 0107', 'San Bernardo'),
(8, 'UF-08', '18.704.396-4', 'Benjamín Esteban', 'Araya Fuentes', 'baraya@correo.ejemplo', '123456', '+56 9 0000 0108', 'Estación Central'),
(9, 'AG-01', '16.248.317-K', 'Andrés Felipe', 'Lagos Meza', 'alagos@pagoflex.ejemplo', '123456', '+56 9 0000 0109', 'Santiago'),
(10, 'AG-02', '18.352.091-1', 'Daniela Sofía', 'Ortiz Bravo', 'dortiz@pagoflex.ejemplo', '123456', '+56 9 0000 0110', 'Santiago'),
(11, 'AG-03', '13.907.264-2', 'Ricardo José', 'Salinas Cáceres', 'rsalinas@pagoflex.ejemplo', '123456', '+56 9 0000 0111', 'Santiago'),
(12, 'AG-04', '17.781.435-0', 'Valentina Ignacia', 'Paredes Silva', 'vparedes@pagoflex.ejemplo', '123456', '+56 9 0000 0112', 'Santiago'),
(13, 'EJ-01', '14.521.890-3', 'Gonzalo Esteban', 'Morales Nuñez', 'gmorales@altosmaipo.ejemplo', '123456', '+56 9 0000 0113', 'Santiago'),
(14, 'EJ-02', '15.109.347-8', 'Claudia Marcela', 'Vargas Pino', 'cvargas@bosquenativo.ejemplo', '123456', '+56 9 0000 0114', 'Santiago'),
(15, 'EJ-03', '16.830.412-5', 'Patricio Andrés', 'Fuenzalida Castro', 'pfuenzalida@creditoandino.ejemplo', '123456', '+56 9 0000 0115', 'Santiago'),
(16, 'UF-01', '15.834.207-3', 'Camila Andrea', 'Rojas Peña', 'crojas@correo.ejemplo', '123456', '+56 9 0000 0101', 'Maipú'),
(17, 'UF-5574', '20.290.998-1', 'Fabian', 'Gonzalez', 'fgonzalez@correo.ejemplo', '123456', '+56 9 1111 2222', 'Maipú'),
(18, 'UF-7317', '15.739.274-3', 'Manolito', 'Gonzalez', 'mgonzalez@correo.ejemplo', '123456', '+56 9 3333 4444', 'Puente Alto'),
(19, 'UF-2000', '11.111.111-1', 'camaron', 'bbq', 'camaron@correo.ejemplo', '123456', '+56 9 5555 6666', 'San Miguel');

-- 2. BASE DE DATOS Y TABLA COMPROMISOS
USE pagoflex_compromisos;

CREATE TABLE IF NOT EXISTS compromisos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    folio VARCHAR(50),
    usuario_id BIGINT,
    empresa_id BIGINT,
    concepto VARCHAR(100),
    numero_cuota INT,
    total_cuotas INT,
    monto INT,
    fecha_vencimiento VARCHAR(50),
    estado VARCHAR(50)
);

INSERT IGNORE INTO compromisos (id, folio, usuario_id, empresa_id, concepto, numero_cuota, total_cuotas, monto, fecha_vencimiento, estado) VALUES
(1, 'CMP-001', 1, 1, 'Cuota Arriendo Octubre', 1, 12, 250000, '15-10-2026', 'PENDIENTE'),
(2, 'CMP-002', 1, 2, 'Colegio Bosque Nativo', 3, 10, 85000, '05-10-2026', 'PAGADO'),
(3, 'CMP-003', 2, 3, 'Crédito de Consumo', 2, 6, 120000, '20-10-2026', 'PENDIENTE');

-- 3. BASE DE DATOS Y TABLA PAGOS
USE pagoflex_pagos;

CREATE TABLE IF NOT EXISTS pagos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_comprobante VARCHAR(50),
    compromiso_id BIGINT,
    fecha_hora VARCHAR(50),
    monto_pagado INT,
    canal VARCHAR(50),
    medio_pago VARCHAR(50)
);

INSERT IGNORE INTO pagos (id, numero_comprobante, compromiso_id, fecha_hora, monto_pagado, canal, medio_pago) VALUES
(1, 'CPR-000454', 2, '06-10-2026 14:30', 85000, 'App Móvil', 'Tarjeta de Débito');
