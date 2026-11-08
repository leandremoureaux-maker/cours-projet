const express = require('express');
const router = express.Router();
const {UserModel} = require("sensnet-db");
var session = require('express-session');

router.get('/', function(req, res) {
    console.log("session : ",session);
    if(session){
        session.userId = undefined;
    }
    res.redirect('/');
});
module.exports = router;
