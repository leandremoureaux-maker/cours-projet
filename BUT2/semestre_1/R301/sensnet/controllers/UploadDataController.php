<?php
/**
 * SensNet Web Application
 * Data upload controller
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace controllers;

require_once CONTROLLERS_DIR . "/Controller.php";
require_once MODEL_DIR . "/SensorDAO.php";
require_once MODEL_DIR . "/DataDAO.php";
require_once MODEL_DIR . "/Data.php";

use controllers\Controller;
use model\SensorDAO;
use model\DataDAO;
use model\Data;


class DataUploadController extends Controller
{
    
    /**
     * Process data and store them into the database
     * 
     * @param mixed $request
     * @return void
     */
    public function post($request): void
    {

        $suid = null;
        if (isset($_GET['suid'])) {
            $suid = $this->test_input($_GET['suid']);
        }
        if (empty($suid)) {
            echo "Erreur : Le paramètre SUID est manquant dans l'URL.";
            return;
        }
        if (session_status() === PHP_SESSION_NONE){
            session_start();
        }

        if (!isset($_SESSION['UUID'])) {
            echo "Erreur : Vous devez etre connecte pour envoyer des donnees.\n";
            return;
        }

        $timest= $this->test_input($request["timestamp"]);
        $acc_x = $this->test_input($request["acceleration_x"]);
        $acc_y = $this->test_input($request["acceleration_y"]);
        $acc_z= $this->test_input($request["acceleration_z"]);

        if(empty($timest) ||  empty($suid) || !preg_match('/^\d{4}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}$/',$timest)){
            echo "pas une bonne request\n";
        }else{
            $sensorDAO = SensorDAO::getInstance();
            if ($sensorDAO->findById($suid) == null){
                echo "le sensor n'existe pas\n";
            }else{
                $dataDAO = DataDAO::getInstance();
                $data = new Data();
                $data->init($timest, $suid, (float)$acc_x, (float)$acc_y, (float)$acc_z);
                
                $dataDAO->insert($data);
                echo "Donnees inserees avec succes\n";
            }
        }
        // validation of entries
        // render the proper view
    }
}
?>
