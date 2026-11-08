**Nom:** Moureaux
**Prénom:** Léandre
**Groupe:** c2

## exo-1:
_Code :_
```java
/**
 * multiplie maVar par 2
 * @author Léandre Moureaux
 */
class Exo1{
	void principal(){
		int maVar;
		maVar = SimpleInput.getInt ("maVar = ");
		maVar = maVar * 2;
		System.out.println ("maVar * 2 = "+ maVar);
	}
}

```

_Réponse rédigée exo-1:_
``` 
maVar = 1
mVar * 2 = 2


------------------
(program exited with code: 0)
press return to continue
```

## exo-2:
_Code :_
```java
/*
 * regarder lequelle entier est le plus grand parmis ceux que l'on a choisi
 * @author Léandre Moureaux 
 */
public class Exo2 {
	void principal(){
		
		int val1,val2;
		int val3;
		
		val1 = SimpleInput.getInt("Premier entier : ");
		val2 = SimpleInput.getInt("Deuxième entier : ");
		val3 = SimpleInput.getInt("Troisième entier : ");
		
		if (val1 < val3 && val2 < val3){
			System.out.println("le troisième entier " + val3 + " est le plus grand.");
		} else if (val1 < val2 && val3 < val2) {
			System.out.println("le deuxième entier " + val2 + " est le plus grand.");
		} else if (val2 < val1 && val3 < val1){
			System.out.println("le premier entier " + val1 + " est le plus grand.");
		}
	}
}

```

_Réponse rédigée exo-2:_
```
Premier entier : 8
Deuxième entier : 727
Troisième entier : 420
le deuxième entier 727 est le plus grand


------------------
(program exited with code: 0)
press return to continue
```

## Exo-3:
_Code :_
```java
/*
 * calcul l'aire et le périmètre d'un cercle
 * @author L. Moureaux
 */
 
public class Exo3 {
	void principal(){
		
		double aire;
		double perimetre;
		int rayon ;
		double pi = 3.14 ;
		
		rayon = SimpleInput.getInt("quelle rayon choisi tu:");
		aire = pi * Math.pow(rayon,2);
		perimetre = 2 * pi * rayon;
		System.out.println("le périmètre du cercle est de :"+ perimetre);
		System.out.println("l'aire du cercle est de :"+ aire);
	}
}

```


_Réponse rédigée exo-3:_
```
-exécution 1:
quelle rayon choisi tu:3
le périèmte du cercle est de 18.84
l'aire du cercle est de 28.26


------------------
(program exited with code: 0)
press return to continue

-éxécution 2:

quelle rayon choisi tu:4
le périèmte du cercle est de 25.12
l'aire du cercle est de 50.24


------------------
(program exited with code: 0)
press return to continue

```

## Exo-4
_Code :_
```java
/*
 * simule les rêgles du bowling et affiche nombre incorrecte si on tape un nombre négatif ou supérieur a 10
 * @author L. Moureaux
 */
 
public class Exo4 {
	void principal(){
	
		double lancer1;
		double lancer2;
		double total;
		
		lancer1 = SimpleInput.getInt("combien de quilles sont tomber au premier lancer? : ");
		
		
		
		if (lancer1==10){
			
			System.out.println("Strike !");
			
		}else if (lancer1 <0 || lancer1>10){
		
			System.out.println("nombre incorrecte");
			
		}else{
			
			lancer2 = SimpleInput.getInt("combien de quilles sont tomber au deuxième lancer? : ");
			total = lancer1 + lancer2;
			
			if (lancer2 < 0 || lancer2>10) {
				
				System.out.println("nombre incorrecte");
				
		
			}	else if(lancer1+lancer2==10) {
				
					System.out.println("Spare.");
				
			
			}	if (lancer1 + lancer2 !=10 && lancer2>0){
				
					System.out.println("tu a renverser " + total + " au total.");
			}
		}
	}
}
```
_Réponse rédigée exo-4:_
``` 
-execution 1:

combien de quilles sont tomber au premier lancer? : 8
combien de quilles a tu fait tomber au deuxième lancer? : 1
tu a renverser 9 quilles au total.


------------------
(program exited with code: 0)
press return to continue

-execution 2:

combien de quilles sont tomber au premier lancer? : 10
Strike !


------------------
(program exited with code: 0)
press return to continue

-execution 3:

combien de quilles sont tomber au premier lancer? : 9
combien de quilles a tu fait tomber au deuxième lancer? : -8
nombre incorrecte


------------------
(program exited with code: 0)
press return to continue
```
