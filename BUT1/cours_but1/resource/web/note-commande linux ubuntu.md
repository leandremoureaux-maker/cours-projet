	cd = rentrer dans un fichier ex: cd /var/www/html
	mkdir = crée un répertoire
	touch = crée un fichier
	nano = éditer fichier



b-apache2.conf
 ![[Pasted image 20250920134415.png]]
 mon répetroire de stockage du site est dans /var/www/

le fichier apache2.conf a pour option
°la sécurité en général du site avec l'interdiction d'accès au site sauf /var/www,  /sur/share,  .htacces et .htpasswd

°la gestion des connexions avec KeepAlive et Timeout
°la gestion des logs en général les erreur d'accès par exemples 

c-VirtualHost
les VirtualHost serve a donner une adresse ou un port au serveur 

d-.htaccess
après mainte essaie tentative de correction et demande d'aide a plusieur camarade ou deuxième année je n'est pas réussi a faire marcher le mdp

![[Pasted image 20250920160154.png]]
![[Pasted image 20250920160212.png]]
après une dernière tentative de la commande service apache2 restart je n'est même plus accès a ma page 
![[Pasted image 20250920160606.png]]


3-l'emplacement des log est gérer par ErrorLog
l'erreur 404
l'erreur 403 
l'erreur 500
l'erreur syntax error
l'erreur module manquant
l'erreur ssl/tls

4-
![[Pasted image 20250920172101.png]]![[Pasted image 20250920172611.png]]
![[Pasted image 20250920172628.png]]
![[Pasted image 20250920172834.png]]
![[Pasted image 20250920172844.png]]



note commande sur arch: 

sudo systemctl start httpd      # Démarrer Apache
sudo systemctl stop httpd       # Arrêter Apache
sudo systemctl restart httpd    # Redémarrer Apache
sudo systemctl status httpd     # Voir l’état du service
sudo systemctl enable httpd     # Activer au démarrage
