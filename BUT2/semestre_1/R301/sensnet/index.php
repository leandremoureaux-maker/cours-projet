<?php
/**
 * CADSA Web Application
 * Entry point of the application
 * 
 * @author Nicolas Le Sommer (nicolas.le-sommer@univ-ubs.fr)
 * @version 1.0
 * @copyright Université Bretagne Sud
 */
declare(strict_types=1);
define("__ROOT__", __DIR__);

// Configuration file
require_once __ROOT__ . "/config.php";

if (DEBUG) {
    ini_set("display_errors", "On");
    error_reporting(E_ALL);
}
// ApplicationController
require_once CONTROLLERS_DIR . "/ApplicationController.php";
use controllers\ApplicationController;


// Add routes defined in config.php
foreach(ROUTES as [$path,$controller]){
    $ctl = CONTROLLERS_DIR . "/".$controller.".php";
    ApplicationController::getInstance()->addRoute($path, $ctl);
}


// Process the request
ApplicationController::getInstance()->process();



// require_once __ROOT__ . "/model/User.php"; // test class user
// use model\User;
// $user = new User("chocolat17","jean","michelle","Jeanmichelle@gmail.com","michelle12?");
// echo $user->__toString();


?>
