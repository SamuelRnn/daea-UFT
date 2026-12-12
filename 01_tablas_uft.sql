-- CREACION DE LA BASE DE DATOS
DROP DATABASE IF EXISTS bdunfindetranqui;
CREATE DATABASE bdunfindetranqui CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bdunfindetranqui;

-- CREACION DE TABLAS
-- Tablas simples
-- Todas comparten la misma estructura para una futura herencia:
-- codigo (PK), nombre, estado.
CREATE TABLE categoria(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  estado BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE marca(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  estado BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE tipodocumento(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  estado BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE distrito(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  estado BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE rol(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  estado BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE canalventa(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  estado BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE formapago(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  estado BIT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE tipocomprobante(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  estado BIT NOT NULL
) ENGINE=InnoDB;

-- Tablas cruzadas
CREATE TABLE producto(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  descripcion VARCHAR(200),
  capacidad VARCHAR(30) NOT NULL,
  presentacion VARCHAR(40) NOT NULL,
  precio DECIMAL(10,2) NOT NULL,
  stock INT NOT NULL,
  stock_minimo INT NOT NULL,
  estado BIT NOT NULL,
  marca_codigo INT NOT NULL,
  categoria_codigo INT NOT NULL,
  FOREIGN KEY (marca_codigo) REFERENCES marca(codigo),
  FOREIGN KEY (categoria_codigo) REFERENCES categoria(codigo),
  CHECK (precio >= 0),
  CHECK (stock >= 0),
  CHECK (stock_minimo >= 0)
) ENGINE=InnoDB;

CREATE TABLE proveedor(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  razon_social VARCHAR(150) NOT NULL,
  ruc VARCHAR(15),
  nombre_contacto VARCHAR(100),
  telefono VARCHAR(15),
  correo VARCHAR(100),
  direccion VARCHAR(200),
  estado BIT NOT NULL,
  UNIQUE (ruc)
) ENGINE=InnoDB;

CREATE TABLE cliente(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(150) NOT NULL,
  documento VARCHAR(15),
  direccion VARCHAR(200) NOT NULL,
  referencia VARCHAR(200),
  telefono VARCHAR(15) NOT NULL,
  correo VARCHAR(100),
  estado BIT NOT NULL,
  distrito_codigo INT NOT NULL,
  tipodocumento_codigo INT,
  FOREIGN KEY (distrito_codigo) REFERENCES distrito(codigo),
  FOREIGN KEY (tipodocumento_codigo) REFERENCES tipodocumento(codigo),
  UNIQUE (tipodocumento_codigo, documento)
) ENGINE=InnoDB;

CREATE TABLE empleado(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(150) NOT NULL,
  apellido_paterno VARCHAR(100) NOT NULL,
  apellido_materno VARCHAR(100) NOT NULL,
  documento VARCHAR(15) NOT NULL,
  direccion VARCHAR(200),
  telefono VARCHAR(15),
  correo VARCHAR(100),
  usuario VARCHAR(40) NOT NULL,
  clave VARCHAR(255) NOT NULL,
  estado BIT NOT NULL,
  tipodocumento_codigo INT NOT NULL,
  rol_codigo INT NOT NULL,
  FOREIGN KEY (tipodocumento_codigo) REFERENCES tipodocumento(codigo),
  FOREIGN KEY (rol_codigo) REFERENCES rol(codigo),
  UNIQUE (usuario),
  UNIQUE (tipodocumento_codigo, documento)
) ENGINE=InnoDB;

-- Maestro y detalle: compras
CREATE TABLE compra(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  fecha DATETIME NOT NULL,
  serie VARCHAR(10) NOT NULL,
  numero VARCHAR(20) NOT NULL,
  subtotal DECIMAL(10,2) NOT NULL,
  igv DECIMAL(10,2) NOT NULL,
  total DECIMAL(10,2) NOT NULL,
  observacion VARCHAR(250),
  estado BIT NOT NULL,
  proveedor_codigo INT NOT NULL,
  empleado_codigo INT NOT NULL,
  tipocomprobante_codigo INT NOT NULL,
  FOREIGN KEY (proveedor_codigo) REFERENCES proveedor(codigo),
  FOREIGN KEY (empleado_codigo) REFERENCES empleado(codigo),
  FOREIGN KEY (tipocomprobante_codigo) REFERENCES tipocomprobante(codigo),
  UNIQUE (proveedor_codigo, tipocomprobante_codigo, serie, numero)
) ENGINE=InnoDB;

CREATE TABLE detallecompra(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  cantidad INT NOT NULL,
  precio DECIMAL(10,2) NOT NULL,
  subtotal DECIMAL(10,2) NOT NULL,
  compra_codigo INT NOT NULL,
  producto_codigo INT NOT NULL,
  FOREIGN KEY (compra_codigo) REFERENCES compra(codigo),
  FOREIGN KEY (producto_codigo) REFERENCES producto(codigo),
  CHECK (cantidad > 0),
  CHECK (precio >= 0),
  CHECK (subtotal >= 0)
) ENGINE=InnoDB;

-- Maestro y detalle: ventas
CREATE TABLE venta(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  fecha DATETIME NOT NULL,
  serie VARCHAR(10) NOT NULL,
  numero VARCHAR(20) NOT NULL,
  direccion_entrega VARCHAR(200) NOT NULL,
  referencia_entrega VARCHAR(200),
  subtotal DECIMAL(10,2) NOT NULL,
  igv DECIMAL(10,2) NOT NULL,
  total DECIMAL(10,2) NOT NULL,
  observacion VARCHAR(250),
  estado BIT NOT NULL,
  motivo_anulacion VARCHAR(250),
  cliente_codigo INT NOT NULL,
  distrito_codigo INT NOT NULL,
  empleado_codigo INT NOT NULL,
  canalventa_codigo INT NOT NULL,
  formapago_codigo INT NOT NULL,
  FOREIGN KEY (cliente_codigo) REFERENCES cliente(codigo),
  FOREIGN KEY (distrito_codigo) REFERENCES distrito(codigo),
  FOREIGN KEY (empleado_codigo) REFERENCES empleado(codigo),
  FOREIGN KEY (canalventa_codigo) REFERENCES canalventa(codigo),
  FOREIGN KEY (formapago_codigo) REFERENCES formapago(codigo),
  UNIQUE (serie, numero)
) ENGINE=InnoDB;

CREATE TABLE detalleventa(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  cantidad INT NOT NULL,
  precio DECIMAL(10,2) NOT NULL,
  subtotal DECIMAL(10,2) NOT NULL,
  venta_codigo INT NOT NULL,
  producto_codigo INT NOT NULL,
  FOREIGN KEY (venta_codigo) REFERENCES venta(codigo),
  FOREIGN KEY (producto_codigo) REFERENCES producto(codigo),
  CHECK (cantidad > 0),
  CHECK (precio >= 0),
  CHECK (subtotal >= 0)
) ENGINE=InnoDB;

-- Auditoria
CREATE TABLE log_sistema(
  codigo INT PRIMARY KEY AUTO_INCREMENT,
  empleado_codigo INT NOT NULL,
  accion VARCHAR(50) NOT NULL,
  tabla_afectada VARCHAR(50) NOT NULL,
  fecha DATETIME NOT NULL,
  FOREIGN KEY (empleado_codigo) REFERENCES empleado(codigo)
) ENGINE=InnoDB;
