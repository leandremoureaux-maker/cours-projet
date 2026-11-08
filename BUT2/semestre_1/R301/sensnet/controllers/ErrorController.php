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
use controllers\Controller;

class ErrorController extends Controller
{
    public function get($request): void
    {
        $this->render("error", []);
    }
}

?>
