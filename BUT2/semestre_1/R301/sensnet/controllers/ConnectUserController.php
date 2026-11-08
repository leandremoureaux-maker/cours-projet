<?php
/**
 * SensNet Web Application
 * User connection controller
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace controllers;

require_once CONTROLLERS_DIR . "/Controller.php";
require_once MODEL_DIR . "/User.php";
require_once MODEL_DIR . "/UserDAO.php";

use controllers\Controller;
use model\User;
use model\UserDAO;

class ConnectController extends Controller
{
    /**
     * Renders the connection form
     * @param mixed $request The GET HTTP request
     * @return void
     */
    public function get($request): void
    {
        $this->render("connect_form", []);
    }

    /**
     * Checks the form parameters using method $this->test_input(). Checks if
     * the user exists, and if it not, renders a view indicating that the user
     * account does not exist. Otherwise, renders a view listing the sensors of
     * the user. DAO pattern must be used. 
     * 
     * @param mixed $request
     * @return void
     */
    public function post($request): void
    {
        if (session_status() === PHP_SESSION_NONE){
            session_start();
        }
        
        $UserDAO = UserDAO::getInstance();
        $login = $this->test_input($request["email"]);
        $pass = $this->test_input($request["password"]);
        
        if($UserDAO->findByemail($login) == null){
            $this->render("connection_error",["error" => ""]);
        }else{
            $hashedPass = password_hash($pass, PASSWORD_DEFAULT);
            if(!password_verify($hashedPass,PASSWORD_DEFAULT)){
                $user = $UserDAO->findByemail($login);
                $_SESSION['UUID'] = $user->__get('uuid');
                $this->render("sensor_list",[]);
                header("Location: /list_sensor");
            }else{
                $this->render("connection_error",["error" => ""]);
            }
        }
    }
}
?>
