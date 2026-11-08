-- =============================================================================
-- SQL script to create the cadsa database (file cadsa.db)
-- author: Nicolas le Sommer
-- =============================================================================

-- =============================================================================
-- Database properties
-- =============================================================================
PRAGMA foreign_keys = ON; -- To enable foreign key constraints
PRAGMA encoding = 'UTF-8';

-- =============================================================================
-- Remove existing tables
-- =============================================================================
DROP TABLE IF EXISTS Data;
DROP TABLE IF EXISTS Sensors;
DROP TABLE IF EXISTS Users;

-- =============================================================================
-- Creation of tables
-- =============================================================================
CREATE TABLE IF NOT EXISTS Users(
uuid       TEXT   CONSTRAINT pk_user PRIMARY KEY,
last_name  TEXT   CONSTRAINT nn_user_last_name NOT NULL,
first_name TEXT   CONSTRAINT nn_user_first_name NOT NULL,
email      TEXT   CONSTRAINT nn_user_email NOT NULL
                  CONSTRAINT uq_user_email UNIQUE
                  CONSTRAINT ck_user_email CHECK (email LIKE '%_@_%._%'),
password   TEXT   CONSTRAINT nn_user_password NOT NULL
                  CONSTRAINT ck_user_password CHECK (length(password) > 8)
                     -- the format of the password is not checked here because it can be encrypted
);

CREATE TABLE IF NOT EXISTS Sensors(
suid       TEXT   CONSTRAINT pk_sensor PRIMARY KEY,
longitude  FLOAT  CONSTRAINT nn_sensor_longitude NOT NULL
                  CONSTRAINT ck_sensor_longitude CHECK (longitude BETWEEN -180 AND 180),
latitude   FLOAT  CONSTRAINT nn_sensor_latitude NOT NULL
                  CONSTRAINT ck_sensor_latitude CHECK (latitude BETWEEN -90 AND 90),
altitude   FLOAT  CONSTRAINT nn_sensor_altitude NOT NULL
                  CONSTRAINT ck_sensor_altitude CHECK (altitude BETWEEN 0 AND 3500),
uuid       TEXT   CONSTRAINT nn_sensor_uuid NOT NULL,
                  CONSTRAINT fk_sensor_user FOREIGN KEY(uuid) REFERENCES Users(uuid)
);

CREATE TABLE IF NOT EXISTS Data(
id              INTEGER CONSTRAINT pk_data PRIMARY KEY AUTOINCREMENT,
timestamp       TEXT    CONSTRAINT nn_data_time NOT NULL
                        CONSTRAINT ck_data_time CHECK (timestamp LIKE '____-__-__T__:__:__'),
acceleration_x  FLOAT   CONSTRAINT nn_data_x,
acceleration_y  FLOAT   CONSTRAINT nn_data_Y,
acceleration_z  FLOAT   CONSTRAINT nn_data_z,
suid            TEXT    CONSTRAINT nn_data_suid NOT NULL,
                        CONSTRAINT fk_data_sensor FOREIGN KEY(suid) REFERENCES Sensors(suid)
);
