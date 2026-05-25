-- Sembrar roles iniciales
INSERT INTO roles (nombre_rol) VALUES ('USER') ON CONFLICT (nombre_rol) DO NOTHING;
INSERT INTO roles (nombre_rol) VALUES ('ADMIN') ON CONFLICT (nombre_rol) DO NOTHING;
