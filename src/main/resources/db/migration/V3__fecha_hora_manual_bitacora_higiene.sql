-- Quitar DEFAULT CURRENT_TIMESTAMP de fecha_hora para carga manual
ALTER TABLE bitacora_higiene
ALTER COLUMN fecha_hora DROP DEFAULT;
