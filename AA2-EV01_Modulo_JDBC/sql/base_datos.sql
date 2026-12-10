-- Script de creacion de la base de datos y tabla del modulo de productos
-- Evidencia GA7-220501096-AA2-EV01
-- Aprendiz: Yomaira Pardo - Ficha: 3336198

-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS bd_inventario;
USE bd_inventario;

-- Tabla de productos
CREATE TABLE IF NOT EXISTS productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    precio DECIMAL(10,2) NOT NULL,
    cantidad INT NOT NULL
);

-- Datos de prueba
INSERT INTO productos (nombre, descripcion, precio, cantidad) VALUES
('Teclado mecanico', 'Teclado USB RGB', 150000.00, 10),
('Mouse inalambrico', 'Mouse bluetooth', 65000.00, 20),
('Monitor 24"', 'Monitor LED Full HD', 750000.00, 5);
