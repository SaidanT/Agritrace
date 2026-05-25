-- Agregar relación de usuario a lotes de cosecha
ALTER TABLE lotes_cosecha
ADD COLUMN id_usuario_registro BIGINT,
ADD CONSTRAINT fk_lote_usuario
    FOREIGN KEY (id_usuario_registro) REFERENCES usuarios (id_usuario);
