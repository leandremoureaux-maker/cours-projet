<?php
define('DB_FILE', __DIR__ . '/../db/sensnet.db');

require_once __DIR__ . '/../model/SqliteConnection.php';
require_once __DIR__ . '/../model/User.php';

use model\SqliteConnection;
use model\User;

try {

    $db = SqliteConnection::getInstance()->getConnection();
    echo "Connexion a la base de donnees reussie !\n\n";

    $insertSql = "INSERT INTO Users (uuid, first_name, last_name, email, password) 
                  VALUES (:uuid, :fn, :ln, :email, :pass)";
    
    $stmtInsert = $db->prepare($insertSql);
    
    $testUuid = uniqid('user_'); 

    $stmtInsert->execute([
        ':uuid'  => $testUuid,
        ':fn'    => 'John',
        ':ln'    => 'Doe',
        ':email' => 'john.doe@example.com',
        ':pass'  => 'superpassword123'
    ]);
    
    echo "Nouvel utilisateur ajoute avec succes (UUID: $testUuid).\n\n";

    echo "--- Liste des utilisateurs en base ---\n";
    
    $selectSql = "SELECT * FROM Users";
    $stmtSelect = $db->query($selectSql);
    
    $users = $stmtSelect->fetchAll(PDO::FETCH_CLASS, User::class);
    
    foreach ($users as $user) {
        echo $user . "\n";
    }

} catch (Exception $e) {
    echo "Une erreur est survenue : " . $e->getMessage() . "\n";
}
?>