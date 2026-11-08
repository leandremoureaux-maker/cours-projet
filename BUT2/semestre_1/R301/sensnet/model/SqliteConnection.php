<?php
/**
 * SensNet Web Application
 * SqliteConnection
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace model;

use \PDO;
use \PDOException;

/**
 * SqliteConnection Class
 *
 * Provides a mechanism to connect to a SQLite database and ensures that
 * only one connection is established using the Singleton pattern.
 */
class SqliteConnection
{
    /** @var SqliteConnection|null $instance The singleton instance of the SqliteConnection class */
    private static ?SqliteConnection $instance = null;

    /** @var PDO $connection The PDO instance for the database connection */
    private $connection;

    /**
     * SqliteConnection constructor.
     *
     * Establishes a connection to the SQLite database.
     * Constructor is made private to enforce Singleton pattern.
     */
    private function __construct()
    {
        try {
            $this->connection = new PDO("sqlite:" . DB_FILE, null, null, [
                PDO::ATTR_PERSISTENT => true,
                PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION,
            ]);
        } catch (PDOException $e) {
            echo "Erreur de connexion: " . $e->getMessage();
        }
    }

    /**
     * Get the singleton instance of the SqliteConnection class.
     *
     * @return SqliteConnection The singleton instance
     */
    public static function getInstance(): SqliteConnection
    {
        if (self::$instance == null) {
            self::$instance = new SqliteConnection();
        }
        return self::$instance;
    }

    /**
     * Retrieve the PDO connection instance.
     *
     * @return PDO The PDO connection instance
     */
    public function getConnection(): PDO
    {
        return $this->connection;
    }
}
?>
