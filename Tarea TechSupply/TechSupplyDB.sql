-- CREACIÓN DE BASE DE DATOS

CREATE DATABASE TechSupply;
USE TechSupply;

-- TABLA SUCURSALES

CREATE TABLE sucursal (
    id_sucursal INT PRIMARY KEY AUTO_INCREMENT,
    codigo VARCHAR(10) UNIQUE NOT NULL,
    ubicacion VARCHAR(150) NOT NULL
);

-- TABLA EMPLEADOS

CREATE TABLE empleado (
    id_empleado INT PRIMARY KEY AUTO_INCREMENT,
    identificacion VARCHAR(20) UNIQUE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    cargo VARCHAR(50) NOT NULL,
    id_sucursal INT,
    FOREIGN KEY (id_sucursal) REFERENCES sucursal(id_sucursal)
);

-- TABLA PROVEEDORES

CREATE TABLE proveedor (
    id_proveedor INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(150),
    contacto_principal VARCHAR(100)
);

-- TABLA PRODUCTOS

CREATE TABLE producto (
    id_producto INT PRIMARY KEY AUTO_INCREMENT,
    codigo VARCHAR(20) UNIQUE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    precio_unitario DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    id_proveedor INT,
    FOREIGN KEY (id_proveedor) REFERENCES proveedor(id_proveedor)
);

-- TABLA CLIENTES

CREATE TABLE cliente (
    id_cliente INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(150),
    tipo_cliente ENUM('Individual','Corporativo') NOT NULL
);

-- TABLA PEDIDOS


CREATE TABLE pedido (
    id_pedido INT PRIMARY KEY AUTO_INCREMENT,
    numero_pedido VARCHAR(20) UNIQUE NOT NULL,
    fecha_compra DATE NOT NULL,
    id_cliente INT,
    id_empleado INT,
    FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente),
    FOREIGN KEY (id_empleado) REFERENCES empleado(id_empleado)
);


-- TABLA DETALLE PEDIDO (N:M)


CREATE TABLE detalle_pedido (
    id_detalle INT PRIMARY KEY AUTO_INCREMENT,
    id_pedido INT,
    id_producto INT,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido),
    FOREIGN KEY (id_producto) REFERENCES producto(id_producto)
);


-- TABLA FACTURA


CREATE TABLE factura (
    id_factura INT PRIMARY KEY AUTO_INCREMENT,
    numero_factura VARCHAR(20) UNIQUE NOT NULL,
    fecha_emision DATE NOT NULL,
    monto_total DECIMAL(10,2) NOT NULL,
    estado_pago ENUM('Pendiente','Pagado') NOT NULL,
    id_pedido INT UNIQUE,
    FOREIGN KEY (id_pedido) REFERENCES pedido(id_pedido)
);

-- Queries usadas

-- Mostrar tablas
	SHOW TABLES;
	
-- Mostrar estructura
	DESCRIBE producto;

-- Prueba de insercion
	INSERT INTO sucursal (codigo, ubicacion)
	VALUES ('S001', 'Ciudad de Guatemala');


	INSERT INTO empleado (identificacion, nombre, cargo, id_sucursal)
	VALUES ('EMP001', 'Carlos López', 'Vendedor', 1);

-- Verificacion insercion
	SELECT * FROM empleado;

