const express = require('express');
const router = express.Router();
const {UserModel} = require("sensnet-db");
const crypto = require('crypto');
var session = require('express-session');
router.get('/', function(req, res) {
    if(session.userId){
        return res.redirect('/sensors');
    }
    res.render('connect_form');
});

router.post('/', async function(req, res) {
    if (session.userId){
        return res.redirect('/sensors')
    }
    if (req.body.email != undefined && req.body.password != undefined){
        const currUser = await UserModel.findOne({ where: { email: req.body.email } });
        console.log(currUser);
        if (currUser){
            const hashedPassword  = crypto.createHash('md5').update(req.body.password).digest('hex');
            const currPass = currUser.password;
            if (hashedPassword == currPass){
                session.userId = currUser.uuid;
                res.redirect("/sensors", )
            }else{
                return res.render("connect_form", { error: "le mots de passe est incorrecte" });
            }
        }else{
            return res.render("connect_form", { error: "l'utilisateur n'éxiste pas" });
        }
    }else{

    }
    
});

module.exports = router;
