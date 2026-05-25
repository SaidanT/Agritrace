-- Agregar relación de usuario a análisis de agua y suelo
ALTER TABLE analisis_agua_suelo
ADD COLUMN id_usuario_registro BIGINT,
ADD CONSTRAINT fk_analisis_usuario
    FOREIGN KEY (id_usuario_registro) REFERENCES usuarios (id_usuario);
