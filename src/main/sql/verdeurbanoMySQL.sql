DROP DATABASE IF EXISTS verdeurbano;
CREATE DATABASE verdeurbano CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE verdeurbano;

CREATE TABLE solicitante (
    codigo VARCHAR(8) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(150) NOT NULL,
    CONSTRAINT chk_solicitante_codigo CHECK (REGEXP_LIKE(codigo, '^ENT-[0-9]{4}$', 'c')),
    CONSTRAINT chk_solicitante_nombre CHECK (CHAR_LENGTH(TRIM(nombre)) > 0),
    CONSTRAINT chk_solicitante_correo CHECK (REGEXP_LIKE(correo, '^[^[:space:]@]+@[^[:space:]@]+[.][^[:space:]@]+$'))
) ENGINE=InnoDB;


CREATE TABLE orden_jardineria (
    codigo VARCHAR(8) PRIMARY KEY,
    descripcion VARCHAR(255) NOT NULL,
    cantidad_visitas INT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'PENDIENTE',
    tipo VARCHAR(10) NOT NULL,
    codigo_solicitante VARCHAR(8) NOT NULL,
    

    plantas INT,
    altura VARCHAR(10),
    
 
    sistema VARCHAR(15),
    sector VARCHAR(10),


    CONSTRAINT fk_orden_solicitante FOREIGN KEY (codigo_solicitante)
        REFERENCES solicitante(codigo),


    CONSTRAINT chk_orden_codigo CHECK (REGEXP_LIKE(codigo, '^JAR-[0-9]{4}$', 'c')),
    CONSTRAINT chk_orden_descripcion CHECK (CHAR_LENGTH(TRIM(descripcion)) > 0),
    CONSTRAINT chk_orden_visitas CHECK (cantidad_visitas BETWEEN 1 AND 100),
    CONSTRAINT chk_orden_estado CHECK (estado IN ('PENDIENTE', 'EN PROCESO', 'FINALIZADA')),
    CONSTRAINT chk_orden_tipo CHECK (tipo IN ('PODA', 'RIEGO'))
) ENGINE=InnoDB;