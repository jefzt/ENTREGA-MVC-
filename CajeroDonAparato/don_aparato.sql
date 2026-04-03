-- Crear base de datos
CREATE DATABASE IF NOT EXISTS don_aparato;
USE don_aparato;

-- Tabla de clientes
CREATE TABLE clientes (
    documento VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    edad INT,
    telefono VARCHAR(20),
    tipo VARCHAR(1) CHECK (tipo IN ('A', 'B', 'C', ''))
);

-- Tabla de productos
CREATE TABLE productos (
    codigo VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    valor_unitario DECIMAL(10, 2) NOT NULL
);

-- Tabla de compras
CREATE TABLE compras (
    id_compra INT AUTO_INCREMENT PRIMARY KEY,
    documento_cliente VARCHAR(20) NOT NULL,
    codigo_producto VARCHAR(20) NOT NULL,
    cantidad INT NOT NULL,
    total DECIMAL(10, 2) NOT NULL,
    descuento_aplicado DECIMAL(10, 2) NOT NULL,
    total_final DECIMAL(10, 2) NOT NULL,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (documento_cliente) REFERENCES clientes(documento),
    FOREIGN KEY (codigo_producto) REFERENCES productos(codigo)
);