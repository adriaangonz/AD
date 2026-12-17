-- =====================================================================
-- taller_orm_reinicio.sql
-- Repaso de ORM (TallerJPA) · Acceso a Datos
--
-- Vacía todas las tablas de taller_orm y reinicia los AUTO_INCREMENT,
-- para que los ids vuelvan a empezar en 1. Úsalo cuando quieras repetir
-- una parte desde cero: así tu salida coincidirá con la del enunciado.
--
-- No borra las tablas: tus entidades siguen valiendo.
-- =====================================================================

USE taller_orm;

-- TRUNCATE no se puede hacer sobre una tabla a la que apuntan claves
-- ajenas: desactivo la comprobación mientras vacío las tablas.
SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE TABLE reparacion_mecanico;
TRUNCATE TABLE facturas;
TRUNCATE TABLE reparaciones;
TRUNCATE TABLE vehiculos;
TRUNCATE TABLE mecanicos;
TRUNCATE TABLE clientes;

SET FOREIGN_KEY_CHECKS = 1;

-- Comprobación: todas las tablas deben estar vacías.
SELECT 'clientes' AS tabla, COUNT(*) AS filas FROM clientes
UNION ALL SELECT 'vehiculos', COUNT(*) FROM vehiculos
UNION ALL SELECT 'mecanicos', COUNT(*) FROM mecanicos
UNION ALL SELECT 'reparaciones', COUNT(*) FROM reparaciones
UNION ALL SELECT 'reparacion_mecanico', COUNT(*) FROM reparacion_mecanico
UNION ALL SELECT 'facturas', COUNT(*) FROM facturas;
