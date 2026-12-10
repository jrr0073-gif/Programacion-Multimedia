-- Base de datos pmdm con la tabla peliculas.
-- En phpMyAdmin: pestaña Importar (o SQL), elige este archivo y pulsa Continuar.

SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS pmdm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pmdm;

DROP TABLE IF EXISTS peliculas;
CREATE TABLE peliculas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    anio VARCHAR(4) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO peliculas (titulo, anio, imagen) VALUES
('Titanic', '1997', 'https://picsum.photos/id/1011/300/300'),
('Avatar', '2009', 'https://picsum.photos/id/1015/300/300'),
('Coco', '2017', 'https://picsum.photos/id/1025/300/300'),
('Up', '2009', 'https://picsum.photos/id/1035/300/300'),
('Shrek', '2001', 'https://picsum.photos/id/1043/300/300'),
('Frozen', '2013', 'https://picsum.photos/id/1050/300/300'),
('Matrix', '1999', 'https://picsum.photos/id/1062/300/300'),
('Interstellar', '2014', 'https://picsum.photos/id/1074/300/300');
