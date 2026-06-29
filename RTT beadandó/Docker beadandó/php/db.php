<?php
$host = 'db';
$user = 'user';
$pass = 'userpass';
$db_name = 'app_db';

$conn = @new mysqli($host, $user, $pass, $db_name);

if ($conn->connect_error) {
    die('<div style="text-align:center;padding:50px;">Adatbázis hiba: ' . $conn->connect_error . '</div>');
}

$conn->set_charset("utf8mb4");