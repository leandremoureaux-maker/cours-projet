const express = require('express');
const router = express.Router();
const {UserModel} = require("sensnet-db");
const crypto = require('crypto');

router.get('/', function(req, res) {
  res.render('user_form_signin');
});

router.post('/', async function(req, res) {
    console.log(req.body);
    const currUser = await UserModel.findOne({ where: { email: req.body.email } });
    if (currUser != null) {
      return res.render("user_form_signin", { error: "Cet email est déjà utilisé" });
    }
    if (req.body.lastname != undefined && req.body.firstname != undefined && req.body.email != undefined && req.body.password != undefined) {
      
      if (!req.body.password || req.body.password.length < 8) {
        return res.render("user_form_signin", { error: "Mot de passe invalide" });
      }
      
      try {
          await UserModel.create({
            uuid: crypto.createHash('md5').update(req.body.email).digest('hex'),
            last_name: req.body.lastname,   
            first_name: req.body.firstname, 
            email: req.body.email,
            password: crypto.createHash('md5').update(req.body.password).digest('hex')
        });
      } catch (error) {
         console.error("Erreur base de données:", error);
         return res.render("user_form_signin", { error: "Erreur lors de l'enregistrement de l'utilisateur." });
      }
      
    } else {
      return res.render("user_form_signin", { error: "champs non remplis" });
    }
    
    return res.render("user_signin_valid");
});

module.exports = router;
