<?php
require_once 'db.php';

if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['name'], $_POST['email'])) {
    $stmt = $conn->prepare("INSERT INTO users (name, email) VALUES (?, ?)");
    $stmt->bind_param("ss", $_POST['name'], $_POST['email']);
    
    if ($stmt->execute()) {
        $stmt->close();
        header("Location: index.php");
        exit;
    }
}
?>
<!DOCTYPE html>
<html lang="hu">
<head>
    <meta charset="UTF-8">
    <title>Új Felhasználó</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">
    <nav>
        <a href="index.php">Lista</a>
        <a href="add.php" class="active">Új hozzáadása</a>
        <a href="about.php">A projektről</a>
    </nav>

    <h1>Új hozzáadása</h1>

    <form method="POST">
        <label>Teljes név:</label>
        <input type="text" name="name" placeholder="Pl. Kiss Péter" required>
        
        <label>Email cím:</label>
        <input type="email" name="email" placeholder="pl. kiss@example.com" required>
        
        <button type="submit">Mentés az adatbázisba</button>
    </form>
</div>

</body>
</html>