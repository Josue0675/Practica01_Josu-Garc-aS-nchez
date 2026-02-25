DROP DATABASE IF EXISTS practica;
CREATE DATABASE practica CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE practica;

CREATE TABLE arbol (
  id_arbol        BIGINT NOT NULL AUTO_INCREMENT,
  nombre_comun    VARCHAR(80) NOT NULL,
  tipo_flor       VARCHAR(60) NOT NULL,
  dureza_madera   INT NOT NULL,
  altura_promedio DECIMAL(6,2) NOT NULL,
  ruta_imagen     VARCHAR(255) NULL,
  activo          BOOLEAN NOT NULL DEFAULT TRUE,
  PRIMARY KEY (id_arbol)
);

DROP USER IF EXISTS 'usuario_practica'@'%';
CREATE USER 'usuario_practica'@'%' IDENTIFIED BY 'la_Clave';
GRANT ALL PRIVILEGES ON practica.* TO 'usuario_practica'@'%';
FLUSH PRIVILEGES;
