p
verifTab () : 
```java
boolean verifTab (int[] leTab, int nbElem){
		boolean rep = false;
		if (leTab != null){
			if(nbElem>0 && nbElem<leTab.length ){
			rep = true;
			}else{
			System.err.println("verifTab"+"erreur: nb element incorrecte");
			}
		}else{
			Systel.err.println("verifTab"+"erreur : tab inexistant");
		}
		return rep;
		
}
```

testVerifTab () :
```java
void testCasVerifTab (int[] tab , int nbElem, boolean result){
	boolean resExe = verifTab(tab, nbElem);
	if (resExe == result){
		System.out.println("test OK");
	}else{
		System.err.println("test Echoue");
	}
}
```

testCasVerifTab () : 
```java
void testVerifTab (){
	int[] tab;
	int nbElem;
	System.out.println("");
}

```


td/tp:

pour chaque fonction: 
1 - fonction demandée : 
	(verifTab,max, ...)

2 - Methode de Test unitaire
	void testNomMethode ()
			*(elle appeleras plusieurs fois testCas)*

3- Methode testCasNomMethod
		même arametres que la fonctions
			+le resultat attendu
		tester un cas et affiche ok ou echec



// Affichage de l’explication courte de l’erreur précédé du nom de la méthode dans laquelle se // produit l’erreur 

System.err.println ( "Nom de la méthode" + "Explication courte de l’erreur" ) ;


cd /home/sandyuu/cours_général/cours_but1/resource/dev/R1.01.P2/TPs/TP_SimplesTableau/WS

javac -d ../class ../src/SimplesTableau.java
java Start SimplesTableau