CREATE DATABASE db_proyecto_1;
USE db_proyecto_1;

-- 🔹 TABLA ROLES
CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) UNIQUE
);

-- 🔹 TABLA EMPLEADO
CREATE TABLE empleado (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(12) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    password VARCHAR(255) NOT NULL, -- 🔥 ESTE ES EL NUEVO
    enabled BOOLEAN DEFAULT TRUE
);

-- 🔹 TABLA INTERMEDIA
CREATE TABLE empleado_roles (
    empleado_id BIGINT,
    roles_id BIGINT,
    PRIMARY KEY (empleado_id, roles_id),
    CONSTRAINT fk_empleado FOREIGN KEY (empleado_id) REFERENCES empleado(id) ON DELETE CASCADE,
    CONSTRAINT fk_roles FOREIGN KEY (roles_id) REFERENCES roles(id) ON DELETE CASCADE
);

-- 🔹 TABLA PRODUCTOS
CREATE TABLE product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sku VARCHAR(50) UNIQUE,
    name VARCHAR(20) NOT NULL,
    price DOUBLE NOT NULL,
    description TEXT,
    marca VARCHAR(50)
);