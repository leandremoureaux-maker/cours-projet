<?php
/**
 * SensNet Web Application
 * User entity
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace model;
use \Exception;


class User
{
    private string $uuid;
    private string $first_name;
    private string $last_name;
    private string $email;
    private string $password;

    public function __construct()
    {
    }

    public function init(string $uuid,string $fn,string $ln,string $e,string $p): void {
        $this->__set('uuid', $uuid);
        $this->first_name = $fn;
        $this->last_name = $ln;
        $this->email = $e;
        $this->password = $p;
    }

    public function __get(string $name): mixed
    {
        switch ($name) {
            case "uuid":
                return $this->uuid;
            case "first_name":
                return $this->first_name;
            case "last_name":
                return $this->last_name;
            case "email":
                return $this->email;
            case "password":
                return $this->password;
        }
        throw new Exception("Property $name does not exist !");
    }

    public function __set(string $name, mixed $value): void
    {
        switch ($name) {
        case "uuid":
            if (isset($value) && !empty($value)) {
                $this->uuid = $value;
                break;
            }
            throw new Exception("Property $name is not correctly initialized !");
        case "first_name":
            if (isset($value) && !empty($value) && ctype_alpha($value) && strlen($value)>=2 && strlen($value)<=100) {
                $this->first_name = $value;
                break;
            }
            throw new Exception("Property $name is not correctly initialized !");
        case "last_name":
            if (isset($value) && !empty($value) && ctype_alpha($value)&& strlen($value)>=2 && strlen($value)<=100) {
                $this->last_name = $value;
                break;
            }
            throw new Exception("Property $name is not correctly initialized !");
        case "email":
            if (isset($value) && !empty($value) && ctype_alpha($value) && filter_var($value, FILTER_VALIDATE_EMAIL)) {
                $this->email = $value;
                break;
            }
            throw new Exception("Property $name is not correctly initialized !");
        case "password":
            if (isset($value) && !empty($value) && strlen($value)>=2 && strlen($value)<=100) {
                $this->password = $value;
                break;
            }
            throw new Exception("Property $name is not correctly initialized !");
        default:
            throw new Exception("Property $name does not exist !");
        }
    }

    public function __toString(): string
    {
        return "User(uuid:$this->uuid, first name: $this->first_name, last name: $this->last_name, email: $this->email, password: $this->password)";
    }

    
}
?>
