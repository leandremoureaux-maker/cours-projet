const express = require('express');
const router = express.Router();
const {UserModel, SensorModel} = require("sensnet-db");
const session = require('express-session');

router.get('/', async function(req, res) {
    if (!session.userId) {
        return res.redirect('/connect');
    }
    try {
        const allSensors = await SensorModel.findAll();
        const mySensors = [];
        for (let i = 0; i < allSensors.length; i++) {
            if (allSensors[i].uuid === session.userId) {
                mySensors.push(allSensors[i]);
            }
        }
        console.log("Mes capteurs :", mySensors); 
        return res.render('sensors' , { sensors : mySensors }); 
    } catch (error) {
        console.error("Erreur lors de la récupération :", error);
        return res.render('sensors' , { sensors : [] }); 
    }
});

module.exports = router;