<?php
/**
 * SensNet Web Application
 * Sensor DAO
 * 
 * @author Léandre MOUREAUX
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace model;
require_once MODEL_DIR . "/Sensor.php";
require_once MODEL_DIR . "/SqliteConnection.php";

use \PDOException;
use model\Sensor;
use model\SqliteConnection;

class SensorDAO{
    private static ?SensorDAO $dao = null;

    private function __construct()
    {
    }

    /**
     * Get the singleton instance of the SensorDAO class.
     *
     * @return SensorDAO The singleton instance
     */
    public static function getInstance(): SensorDAO
    {
        if (self::$dao == null) {
            self::$dao = new SensorDAO();
        }
        return self::$dao;
    }

    /**
     * Retrieve all Sensor from the database.
     *
     * @return Sensor[] An array of Sensor objects
     */
    final public function findAll(): array
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "SELECT * FROM Sensors";
            $stmt = $dbc->query($query);
            $results = $stmt->fetchAll(\PDO::FETCH_CLASS, "model\Sensor");
            return $results;
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
        return [];
    }

    /**
     * Retrieve a Sensor by its ID.
     *
     * @param string $suid The ID of the Sensor to retrieve
     * @return Sensor|null The Sensor object
     */
    final public function findById(string $suid): ?Sensor
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "SELECT * FROM Sensors WHERE suid = :suid";
            $stmt = $dbc->prepare($query);
            $stmt->bindValue(":suid", $suid, \PDO::PARAM_STR);
            $stmt->execute();
            $results = $stmt->fetchAll(\PDO::FETCH_CLASS, "model\Sensor");
            return $results[0] ?? null;
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
        return null;
    }

    /**
     * Retrieve a Sensor by its User ID.
     *
     * @param string $uuid The ID of the User to retrieve
     * @return array An array of Sensor objects
     */
    final public function findByUserId(string $uuid): array
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "SELECT * FROM Sensors WHERE uuid = :uuid";
            $stmt = $dbc->prepare($query);
            $stmt->bindValue(":uuid", $uuid, \PDO::PARAM_STR);
            $stmt->execute();
            $results = $stmt->fetchAll(\PDO::FETCH_CLASS, "model\Sensor");
            return $results; 
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
        return []; 
    }

    /**
     * Insert a new Sensor into the database.
     *
     * @param Sensor $sensor The Sensor object to insert
     * @return void
     */
    final public function insert(Sensor $sensor): void
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            // prepare the SQL statement
            $query = "insert into Sensors (suid,longitude,latitude,altitude, uuid)
                  values (:suid,:longitude,:latitude,:altitude,:uuid)";
            $stmt = $dbc->prepare($query);

            // bind the parameters
            $stmt->bindValue(":suid", $sensor->suid, \PDO::PARAM_STR);
            $stmt->bindValue(":longitude", $sensor->longitude, \PDO::PARAM_STR);
            $stmt->bindValue(":latitude", $sensor->latitude, \PDO::PARAM_STR);
            $stmt->bindValue(":altitude", $sensor->altitude, \PDO::PARAM_STR);
            $stmt->bindValue(":uuid", $sensor->uuid, \PDO::PARAM_STR);
            
            // execute the prepared statement
            $stmt->execute();
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
    }

    /**
     * Delete a Sensor from the database.
     *
     * @param Sensor $sensor The Sensor object to delete
     * @return void
     */
    public function delete(Sensor $sensor): void
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            // prepare the SQL statement
            $query = "delete from Sensors where suid = :suid";
            $stmt = $dbc->prepare($query);

            // bind the parameters
            $stmt->bindValue(":suid", $sensor->suid, \PDO::PARAM_STR);

            // execute the prepared statement
            $stmt->execute();
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
    }

    /**
     * Update a Sensor in the database.
     *
     * @param Sensor $sensor The Sensor object to update
     * @return void
     */
    public function update(Sensor $sensor): void
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            // prepare the SQL statement
            $query = "update Sensors set longitude = :longitude, latitude = :latitude, altitude = :altitude, uuid = :uuid where suid = :suid";
            $stmt = $dbc->prepare($query);

            // bind the parameters
            $stmt->bindValue(":suid", $sensor->suid, \PDO::PARAM_STR);
            $stmt->bindValue(":longitude", $sensor->longitude, \PDO::PARAM_STR);
            $stmt->bindValue(":latitude", $sensor->latitude, \PDO::PARAM_STR);
            $stmt->bindValue(":altitude", $sensor->altitude, \PDO::PARAM_STR);
            $stmt->bindValue(":uuid", $sensor->uuid, \PDO::PARAM_STR);
            
            // execute the prepared statement
            $stmt->execute();
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
    }
}
?>