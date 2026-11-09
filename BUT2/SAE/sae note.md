

API REST : le rest dans ici veux dire REpresentational State Transfert qui est une architecture permettant a des applications de communiquer par le WEB de mannière simple et standardisée

ici HTTP est souvent utiliser avec ces méthodes POST GET 



`cargo` (le gestionnaire de projet/paquets de Rust),
`tokio` programmation asynchrone via l'environnement d'exécution 

**Couche Réseau** : Utilisez un framework web moderne comme `axum` ou `actix-web` pour écouter le trafic réseau. La bibliothèque `serde` s'occupera de traduire automatiquement le texte JSON entrant en structures de données Rust validées.

**Couche Système** : Utilisez le module natif `std::process::Command` pour invoquer l'OS en arrière-plan. Lorsqu'une requête de création d'utilisateur arrive, votre code Rust appellera les utilitaires du système (comme `useradd`, `systemctl`, ou `apt/pacman`) de manière programmatique.

**Couche de Concurrence** : Parce qu'un serveur web traite plusieurs requêtes simultanément, si vous devez stocker un état en mémoire, vous devrez utiliser des structures de partage sécurisées spécifiques à Rust comme `Arc` et `Mutex`.


le DAEMON devras avoir les droit sudoers (donc être éxécuter en tant que sudo)

authentification vant éxécution de la requête HTTP reçus