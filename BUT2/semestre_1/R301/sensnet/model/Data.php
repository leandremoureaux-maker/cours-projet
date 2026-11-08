<?php
namespace model;
use \Exception;

class Data {
    private ?int $id = null;
    private string $timestamp;
    private string $suid;
    private float $acceleration_x;
    private float $acceleration_y;
    private float $acceleration_z; 
    public function __construct() {
    }

    public function init(string $timest, string $suid, float $accel_x, float $accel_y, float $accel_z): void {
        $this->__set('timestamp', $timest);
        $this->__set('suid', $suid);
        $this->__set('acceleration_x', $accel_x);
        $this->__set('acceleration_y', $accel_y);
        $this->__set('acceleration_z', $accel_z);
    }

    public function __get(string $name): mixed {
        switch ($name) {
            case "id":
                return $this->id;
            case "timestamp":
                return $this->timestamp;
            case "suid":
                return $this->suid;
            case "acceleration_x":
                return $this->acceleration_x;
            case "acceleration_y":
                return $this->acceleration_y;
            case "acceleration_z":
                return $this->acceleration_z;
        }
        throw new Exception("Property $name does not exist !");
    }

    public function __set(string $name, mixed $value): void {
        switch ($name) {
            case "timestamp":
                if (isset($value) && !empty($value)) {
                    $this->timestamp = $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            case "suid":
                if (isset($value) && !empty($value)&& strlen($value) >= 5 && strlen($value)<=100) {
                    $this->suid = $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            case "acceleration_x":
                if (isset($value) && is_numeric($value)) {
                    $this->acceleration_x = (float) $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            case "acceleration_y":
                if (isset($value) && is_numeric($value)) {
                    $this->acceleration_y = (float) $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            case "acceleration_z":
                if (isset($value) && is_numeric($value)) {
                    $this->acceleration_z = (float) $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            default:
                throw new Exception("Property $name does not exist !");
        }
    }

    public function __toString(): string {
        return "Data(timestamp: $this->timestamp, suid: $this->suid, acceleration_x: $this->acceleration_x, acceleration_y: $this->acceleration_y, acceleration_z: $this->acceleration_z)";
    }
}
?>