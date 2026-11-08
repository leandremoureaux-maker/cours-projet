
							-> trouverNoeud -> theN
- boolealn supprimer (E cle)
							->private void supprimper (Noed theN) -> 3 cas
- void afficher Arbre()
- public ArbreBinaire<E,T> cloner() - > récursif
- int calculerH(Noeud theN) -> récursif (3 lignes)
- boolean estAVL()


bloquer le thread pour les test : 

monArbre.afficherArbre();
try{
	thread.sleep(3000); // tps en ms
}catch (throwable t){

}