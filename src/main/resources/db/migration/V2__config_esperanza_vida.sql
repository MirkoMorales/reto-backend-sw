CREATE TABLE IF NOT EXISTS app_config (
    config_key VARCHAR(100) NOT NULL PRIMARY KEY,
    config_value VARCHAR(100) NOT NULL,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
    );

-- Valor por defecto (si ya existe, no lo duplica)
INSERT INTO app_config (config_key, config_value)
VALUES ('esperanza_vida_anios', '80')
    ON DUPLICATE KEY UPDATE config_value = config_value;
