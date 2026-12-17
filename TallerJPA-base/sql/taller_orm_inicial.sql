-- =====================================================================
-- taller_orm_inicial.sql
-- Repaso de ORM (TallerJPA) · Acceso a Datos
--
-- Crea la base de datos taller_orm con todas las tablas del taller,
-- vacías. Esta vez las tablas las creo yo en este script: Hibernate no
-- las crea, solo comprueba (validate) que tus entidades coinciden con ellas.
--
-- Ejecútalo entero en Workbench (el rayo sin cursor). Puedes ejecutarlo
-- las veces que quieras: borra la base de datos y la crea desde cero.
-- =====================================================================

DROP DATABASE IF EXISTS taller_orm;
CREATE DATABASE taller_orm CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE taller_orm;

-- Clientes del taller. El DNI no se puede repetir.
CREATE TABLE clientes (
    id        BIGINT       NOT NULL AUTO_INCREMENT,
    dni       VARCHAR(9)   NOT NULL,
    nombre    VARCHAR(100) NOT NULL,
    telefono  VARCHAR(15),
    PRIMARY KEY (id),
    CONSTRAINT uk_clientes_dni UNIQUE (dni)
) ENGINE = InnoDB;

-- Cada vehículo es de un cliente (N:1).
CREATE TABLE vehiculos (
    id          BIGINT      NOT NULL AUTO_INCREMENT,
    matricula   VARCHAR(10) NOT NULL,
    marca       VARCHAR(50) NOT NULL,
    modelo      VARCHAR(50) NOT NULL,
    cliente_id  BIGINT      NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_vehiculos_matricula UNIQUE (matricula),
    CONSTRAINT fk_vehiculos_cliente FOREIGN KEY (cliente_id) REFERENCES clientes (id)
) ENGINE = InnoDB;

-- Mecánicos. La especialidad es un enum de Java guardado como texto:
-- en MySQL, Hibernate espera para eso una columna de tipo ENUM.
CREATE TABLE mecanicos (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    nombre        VARCHAR(100) NOT NULL,
    especialidad  ENUM('MOTOR', 'ELECTRICIDAD', 'CHAPA') NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_mecanicos_nombre UNIQUE (nombre)
) ENGINE = InnoDB;

-- Cada reparación es de un vehículo (N:1).
-- fecha_salida vale NULL mientras la reparación está abierta.
CREATE TABLE reparaciones (
    id             BIGINT       NOT NULL AUTO_INCREMENT,
    vehiculo_id    BIGINT       NOT NULL,
    descripcion    VARCHAR(200) NOT NULL,
    fecha_entrada  DATE         NOT NULL,
    fecha_salida   DATE,
    PRIMARY KEY (id),
    CONSTRAINT fk_reparaciones_vehiculo FOREIGN KEY (vehiculo_id) REFERENCES vehiculos (id)
) ENGINE = InnoDB;

-- Tabla intermedia de la relación N:M entre reparaciones y mecánicos.
-- No tiene datos propios: solo las dos claves ajenas, que forman la clave primaria.
CREATE TABLE reparacion_mecanico (
    reparacion_id  BIGINT NOT NULL,
    mecanico_id    BIGINT NOT NULL,
    PRIMARY KEY (reparacion_id, mecanico_id),
    CONSTRAINT fk_rm_reparacion FOREIGN KEY (reparacion_id) REFERENCES reparaciones (id),
    CONSTRAINT fk_rm_mecanico   FOREIGN KEY (mecanico_id)   REFERENCES mecanicos (id)
) ENGINE = InnoDB;

-- Cada factura es de una reparación, y cada reparación tiene como mucho
-- una factura (1:1): por eso reparacion_id es UNIQUE.
-- Los importes van en DOUBLE porque en el repaso usamos double. En una
-- aplicación real usaríamos DECIMAL(10,2) en la tabla y BigDecimal en Java.
CREATE TABLE facturas (
    id              BIGINT      NOT NULL AUTO_INCREMENT,
    numero          VARCHAR(20) NOT NULL,
    fecha           DATE        NOT NULL,
    base_imponible  DOUBLE      NOT NULL,
    iva             DOUBLE      NOT NULL,
    total           DOUBLE      NOT NULL,
    reparacion_id   BIGINT      NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_facturas_numero UNIQUE (numero),
    CONSTRAINT uk_facturas_reparacion UNIQUE (reparacion_id),
    CONSTRAINT fk_facturas_reparacion FOREIGN KEY (reparacion_id) REFERENCES reparaciones (id)
) ENGINE = InnoDB;

-- Comprobación: deben salir seis tablas.
SHOW TABLES;
