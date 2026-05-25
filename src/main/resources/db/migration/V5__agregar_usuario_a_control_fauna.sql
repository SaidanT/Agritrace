-- Agregar relación de usuario a control de fauna
ALTER TABLE control_fauna
ADD COLUMN id_usuario_registro BIGINT,
ADD CONSTRAINT fk_fauna_usuario
    FOREIGN KEY (id_usuario_registro) REFERENCES usuarios (id_usuario);
