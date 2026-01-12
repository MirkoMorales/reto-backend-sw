DROP DATABASE IF EXISTS reto_db;
CREATE DATABASE reto_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER 'reto_user'@'localhost' IDENTIFIED BY 'Reto12345!';
CREATE USER 'reto_user'@'172.31.39.44' IDENTIFIED BY 'Reto12345!';

GRANT ALL PRIVILEGES ON reto_db.* TO 'reto_user'@'localhost';
GRANT ALL PRIVILEGES ON reto_db.* TO 'reto_user'@'172.31.39.44';
FLUSH PRIVILEGES;