<?php
/**
 * SensNet Web Application
 * main/default controller
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
namespace controllers;

require_once CONTROLLERS_DIR . "/Controller.php";
use controllers\Controller;

class MainController extends Controller
{
    public function get($request): void
    {
        $this->render("main", []);
    }
}
?>
