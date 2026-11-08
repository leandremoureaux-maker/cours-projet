
/** 
 * après plusieurs recherche la technique qui marche pour mon environement est celle ci
 * 
*/
import { Sequelize } from 'sequelize';
import { SqliteDialect } from "@sequelize/sqlite3";
import path from 'path';
import { fileURLToPath } from 'url';

// Reconstruire l'équivalent de __dirname pour les modules ES
const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const sequelize = new Sequelize({
    dialect: 'sqlite',
    // Pointe dynamiquement vers "sensnet.db" dans le même dossier que database.js
    storage: path.join(__dirname, 'sensnet.db'),
});

export default sequelize;