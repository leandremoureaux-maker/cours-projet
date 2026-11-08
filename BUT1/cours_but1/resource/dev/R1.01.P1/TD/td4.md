ex-2:

```java
int[]saisirTableau(int lg){
	int[]res = New int [lg];
	
	for (int=i=0; i<lg;i++){
		res[i]=SimpleInput.get.Int("conetenue de la case"+i+"?")
	}
	return res;
}

```

```java
void affichageTableau(int[]valeurs){
	for (inti=0; i<valeurs.length; i++){
			System.out.print("\t"+valeurs[i]);
	}
	system.out.println();
}
```

```java
class SaisirEtAfficher{
	void principal () {
		int[] valeurs1 = saisirTableau(8);
		system.out.println("tableausaisi");
		int[] valeurs2 = saisirTableau(10);
		system.out.println("tableausaisi");
		system.out.print("contenue");
		afficherTableau(valeurs1);
		system.out.print("contenue");
		afficherTableau(valeurs2);
		int[] valeurs3 = saisirTableau(12);
		afficherTableau(valeurs3);
	}
	int[]saisirTableau(intlg){...}
	int[]affichesTableau(int[]valeurs){...}
}
```
avantages:
	principal() + court
	+lisible
	-répetition
	debuggage simplifié
	découpage facilité en sous-problème.
	réutilisation possible du code.

ex-3:
```java
/**
* calcule la valeurs de la combinaision n et k
* @author L.Moureaux
*/
class factorieletcombinaison{
	void principal() {
		
	}
	
	/**
	* calcule la factorielle du 
	* @author L.Moureaux
	*/
	int factoriel(int n){
		int total = 1;
		for(int i=1;i<=n;i++){
			total=total*i;
		}
		return total;
	}
	/**
	* calcule la factorielle du 
	* @author L.Moureaux
	* @param n cardinalité de l’ensemble 
	* @param k nombre d’éléments dans n avec 0<=k<=n 
	* @return nombre de combinaisons de k parmi n 
	*/ 
	int combinaison(int n, int k){
		return factoriel (n) / (factorielle(k)*factoriel(n-k));
	}
}

```