<?php
/**
 * SensNet Web Application
 * sensor list controller
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace controllers;

require_once CONTROLLERS_DIR . "/Controller.php";
require_once MODEL_DIR . "/SensorDAO.php";

use model\SensorDAO;

class SensorListController extends Controller
{
    /**
     * Renders the view that list the user' sensors.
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
            $sensorDAO = SensorDAO::getInstance();
            $userSensors = $sensorDAO->findByUserId($_SESSION['UUID']); 
            $this->render("sensor_list", ["sensors" => $userSensors]); 
            
        }
    }
}
?>
