<?php
/**
 * SensNet Web Application
 * User disconnection controller
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace controllers;

require_once CONTROLLERS_DIR . "/Controller.php";


class DisconnectController extends Controller
{
    /**
     * Disconnectes the users, and renders the connection form
     * @param mixed $request The GET HTTP request
     * @return void
     */
    public function get($request): void
    {
        session_start();
        $_SESSION = array();
        header("location: /connect");
        session_destroy();
        
    }

   
}
?>
