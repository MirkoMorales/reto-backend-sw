DROP PROCEDURE IF EXISTS sp_listar_clientes;
DELIMITER $$

CREATE PROCEDURE sp_listar_clientes()
BEGIN
    DECLARE esperanza INT DEFAULT 80;

SELECT CAST(config_value AS UNSIGNED)
INTO esperanza
FROM app_config
WHERE config_key = 'esperanza_vida_anios'
    LIMIT 1;

SELECT
    id,
    nombre,
    apellido,
    edad,
    fecha_nacimiento,
    DATE_ADD(fecha_nacimiento, INTERVAL esperanza YEAR) AS fecha_probable_muerte
FROM cliente
ORDER BY id DESC;
END $$

DELIMITER ;