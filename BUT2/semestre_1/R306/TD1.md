ex 1)
la topologie physique est comment est fait le réseaux physiquement alors que la topologie logique et comment les messages sont distribuer au niveaux logique

ex 2 : b)

il y a tjr l'adresse mac l'envoie voilà comment B sais que le message lui est déstinée

ex 2 : c)

il n'y a pas de problème 

ex 3)
trame : 64 octets
débit : 10 Mbit/s
vitesse : 200 000 km/s
distance : 410 m

Ta = Tt+ Tp

Tt = taille/ débit = 64.8/10.10⁶ = 512/10.10⁶= 5,12.10⁻⁵s = 5,12 µs

Tp = distance / vitesse = 0,41/200000 = 2,05,10⁻⁶s = 2,05µs 

Ta = 51,2 + 2,05 = 53,25µs




ex3)
demande au service téléphonique de connection
service téléphonique affiche a bob qu'il a un appel


| evt                          | primitiv              | envit -> recep         | SDU    |
| ---------------------------- | --------------------- | ---------------------- | ------ |
| Alice appel bob              | CONNECT.request       | alice -> service N (A) |        |
| bob recoit appel             | CONNECT.indication    | (B) service N -> bob   |        |
| bob décroche                 | CONNECT.responce      | bob->service N (B)     |        |
| alice recoit la confirmation | CONNECT.confirmation  | service n->Alice       |        |
| Alice transmet invitation    | DATA.request          | alice -> serv N        | SDU(3) |
| bob reçoit invitation        | DATA.indication       | Serv N -> bob          | SDU(3) |
| bob répond                   | DATA.request          | bob->service N         | SDU(4) |
| alice reçoit                 | DATA.indication       | serv N -> Alice        | SDU(3) |
| alice indique 20h            | DATA.request          | alice -> serv N        | SDU(5) |
| bob reçoit                   | DATA.indication       | serv N -> bon          | SDU(5) |
| bob confirme                 | DATA.request          | bob -> serv N          | SDU(6) |
| alice reçoit                 | DATA.indication       | srv -> alice           | SDU(6) |
| Alice raccroche              | DISCONNECT.request    | Alice -> serv N        |        |
| bob est informé              | DISCONNECT.indication | serv N -> bob          |        |
