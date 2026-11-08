const express = require('express');
const router = express.Router();
const {UserModel, SensorModel} = require("sensnet-db");
const crypto = require('crypto');
const { default: User } = require('sensnet-db/UserModel');
var session = require('express-session');

router.get('/', function(req, res) {
    if(!session.userId){
        return res.redirect('/connect');
    }
    res.render('sensor_form');
});

router.post('/', async function(req, res) {
    const uuid = session.userId;
    if (req.body.long != null && req.body.lat != null && req.body.alt != null){
        
        if (req.body.long < -180 || req.body.long >180 || req.body.lat < -90 || req.body.lat > 90 || req.body.alt < 0 || req.body.alt > 3500) {
            return res.render("sensor_form", { error: "une des valeurs est trop grande ou trop petite." });
        }
        try {
            await SensorModel.create({
                suid: crypto.createHash('md5').update(Date.now() + uuid).digest('hex'),
                longitude: req.body.long,
                latitude: req.body.lat,
                altitude: req.body.alt,
                uuid: uuid
            });
            return res.redirect("sensors");
            
        } catch (error) {
            return res.render("sensor_form", { error: "Erreur lors de l'enregistrement du capteur.",error });
        }
    }else{
        return res.render("sensor_form", { error: "ne peux pas être null" });
    }
    return res.redirect("sensors");
});

module.exports = router;
