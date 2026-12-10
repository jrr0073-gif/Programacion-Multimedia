SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS pmdm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pmdm;

DROP TABLE IF EXISTS videojuegos;
CREATE TABLE videojuegos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    anio VARCHAR(4) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO videojuegos (titulo, anio, imagen) VALUES
('Minecraft', '2011', 'https://picsum.photos/id/1011/300/300'),
('The Witcher 3: Wild Hunt', '2015', 'https://picsum.photos/id/1015/300/300'),
('Super Mario Odyssey', '2017', 'https://picsum.photos/id/1025/300/300'),
('Hollow Knight', '2017', 'https://picsum.photos/id/1035/300/300'),
('Celeste', '2018', 'https://picsum.photos/id/1039/300/300'),
('Portal 2', '2011', 'https://picsum.photos/id/1043/300/300'),
('Stardew Valley', '2016', 'https://picsum.photos/id/1062/300/300'),
('Elden Ring', '2022', 'https://picsum.photos/id/1074/300/300');