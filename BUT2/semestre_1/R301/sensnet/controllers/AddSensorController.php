<?php
/**
 * SensNet Web Application
 * Add sensor controller
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace controllers;

require_once CONTROLLERS_DIR . "/Controller.php";
require_once MODEL_DIR . "/Sensor.php";
require_once MODEL_DIR . "/SensorDAO.php";

use controllers\Controller;
use model\Sensor;
use model\SensorDAO;

class AddSensorController extends Controller
{
    /**
     * Renders the Web form to register a new sensor
     * @param mixed $request The GET HTTP request
     * @return void
     */
    public function get($request): void
    {
        if (session_status() === PHP_SESSION_NONE){
            session_start();
        }
        if (!isset($_SESSION['UUID'])) {
            $this->render("connect_form", []);
        } else {
            $this->render("add_sensor", []); 
        }
        
    }

    /**
     * Registers a new sensor and renders the proper view. 
     * 
     * @param mixed $request
     * @return void
     */
    public function post($request): void
    {
        if (session_status() === PHP_SESSION_NONE){
            session_start();
        }
        $suid = $this->test_input($request["suid"]);
        $long = $this->test_input($request["long"]);
        $lat = $this->test_input($request["lat"]);
        $alt = $this->test_input($request["alt"]);


        if (empty($suid) || empty($lat) || empty($long) || $long <= -180 || $long > 180 || $lat <= -90 || $lat > 90 || $alt <= 0 || $alt > 3500){
            $this->render("add_sensor_error",["error" => "Tous les champs doivent être remplis et valides."]);
        }else{
            $SensorDAO = SensorDAO::getInstance();
            if($SensorDAO->findById($suid) != null){
                $this->render("add_sensor_error",["error" => "ce sensor éxiste déja."]);
            }else{
                $sensor = new Sensor();
                $sensor->init($suid,$long,$lat,$alt,$_SESSION['UUID']);
                $SensorDAO->insert($sensor);
                $userSensors = $SensorDAO->findByUserId($_SESSION['UUID']);
                $this->render("sensor_list", ["sensors" => $userSensors]);
                // pas sur du droit de l'utilisation
                header("Location: /list_sensor");
            }
        }
    }
}
?>
