import { DataTypes } from 'sequelize';
import sequelize from './database.js';

const User = sequelize.define('Users', {
  uuid:{
    type : DataTypes.TEXT,
    primaryKey:true
  },

  last_name:{
    type : DataTypes.TEXT,
    allowNull:false
  },

  first_name:{
    type : DataTypes.TEXT,
    allowNull:false
  },

  email: {
    type : DataTypes.TEXT,
    allowNull:false,
    unique:true,
    validate:{
        isEmail: true
    }
  },

  password : {
    type : DataTypes.TEXT,
    allowNull:false,
    validate:{
      len: [9,100]
    }
  }
  
},
{
      timestamps: false 
  }
);

export default User;