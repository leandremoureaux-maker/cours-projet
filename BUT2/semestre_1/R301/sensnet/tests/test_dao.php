<?php
define('MODEL_DIR', __DIR__ . '/../model');
define('DB_FILE', __DIR__ . '/../db/sensnet.db');

require_once MODEL_DIR . '/SqliteConnection.php';
require_once MODEL_DIR . '/User.php';
require_once MODEL_DIR . '/Sensor.php';
require_once MODEL_DIR . '/Data.php';
require_once MODEL_DIR . '/UserDAO.php';
require_once MODEL_DIR . '/SensorDAO.php';
require_once MODEL_DIR . '/DataDAO.php';

use model\SqliteConnection;
use model\UserDAO;
use model\User;
use model\SensorDAO;
use model\Sensor;
use model\DataDAO;
use model\Data;

$pdo = SqliteConnection::getInstance()->getConnection();

$userDAO = UserDAO::getInstance();
$sensorDAO = SensorDAO::getInstance();
$dataDAO = DataDAO::getInstance();

$pdo->exec("DELETE FROM Data");
$pdo->exec("DELETE FROM Sensors");
$pdo->exec("DELETE FROM Users");

//----------------user
echo "User :\n";
echo "\n\t(insertion):\n";
$user1 = User::getInstance();;
$user1->init("e0000001", "Jean", "michelle", "jeanmichelle@gmail.com", "chocolataulait");
$userDAO->insert($user1);

echo "\n\t(insertion):\n";
$user2 = User::getInstance();;
$user2->init("e7276725", "cunegonde", "LaUwU", "cunegondeLaUwU@gmail.com", "chocolataulait");
$userDAO->insert($user2);

echo "\n\t(findALL):\n";
foreach ($userDAO->findAll() as $u) {
    echo "\t\t".$u . "\n";
}

echo "\n\t(findById):\n";
echo "\t\t".$userDAO->findById($user2->__get("uuid")) . "\n";

echo "\n\t(findByEmail):\n";
echo "\t\t".$userDAO->findByEmail("cunegondeLaUwU@gmail.com") . "\n";

echo "\n\t(update):";
$user1->first_name = "janne";
echo "\n\t\t avant : ".$userDAO->findById($user1->__get("uuid"))."\n";
$userDAO->update($user1);
echo "\n\t\t après : ".$userDAO->findById($user1->__get("uuid"))."\n";
echo "\n\n";

//----------------sensor
echo "Sensor :\n";
echo "\n\t(insertion):\n";
$sensor = Sensor::getInstance();;
$sensor->init("SENS0001", 2.34, 48.85, 35, "e7276725");
$sensorDAO->insert($sensor);

echo "\n\t(findALL):\n";
foreach ($sensorDAO->findAll() as $s) {
    echo "\t\t".$s . "\n";
}

echo "\n\t(findById):\n";
echo "\t\t".$sensorDAO->findById($sensor->__get("suid")) . "\n";

echo "\n\t(findByUserId):\n";
echo "\t\t".$sensorDAO->findByUserId($sensor->__get("uuid")) . "\n";

echo "\n\t(update):";
$sensor->longitude = 0.5;
echo "\n\t\t avant : ".$sensorDAO->findById($sensor->__get("suid"))."\n";
$sensorDAO->update($sensor);
echo "\n\t\t après : ".$sensorDAO->findById($sensor->__get("suid"))."\n";
echo "\n\n";

//----------------data
echo "Data :\n";
echo "\n\t(insertion):\n";
$data1 = Data::getInstance();;
$data1->init("2026-02-01T13:09:30", $sensor->__get("suid"), 0.1, 0.2, 0.3);
$dataDAO->insert($data1);

echo "\n\t(insertion):\n";
$data2 = Data::getInstance();;
$data2->init("2027-09-04T12:57:41", $sensor->__get("suid"), 1.1, 1.2, 1.3);
$dataDAO->insert($data2);

echo "\n\t(findALL):\n";
$allData = $dataDAO->findAll();
foreach ($allData as $d) {
    echo "\t\t".$d . "\n";
}

echo "\n\t(findBySensor):\n";
echo "\t\t".$dataDAO->findBySensor($sensor->__get("suid")) . "\n";

echo "\n\t(findById):\n";
echo "\t\t".$dataDAO->findById($allData[0]->__get("id")) . "\n";

echo "\n\t(update):";
$allData[0]->acceleration_x = 0.8;
echo "\n\t\t avant : ".$dataDAO->findById($allData[0]->__get("id"))."\n";
$dataDAO->update($allData[0]);
echo "\n\t\t après : ".$dataDAO->findById($allData[0]->__get("id"))."\n";
echo "\n\n";

// a revoir update

//----------------delete
echo "Nettoyage :\n";
echo "\n\tsupression de data :\n";
$dataDAO->delete($data1);
$dataDAO->delete($data2);
echo "\n\tsupression de sensor :\n";
$sensorDAO->delete($sensor);
echo "\n\tsupression de user :\n";
$userDAO->delete($user2);
$userDAO->delete($user1);

?>