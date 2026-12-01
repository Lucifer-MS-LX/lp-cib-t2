CREATE DATABASE IF NOT EXISTS dbBembos
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE dbBembos;

CREATE TABLE IF NOT EXISTS sucursal (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    region VARCHAR(60) NOT NULL,
    provincia VARCHAR(60) NOT NULL,
    distrito VARCHAR(60) NOT NULL,
    direccion VARCHAR(150) NOT NULL,
    fecha_registro DATE NOT NULL,
    gerente VARCHAR(100) NOT NULL,
    dni_gerente CHAR(8) NOT NULL,
    estado BOOLEAN NOT NULL
);

INSERT INTO sucursal (
    nombre,
    region,
    provincia,
    distrito,
    direccion,
    fecha_registro,
    gerente,
    dni_gerente,
    estado
) VALUES
(
    'Bembos Miraflores Benavides',
    'Lima',
    'Lima',
    'Miraflores',
    'Av. Alfredo Benavides 1821',
    CURDATE(),
    'Carlos Mendoza Paredes',
    '45891234',
    TRUE
),
(
    'Bembos Real Plaza Salaverry',
    'Lima',
    'Lima',
    'Jesus Maria',
    'Av. Felipe Salaverry 2370',
    CURDATE(),
    'Lucia Fernandez Rojas',
    '07451289',
    TRUE
),
(
    'Bembos Arequipa Mall Aventura',
    'Arequipa',
    'Arequipa',
    'Paucarpata',
    'Av. Porongoche 500',
    CURDATE(),
    'Jorge Luis Quispe Mamani',
    '72104568',
    FALSE
);

SELECT * FROM sucursal;
