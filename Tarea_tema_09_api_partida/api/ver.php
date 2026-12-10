<?php
// GET ver.php?id=3 → una película en JSON
require_once __DIR__ . '/datos/ConexionBD.php';

header('Content-Type: application/json; charset=utf-8');

// 1. Leer el parámetro id de la URL: tiene que ser un número entero
$id = filter_var($_GET['id'] ?? '', FILTER_VALIDATE_INT);
if ($id === false) {
    http_response_code(400);
    echo json_encode(['error' => ERROR_FALTA_ID], JSON_UNESCAPED_UNICODE);
    exit;
}

try {
    // 2. Consulta preparada: el ? se sustituye por el valor de $id
    $bd = new ConexionBD();
    $consulta = $bd->getConexion()->prepare('SELECT id, titulo, anio, imagen FROM peliculas WHERE id = ?');
    $consulta->execute([$id]);
    $fila = $consulta->fetch();

    // 3. Responder: la fila, o un 404 si no existe
    if ($fila === false) {
        http_response_code(404);
        echo json_encode(['error' => ERROR_NO_EXISTE], JSON_UNESCAPED_UNICODE);
    } else {
        echo json_encode($fila, JSON_UNESCAPED_UNICODE | JSON_UNESCAPED_SLASHES | JSON_PRETTY_PRINT);
    }
} catch (PDOException $e) {
    http_response_code(500);
    echo json_encode(['error' => ERROR_CONEXION], JSON_UNESCAPED_UNICODE);
}
