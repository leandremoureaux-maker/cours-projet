<?php
/**
 * SensNet Web Application
 * Data DAO
 * 
 * @author Léandre MOUREAUX
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace model;
require_once MODEL_DIR . "/Data.php";
require_once MODEL_DIR . "/SqliteConnection.php";

use \PDOException;
use model\Data;
use model\SqliteConnection;

class DataDAO{
    private static ?DataDAO $dao = null;

    private function __construct()
    {
    }

    /**
     * Get the singleton instance of the DataDAO class.
     *
     * @return DataDAO The singleton instance
     */
    public static function getInstance(): DataDAO
    {
        if (self::$dao == null) {
            self::$dao = new DataDAO();
        }
        return self::$dao;
    }

    /**
     * Retrieve all Data from the database.
     *
     * @return Data[] An array of Data objects
     */
    final public function findAll(): array
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "SELECT * FROM Data";
            $stmt = $dbc->query($query);
            $results = $stmt->fetchAll(\PDO::FETCH_CLASS, "model\Data");
            return $results;
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
        return [];
    }

    /**
     * Retrieve a Data by its ID.
     *
     * @param int $id The ID of the Data to retrieve
     * @return Data|null The Data object
     */
    final public function findById(int $id): ?Data
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "SELECT * FROM Data WHERE id = :id";
            $stmt = $dbc->prepare($query);
            $stmt->bindValue(":id", $id, \PDO::PARAM_INT);
            $stmt->execute();
            $results = $stmt->fetchAll(\PDO::FETCH_CLASS, "model\Data");
            return $results[0] ?? null;
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
        return null;
    }

    /**
     * Retrieve a Data by its Sensor ID.
     *
     * @param string $suid The ID of the Sensor to retrieve
     * @return Data|null The Data object
     */
    final public function findBySensor(string $suid): ?Data
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "SELECT * FROM Data WHERE suid = :suid";
            $stmt = $dbc->prepare($query);
            $stmt->bindValue(":suid", $suid, \PDO::PARAM_STR);
            $stmt->execute();
            $results = $stmt->fetchAll(\PDO::FETCH_CLASS, "model\Data");
            return $results[0] ?? null;
        }catch (PDOException $e) {
            echo $e->getMessage();
        }
        return null;
    }

    /**
     * Insert a new Data into the database.
     *
     * @param Data $data The Data object to insert
     * @return void
     */
    final public function insert(Data $data): void
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            // prepare the SQL statement
            $query = "insert into Data (timestamp, suid, acceleration_x, acceleration_y, acceleration_z)
                  values (:timestamp, :suid, :acceleration_x, :acceleration_y, :acceleration_z)";
            $stmt = $dbc->prepare($query);

            // bind the parameters
            $stmt->bindValue(":timestamp", $data->timestamp, \PDO::PARAM_STR);
            $stmt->bindValue(":suid", $data->suid, \PDO::PARAM_STR);
            $stmt->bindValue(":acceleration_x", $data->acceleration_x, \PDO::PARAM_STR);
            $stmt->bindValue(":acceleration_y", $data->acceleration_y, \PDO::PARAM_STR);
            $stmt->bindValue(":acceleration_z", $data->acceleration_z, \PDO::PARAM_STR);
            
            // execute the prepared statement
            $stmt->execute();
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
    }

    /**
     * Delete a Data from the database.
     *
     * @param Data $data The Data object to delete
     * @return void
     */
    public function delete(Data $data): void
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            // prepare the SQL statement
            $query = "delete from Data where id = :id";
            $stmt = $dbc->prepare($query);

            // bind the parameters
            $stmt->bindValue(":id", $data->id, \PDO::PARAM_INT);

            // execute the prepared statement
            $stmt->execute();
            echo "\t\tsuppression réussi\n";
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
    }

    /**
     * Update a Data in the database.
     *
     * @param Data $data The Data object to update
     * @return void
     */
    public function update(Data $data): void
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "UPDATE Data SET timestamp = :timestamp, suid = :suid, acceleration_x = :acceleration_x, acceleration_y = :acceleration_y, acceleration_z = :acceleration_z where id = :id";
            $stmt = $dbc->prepare($query);
            
            $stmt->bindValue(":id", $data->__get("id"), \PDO::PARAM_INT); // ou $data->id selon ta classe
            $stmt->bindValue(":timestamp", $data->timestamp, \PDO::PARAM_STR);
            $stmt->bindValue(":suid", $data->suid, \PDO::PARAM_STR);
            $stmt->bindValue(":acceleration_x", $data->acceleration_x, \PDO::PARAM_STR);
            $stmt->bindValue(":acceleration_y", $data->acceleration_y, \PDO::PARAM_STR);
            $stmt->bindValue(":acceleration_z", $data->acceleration_z, \PDO::PARAM_STR);

            $stmt->execute();
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
    }
}
?>