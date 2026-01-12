DROP PROCEDURE IF EXISTS sp_metricas_clientes;
DELIMITER $$

CREATE PROCEDURE sp_metricas_clientes()
BEGIN
SELECT
    ROUND(AVG(edad), 2) AS promedio_edad,
    ROUND(STDDEV_POP(edad), 2) AS desviacion_estandar_edad,
    COUNT(*) AS total_clientes
FROM cliente;
END $$

DELIMITER ;