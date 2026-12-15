-- FireControl.app - Estructura mínima para la evidencia GA7-220501096-AA2-EV02
-- Se conservan las entidades APARTAMENTO y DISPOSITIVO del modelo relacional del proyecto.
-- nombre_residente y telefono_residente amplían APARTAMENTO para soportar el formulario existente.

CREATE DATABASE IF NOT EXISTS firecontrol_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE firecontrol_db;

CREATE TABLE IF NOT EXISTS apartamento (
    id_apartamento INT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(10) NOT NULL,
    torre VARCHAR(10) NOT NULL,
    piso INT NULL,
    direccion VARCHAR(100) NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'activo',
    nombre_residente VARCHAR(100) NOT NULL,
    telefono_residente VARCHAR(20) NOT NULL,
    CONSTRAINT uq_apartamento_torre_numero UNIQUE (torre, numero)
) ENGINE=InnoDB;

-- Compatibilidad con una tabla APARTAMENTO creada previamente según el modelo relacional.
ALTER TABLE apartamento
    ADD COLUMN IF NOT EXISTS nombre_residente VARCHAR(100) NOT NULL DEFAULT '',
    ADD COLUMN IF NOT EXISTS telefono_residente VARCHAR(20) NOT NULL DEFAULT '';

CREATE TABLE IF NOT EXISTS dispositivo (
    id_dispositivo INT AUTO_INCREMENT PRIMARY KEY,
    tipo VARCHAR(50) NOT NULL,
    serial VARCHAR(50) NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'activo',
    fecha_instalacion DATETIME NOT NULL,
    id_apartamento INT NOT NULL,
    CONSTRAINT uq_dispositivo_serial UNIQUE (serial),
    CONSTRAINT fk_dispositivo_apartamento FOREIGN KEY (id_apartamento)
        REFERENCES apartamento(id_apartamento)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;
