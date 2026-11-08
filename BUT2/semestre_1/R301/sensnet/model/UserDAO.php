<?php
/**
 * SensNet Web Application
 * User DAO
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace model;
require_once MODEL_DIR . "/User.php";
require_once MODEL_DIR . "/SqliteConnection.php";

use \PDOException;
use model\User;
use model\SqliteConnection;

class UserDAO
{
    private static ?UserDAO $dao = null;

    private function __construct()
    {
    }

    /**
     * Get the singleton instance of the UserDAO class.
     *
     * @return UserDAO The singleton instance
     */
    public static function getInstance(): UserDAO
    {
        if (self::$dao == null) {
            self::$dao = new UserDAO();
        }
        return self::$dao;
    }

    /**
     * Retrieve all Users from the database.
     *
     * @return User[] An array of User objects
     */
    final public function findAll(): array
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "SELECT * FROM Users";
            $stmt = $dbc->query($query);
            $results = $stmt->fetchAll(\PDO::FETCH_CLASS, "model\User");
            return $results;
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
        return [];
    }

    /**
     * Retrieve a User by its ID.
     *
     * @param String $uuid The ID of the User to retrieve
     * @return User|null The User object or null if not found // MODIFICATION : Mise à jour de la doc
     */
    final public function findById(string $uuid): ?User 
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "SELECT * FROM Users WHERE uuid = :uuid";
            $stmt = $dbc->prepare($query);
            $stmt->bindValue(":uuid", $uuid, \PDO::PARAM_STR);
            $stmt->execute();
            $results = $stmt->fetchAll(\PDO::FETCH_CLASS, "model\User");
            return $results[0] ?? null; 
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
        return null;
    }

    /**
     * Retrieve a User by its email.
     *
     * @param string $user_email The ID of the User to retrieve
     * @return User|null The User object or null if not found // MODIFICATION : Mise à jour de la doc
     */
    final public function findByEmail(string $user_email): ?User 
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            $query = "SELECT * FROM Users WHERE email = :user_email";
            $stmt = $dbc->prepare($query);
            $stmt->bindValue(":user_email", $user_email, \PDO::PARAM_STR); 
            $stmt->execute();
            $results = $stmt->fetchAll(\PDO::FETCH_CLASS, "model\User");
            return $results[0] ?? null;
        }catch (PDOException $e) {
            echo $e->getMessage();
        }
        return null;
    }

      

    /**
     * Insert a new User into the database.
     *
     * @param User $user The User object to insert
     * @return void
     */
    final public function insert(User $user): void
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            // prepare the SQL statement
            $query = "insert into Users (uuid, first_name, last_name, email, password)
                  values (:uuid, :first_name, :last_name, :email, :password)";
            $stmt = $dbc->prepare($query);

            // bind the parameters
            $stmt->bindValue(":uuid", $user->uuid, \PDO::PARAM_STR);
            $stmt->bindValue(":email", $user->email, \PDO::PARAM_STR);
            $stmt->bindValue(":password", $user->password, \PDO::PARAM_STR);
            $stmt->bindValue(":first_name", $user->first_name, \PDO::PARAM_STR);
            $stmt->bindValue(":last_name", $user->last_name, \PDO::PARAM_STR);
            
            // execute the prepared statement
            $stmt->execute();
            echo "\t\tinsertion réussi\n";
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
    }

    /**
     * Delete a User from the database.
     *
     * @param User $user The User object to delete
     * @return void
     */
    public function delete(User $user): void
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            // prepare the SQL statement
            $query = "delete from Users where uuid = :uuid";
            $stmt = $dbc->prepare($query);

            // bind the parameters
            $stmt->bindValue(":uuid", $user->uuid, \PDO::PARAM_STR);

            // execute the prepared statement
            $stmt->execute();
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
    }

    /**
     * Update a User in the database.
     *
     * @param User $user The User object to update
     * @return void
     */
    public function update(User $user): void
    {
        try {
            $dbc = SqliteConnection::getInstance()->getConnection();
            // prepare the SQL statement
            // MODIFICATION : Remplacement du point-virgule ';' par une virgule ',' après :last_name
            $query = "update Users set first_name = :first_name, last_name = :last_name, email = :email, password = :password where uuid = :uuid";
            $stmt = $dbc->prepare($query);

            // bind the parameters
            $stmt->bindValue(":uuid", $user->uuid, \PDO::PARAM_STR);
            $stmt->bindValue(":email", $user->email, \PDO::PARAM_STR);
            $stmt->bindValue(":password", $user->password, \PDO::PARAM_STR);
            $stmt->bindValue(":first_name", $user->first_name, \PDO::PARAM_STR);
            $stmt->bindValue(":last_name", $user->last_name, \PDO::PARAM_STR);
            
            // execute the prepared statement
            $stmt->execute();
        } catch (PDOException $e) {
            echo $e->getMessage();
        }
    }
}

?>