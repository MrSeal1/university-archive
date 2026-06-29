<?php
require_once 'db.php';

if (isset($_GET['delete'])) {
    $stmt = $conn->prepare("DELETE FROM users WHERE id = ?");
    $stmt->bind_param("i", $_GET['delete']);
    $stmt->execute();
    $stmt->close();
    header("Location: index.php");
    exit;
}

$result = $conn->query("SELECT * FROM users ORDER BY created_at DESC");
?>
<!DOCTYPE html>
<html lang="hu">
<head>
    <meta charset="UTF-8">
    <title>Felhasználók Listája</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">
    <nav>
        <a href="index.php" class="active">Lista</a>
        <a href="add.php">Új hozzáadása</a>
        <a href="about.php">PHP infó</a>
    </nav>

    <h1>Regisztrált Felhasználók</h1>

    <table>
        <thead>
            <tr>
                <th>Név</th>
                <th>Email</th>
                <th>Dátum</th>
                <th>Művelet</th>
            </tr>
        </thead>
        <tbody>
            <?php if ($result && $result->num_rows > 0): ?>
                <?php while($row = $result->fetch_assoc()): ?>
                <tr>
                    <td><strong><?= htmlspecialchars($row['name']) ?></strong></td>
                    <td><?= htmlspecialchars($row['email']) ?></td>
                    <td><?= date('Y.m.d', strtotime($row['created_at'])) ?></td>
                    <td>
                        <a href="?delete=<?= $row['id'] ?>" class="delete-btn" onclick="return confirm('Biztos törlöd?')">Törlés</a>
                    </td>
                </tr>
                <?php endwhile; ?>
            <?php else: ?>
                <tr><td colspan="4" style="text-align:center; padding: 20px;">Nincs még feltöltve adat.</td></tr>
            <?php endif; ?>
        </tbody>
    </table>
</div>

</body>
</html>