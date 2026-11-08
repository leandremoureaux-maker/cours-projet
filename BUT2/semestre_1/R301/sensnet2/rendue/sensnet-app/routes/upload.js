// Ne marche pas 

const express = require('express');
const router = express.Router();
const {DataModel, SensorModel} = require("sensnet-db");
const crypto = require('crypto');
var path = require('path');
const formidable = require('formidable'); 
const session = require('express-session');

router.post('/', async function(req, res) {
    if (!session.userId){
        return res.status(401).send('Unauthorized\n');
    }else{
        const uploadDir = path('../uploads');
        console.log(uploadDir);
        const form = new formidable.IncomingForm();
        form.parse(req, async (err, fields, files) => {
            console.log(files[O]);
            if (err){
                next(err);
                return res.status(404).send('Not Found');
            }
        });

    }
});

module.exports = router;
