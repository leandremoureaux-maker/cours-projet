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

class AddUserController extends Controller
{
     /**
     * Renders the signin form
     * @param mixed $request The GET HTTP request
     * @return void
     */
    public function get($request): void
    {
        $this->render("user_form",[]);
    }

    /**
     * Checks the form parameters using method $this->test_input(). Checks if
     * the user already exists, and if it not, adds the user in the database
     * using the DAO pattern. Renders the proper view.
     * 
     * @param mixed $request
     * @return void
     */
    public function post($request): void
    {
        $fn = $this->test_input($request["firstname"]);
        $ln = $this->test_input($request["lastname"]);
        $email = $this->test_input($request["email"]);
        $pass = $this->test_input($request["password"]);

        if (empty($fn) || empty($ln) || empty($email) || !filter_var($email, FILTER_VALIDATE_EMAIL) || empty($pass) || strlen($pass) < 8) { 
            $this->render("user_registration_error", ["error" => "Tous les champs doivent être remplis et valides."]);
        } else {
            $UserDAO = UserDAO::getInstance();
            if ($UserDAO->findByEmail($email) != null) {
                $this->render("user_registration_error", ["error" => "Cet email est déjà utilisé."]);
            } else {
                $hashedPass = password_hash($pass, PASSWORD_DEFAULT);
                $user = new User();
                $user->init(uniqid(), $fn, $ln, $email, $hashedPass);
                $UserDAO->insert($user);
                $this->render("user_registration_sucess", ["uuid" => $user->uuid]);
            }
        }
    }
}

?>

