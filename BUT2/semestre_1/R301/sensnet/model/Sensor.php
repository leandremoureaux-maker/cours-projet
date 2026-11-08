<?php
namespace model;
use \Exception;

class Sensor {
    private string $suid;
    private float $longitude;
    private float $latitude;
    private int $altitude;
    private string $uuid; 
    
    public function __construct() {
    }

    public function init(string $suid, float $lo, float $la, int $alt, string $uuid): void {
        $this->__set('suid', $suid);
        $this->__set('longitude', $lo);
        $this->__set('latitude', $la);
        $this->__set('altitude', $alt);
        $this->__set('uuid', $uuid);
    }

    public function __get(string $name): mixed {
        switch ($name) {
            case "suid":
                return $this->suid;
            case "longitude":
                return $this->longitude;
            case "latitude":
                return $this->latitude;
            case "altitude":
                return $this->altitude;
            case "uuid":
                return $this->uuid;
        }
        throw new Exception("Property $name does not exist !");
    }

    public function __set(string $name, mixed $value): void {
        switch ($name) {
            case "suid":
                if (isset($value) && !empty($value)) {
                    $this->suid = $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            case "longitude":
                if (isset($value) && is_numeric($value) && $value >= -180 && $value <= 180) {
                    $this->longitude = (float) $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            case "latitude":
                if (isset($value) && is_numeric($value) && $value >= -90 && $value <= 90) {
                    $this->latitude = (float) $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            case "altitude":
                if (isset($value) && is_numeric($value) && $value >= 0 && $value <= 3500) {
                    $this->altitude = (int) $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            case "uuid":
                if (isset($value) && !empty($value)) {
                    $this->uuid = $value;
                    break;
                }
                throw new Exception("Property $name is not correctly initialized !");
                
            default:
                throw new Exception("Property $name does not exist !");
        }
    }

    public function __toString(): string {
        return "Sensor(suid: $this->suid, longitude: $this->longitude, latitude: $this->latitude, altitude: $this->altitude, uuid: $this->uuid)";
    }
}
?>