-- 1. Catálogo de Roles
CREATE TABLE roles (
                       id_rol BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                       nombre_rol VARCHAR(50) NOT NULL UNIQUE
);

-- 2. Usuarios del sistema
CREATE TABLE usuarios (
                          id_usuario BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                          username VARCHAR(50) NOT NULL UNIQUE,
                          password_hash VARCHAR(255) NOT NULL,
                          email VARCHAR(100) NOT NULL UNIQUE,
                          id_rol BIGINT NOT NULL,
                          CONSTRAINT fk_usuario_rol FOREIGN KEY (id_rol) REFERENCES roles (id_rol)
);

-- 3. Productores (Dueños o responsables legales)
CREATE TABLE productores (
                             id_productor BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                             nombre VARCHAR(150) NOT NULL,
                             direccion TEXT,
                             contacto VARCHAR(100),
                             id_usuario_responsable BIGINT,
                             CONSTRAINT fk_productor_usuario FOREIGN KEY (id_usuario_responsable) REFERENCES usuarios (id_usuario)
);

-- 4. Unidades Productivas (Huertas o ranchos)
CREATE TABLE unidades_productivas (
                                      id_unidad BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                                      id_productor BIGINT NOT NULL,
                                      nombre_unitad VARCHAR(150) NOT NULL,
                                      ubicacion_geografica TEXT,
                                      superficie VARCHAR(50), -- Considerar cambiar a NUMERIC si se requieren cálculos
                                      cultivo_actual VARCHAR(100),
                                      folio_senasica VARCHAR(100),
                                      coordenadas_lat_long VARCHAR(100),
                                      url_croquis TEXT,
                                      historial_agricola TEXT,
                                      CONSTRAINT fk_unidad_productor FOREIGN KEY (id_productor) REFERENCES productores (id_productor)
);

-- 5. Infraestructura dentro de la unidad
CREATE TABLE infraestructura (
                                 id_infra BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                                 id_unidad BIGINT NOT NULL,
                                 tipo VARCHAR(100),
                                 descripcion TEXT,
                                 estado_mantenimiento VARCHAR(100),
                                 CONSTRAINT fk_infra_unidad FOREIGN KEY (id_unidad) REFERENCES unidades_productivas (id_unidad)
);

-- 6. Bitácora de Higiene
CREATE TABLE bitacora_higiene (
                                  id_higiene BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                                  id_unidad BIGINT NOT NULL,
                                  id_usuario_registro BIGINT NOT NULL,
                                  tipo_limpieza VARCHAR(100),
                                  fecha_hora TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                                  descripcion_accion TEXT,
                                  evidencia_url TEXT,
                                  CONSTRAINT fk_higiene_unidad FOREIGN KEY (id_unidad) REFERENCES unidades_productivas (id_unidad),
                                  CONSTRAINT fk_higiene_usuario FOREIGN KEY (id_usuario_registro) REFERENCES usuarios (id_usuario)
);

-- 7. Catálogo de Insumos (Fertilizantes, plaguicidas, etc.)
CREATE TABLE catalogo_insumos (
                                  id_insumo BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                                  nombre_comercial VARCHAR(150) NOT NULL,
                                  ingrediente_activo VARCHAR(150),
                                  tipo VARCHAR(100),
                                  numero_registro_autorizado VARCHAR(100)
);

-- 8. Aplicaciones de Insumos
CREATE TABLE aplicaciones (
                              id_aplicacion BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                              id_unidad BIGINT NOT NULL,
                              id_insumo BIGINT NOT NULL,
                              id_usuario_registro BIGINT NOT NULL,
                              fecha DATE NOT NULL,
                              dosis VARCHAR(50),
                              metodo_aplicacion VARCHAR(100),
                              objetivo_biologico VARCHAR(150),
                              estatus_envase_vacio VARCHAR(50),
                              CONSTRAINT fk_aplicacion_unidad FOREIGN KEY (id_unidad) REFERENCES unidades_productivas (id_unidad),
                              CONSTRAINT fk_aplicacion_insumo FOREIGN KEY (id_insumo) REFERENCES catalogo_insumos (id_insumo),
                              CONSTRAINT fk_aplicacion_usuario FOREIGN KEY (id_usuario_registro) REFERENCES usuarios (id_usuario)
);

-- 9. Lotes de Cosecha
CREATE TABLE lotes_cosecha (
                               id_lote BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                               id_unidad BIGINT NOT NULL,
                               fecha_cosecha DATE NOT NULL,
                               cantidad VARCHAR(50),
                               codigo_trazabilidad VARCHAR(100) UNIQUE,
                               CONSTRAINT fk_lote_unidad FOREIGN KEY (id_unidad) REFERENCES unidades_productivas (id_unidad)
);

-- 10. Transporte y Logística
CREATE TABLE transporte (
                            id_transporte BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                            id_lote BIGINT NOT NULL,
                            placas_vehiculo VARCHAR(20),
                            chofer VARCHAR(150),
                            condiciones_limpieza BOOLEAN DEFAULT FALSE,
                            destino TEXT,
                            fecha_salida TIMESTAMP WITH TIME ZONE,
                            id_usuario_registro BIGINT NOT NULL,
                            CONSTRAINT fk_transporte_lote FOREIGN KEY (id_lote) REFERENCES lotes_cosecha (id_lote),
                            CONSTRAINT fk_transporte_usuario FOREIGN KEY (id_usuario_registro) REFERENCES usuarios (id_usuario)
);

-- 11. Análisis de Calidad (Agua y Suelo)
CREATE TABLE analisis_agua_suelo (
                                     id_analisis BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                                     id_unidad BIGINT NOT NULL,
                                     tipo_muestra VARCHAR(50),
                                     fecha_muestreo DATE,
                                     laboratorio VARCHAR(150),
                                     resultado_microbiologico TEXT,
                                     estatus_aprobacion VARCHAR(50),
                                     CONSTRAINT fk_analisis_unidad FOREIGN KEY (id_unidad) REFERENCES unidades_productivas (id_unidad)
);

-- 12. Control de Fauna y Plagas
CREATE TABLE control_fauna (
                               id_fauna BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
                               id_unidad BIGINT NOT NULL,
                               tipo_trampa VARCHAR(100),
                               ubicacion_especifica TEXT,
                               fecha_revision DATE,
                               hallazgos TEXT,
                               accion_correctiva TEXT,
                               CONSTRAINT fk_fauna_unidad FOREIGN KEY (id_unidad) REFERENCES unidades_productivas (id_unidad)
);