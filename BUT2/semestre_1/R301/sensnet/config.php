<?php
const DB_FILE = __ROOT__ . "/db/sensnet.db";
const VIEWS_DIR = __ROOT__ . "/views";
const CONTROLLERS_DIR = __ROOT__ . "/controllers";
const UTILS_DIR = __ROOT__ . "/utils";
const TESTS_DIR = __ROOT__ . "/tests";
const STATIC_DIR = __ROOT__ . "/static";
const MODEL_DIR = __ROOT__ . "/model";
const DEBUG = true;

// routes and sub-controllers
const ROUTES=[
    ['signin', 'AddUserController'],
    ['connect','ConnectUserController'],
    ['disconnect','DisconnectUserController'],
    ['add_sensor','AddSensorController'],
    ['list_sensor','SensorListController'],
    ['upload','UploadDataController']
];
?>
