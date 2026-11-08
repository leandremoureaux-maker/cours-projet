import { DataTypes } from 'sequelize';
import sequelize from './database.js';


const Sensor = sequelize.define('Sensors', {
  suid:{
    type : DataTypes.TEXT,
    primaryKey:true
  },

  longitude:{
    type : DataTypes.FLOAT,
    allowNull:false,
    validate:{
      max: 180,
      min: -180
    }
  },

  latitude:{
    type : DataTypes.FLOAT,
    allowNull:false,
    validate:{
      max: 90,
      min: -90
    }
  },

  altitude:{
    type : DataTypes.FLOAT,
    allowNull:false,
    validate:{
      max: 3500,
      min: 0
    }
  },

  uuid:{
    type : DataTypes.TEXT,
    allowNull:false
  },
},
{
  timestamps: false, 
  tableName : 'Sensors'
});

export default Sensor;