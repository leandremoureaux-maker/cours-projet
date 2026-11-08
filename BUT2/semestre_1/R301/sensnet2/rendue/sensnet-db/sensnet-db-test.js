import Sequelize from 'sequelize';
import User from './UserModel.js';
import Sensor from './SensorModel.js';
import Data from './DataModel.js';

const id = "ojfdefoidgu89";
const emailUser = "jeanmichel@gmail.com";
const idSens1 = "fhgfoirhg";
const idSens2 = "fdsbkjfl;kjslgtg";

// suprimer Data
await Data.destroy({ where: { suid: idSens1 } });
// suprimer Sensors
await Sensor.destroy({where:{suid:idSens1}});
await Sensor.destroy({where:{suid:idSens2}});
// suprimer User
await User.destroy({where:{uuid:id}});





console.log("-Insertion : \n")
console.log("-Users\n")
// création d'un User

const jeane = await User.create({
    uuid: id,
    last_name: "jean",
    first_name: "michel",
    email: emailUser,
    password: "djhkdsqjlfuhesqouf1"
});

// findAll Users
console.log("- findAll Users\n")
const users = await User.findAll();
console.log(users,"\n");

// findById Users
console.log("- findById Users\n")
const findByIdU = await User.findOne({where:{uuid:id}});
console.log(findByIdU,"\n");

// findByEmail Users
console.log("- findByEmail Users\n")
const findByEmailU = await User.findOne({where:{email:emailUser}});
console.log(findByEmailU,"\n");

// update Users
console.log("- update Users\n")
console.log("prénom avant  :",jeane.first_name,"\n")
jeane.first_name = "Jane";
console.log("prénom après  :",jeane.first_name,"\n")
await jeane.save();

// -------------------------------------------------------------------
console.log("-Sensor\n")
// création d'un sensor
const sens1 = await Sensor.create({
    suid: idSens1,
    longitude: "130",
    latitude: "60",
    altitude: "200",
    uuid: id
});
const sens2 = await Sensor.create({
    suid: idSens2,
    longitude: "131",
    latitude: "61",
    altitude: "201",
    uuid: id
});


// -------------------------------------------------------------------
console.log("-Data\n")
// création d'un Data
const data = await Data.create({
    timestamp: "2000-10-28T16:19:00",
    acceleration_x: 0.1,
    acceleration_y: 2.3,
    acceleration_z: 6.7,
    suid: idSens1
});

// findAll Data
console.log("- findAll Data\n")
const datas = await Data.findAll();
console.log(datas,"\n");

// findById Data
console.log("- findById Data\n")
const findByIdD = await Data.findOne({where:{suid:idSens1}});
console.log(findByIdD,"\n");

// update Data
console.log("- update Data\n")
console.log("prénom avant  :",data.acceleration_x,"\n")
data.acceleration_x = 0.34;
console.log("prénom après  :",data.acceleration_x,"\n")
await data.save();

