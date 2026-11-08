import { DataTypes } from 'sequelize';
import sequelize from './database.js';

const Data = sequelize.define('Data', {
  id:{
    type : DataTypes.INTEGER,
    primaryKey:true,
    autoIncrement: true
  },
  timestamp:{
    type : DataTypes.TEXT,
    primaryKey:true,
    validate:{
      is: {
        args: /^\d{4}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}$/
      }
    }
  },

  acceleration_x:{
    type : DataTypes.FLOAT,
    allowNull:false
  },

  acceleration_y:{
    type : DataTypes.FLOAT,
    allowNull:false
  },

  acceleration_z:{
    type : DataTypes.FLOAT,
    allowNull:false
  },

  suid:{
    type : DataTypes.TEXT,
    primaryKey:true
  },
}, 
{
  timestamps: false 
});



export default Data;

