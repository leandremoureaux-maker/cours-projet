

# SSH :
ssh est un protocole de communication sécuriser grace a sont chiffrement de bout en bout. il possède une grande faciliter d'implémentation
#### point fort : 
- automatisation sans agent : 
	ssh est un bonne outils pour l'automatisation avec l'envoie de scripts, mise a jours des logiciel ou modifier certain fichier de configuration sur plusieurs postes distinct et tout cela sans a avoir d'installer un logiciel spécifique sur chaque poste
- architecture en rebond : 
	permet de ce connecter au poste final grace au transfet d'agent ssh ce qui fait que l'admin peux ce connecter a une machine final sans avoir a copier ça clé secrète sur le serveur de gestion
- centralisation des flux et de l'audit :
	en forçant les utilisateurs (admin) a passer par ce serveur ssh unique, cela simplifie la surveillance du réseaux pour une potentiel configuration de logguer.
- port tunneling : 
	permet la redirection d'un port d'un port d'une machine a un autre (une forme de proxy).

#### point faible : 
-  je ne vois pas de point faible actuellement 


# Telnet : 
telnet est un protocole de communication en ligne de texte (tout cela en claire sans chiffrage)

(communication de base donc pas ce qu'on recherche mieux vaux privillégier ssh)
#### point fort : 
- comme ssh automatisation sans agent.

#### point faible
 
- aucune sécuriter:
	mots de passe et autre info en écrite en claire si durant la communication.

- pas d'architecture en rebond.

- pas de port tunneling.


# Java : 
language de programmation orienter objet étant baser sur le C et C++.

#### point fort:
- bonne maitrise du java de l'entièreter du groupe 

- extrèmement documenter

- grand nombre de librairie

- encore utiliser ajd

#### point faible : 
- assez lent par rapport a d'autre language

- un peux gourmant en ressource








----------------------------------
server : 
reverse proxy : 
- Ngnix
	- compatible avec plein d'OS
	- fait le pont entre le client et la redirection vers le serveur (ce qu'on veux)
- caddy
	- fait le pont entre le client et la redirection vers le serveur 
- Traefix
	- fait le pont entre le client et la redirection vers le serveur 
- HaProxy
	- fait le pont entre le client et la redirection vers le serveur 
	- (trop puissant car conçus pour géré des millions de requête a la seconde avec faible conço de cpu)
les 4 solutions pouront être enviseagable car nous fournirons un fichier de config potentiel pour ces 4 la 


bdd : 
- MySQL
	- bonne intégration avec du web
	- légé et rapide 
	- grande commu (bcp de documentation)
- oracleSQL
	- support et soutien de l'entreprise
	- séucritée et fiabiliter de haut niveaux

je pense que nous allons utiliser MySQL



client : 
usage via cli : 
- c
	- procédurale
	- très rapide et léger
	- très bas niveaux (gestions de la mémoire a faire)
	- compatibilité de compilation sur énormément de système d'exploitation sans réécriture du code nécessaire
- java
	- orienter objet
	- plusieurs librairies utiles
	- très doccumenter
	- bonne connaissances du language par l'entièretée du groupe 
	- gestion de la mémoire automatique
	- multithreading intégré
	- rétrocompatibilité
- python
	- procédurale (orienter objet possible)
	- beaucoup de librairies utiles 
	- simple d'utilisation
	- polyvalent
