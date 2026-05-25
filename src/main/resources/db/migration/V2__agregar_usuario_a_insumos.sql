-- Agregar relación de usuario a catálogo de insumos
ALTER TABLE catalogo_insumos
ADD COLUMN id_usuario BIGINT,
ADD CONSTRAINT fk_insumo_usuario
    FOREIGN KEY (id_usuario) REFERENCES usuarios (id_usuario);
