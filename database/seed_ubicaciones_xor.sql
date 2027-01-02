-- ============================================================================
-- ARCHIVO: seed_ubicaciones_xor.sql
-- POR QUÉ ESTE NOMBRE:
--   - "seed_"       -> Indica que es un script de carga inicial de datos (semilla).
--   - "ubicaciones" -> Inserta el catálogo geográfico: País -> Departamento -> Municipio.
--   - "xor"         -> Agrega la restricción CHECK (exclusión mutua) en contrataciones.
--
-- PROPÓSITO:
--   Respaldo manual para MySQL 8+. No se ejecuta solo desde Spring Boot
--   (spring.sql.init.mode no está en always). Sirve para poblar datos base
--   sin duplicados y blindar la regla de negocio XOR en la base de datos.
-- ============================================================================

-- 1. Insertar país base (Colombia) solo si no existe el código ISO 'COL'
INSERT INTO paises (nombre, codigo_iso)
SELECT 'Colombia', 'COL'
WHERE NOT EXISTS (
    SELECT 1 FROM paises WHERE codigo_iso = 'COL'
);

-- Guardamos el ID de Colombia para usarlo como llave foránea
SET @id_pais_col = (SELECT id_pais FROM paises WHERE codigo_iso = 'COL' LIMIT 1);

-- 2. Insertar departamento (Norte de Santander) asociado a Colombia si no existe
INSERT INTO departamentos (nombre, id_pais)
SELECT 'Norte de Santander', @id_pais_col
WHERE @id_pais_col IS NOT NULL
  AND NOT EXISTS (
      SELECT 1 FROM departamentos
      WHERE id_pais = @id_pais_col AND LOWER(nombre) = LOWER('Norte de Santander')
  );

-- Guardamos el ID de Norte de Santander para asociar sus municipios y ciudades
SET @id_dept_nds = (
    SELECT id_departamento FROM departamentos
    WHERE id_pais = @id_pais_col AND LOWER(nombre) = LOWER('Norte de Santander')
    LIMIT 1
);

-- 3. Insertar catálogo inicial de ciudades y municipios de forma idempotente
INSERT INTO municipios (nombre, tipo, id_departamento)
SELECT v.nombre, v.tipo, @id_dept_nds
FROM (
    SELECT 'Cúcuta' AS nombre, 'CIUDAD' AS tipo
    UNION ALL SELECT 'El Zulia', 'MUNICIPIO'
    UNION ALL SELECT 'Los Patios', 'MUNICIPIO'
    UNION ALL SELECT 'Villa del Rosario', 'MUNICIPIO'
    UNION ALL SELECT 'San Cayetano', 'MUNICIPIO'
    UNION ALL SELECT 'Puerto Santander', 'MUNICIPIO'
    UNION ALL SELECT 'Ocaña', 'CIUDAD'
    UNION ALL SELECT 'Pamplona', 'CIUDAD'
) AS v
WHERE @id_dept_nds IS NOT NULL
  AND NOT EXISTS (
      SELECT 1 FROM municipios
      WHERE id_departamento = @id_dept_nds AND LOWER(nombre) = LOWER(v.nombre)
  );

-- 4. Regla de negocio XOR en la tabla contrataciones:
--    Una contratación debe nacer de UNA solicitud O de UN paquete directo,
--    nunca de ambos al mismo tiempo ni de ninguno.
ALTER TABLE contrataciones
    ADD CONSTRAINT chk_contratacion_xor_origen
    CHECK (
        (id_solicitud IS NOT NULL AND id_paquete IS NULL)
        OR
        (id_solicitud IS NULL AND id_paquete IS NOT NULL)
    );
