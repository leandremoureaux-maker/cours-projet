a)
```java
int[] fib1 (int n){ // 0 op par convention
	int[] tabFib = null; // 2 op
	if(n>=0){ // 1 op
		tabFib = new int[n+1]; // 3 op
		tabFib = 0; // 1 op
	
		for (int i = 1; i<=n ; i++){
			if(i==1){ 
				tabFib[i]=1; // 1 op
			}else{
				tabFib[i]=tabFib[i-1]+tabFib[i-2]; // 4 op 
			}
		}
	}else{
		System.out.println("n doit être >= a 0"); // 0 op par convention
	}
	return tabFib; // 0 op
}
```

b)
avant la boucle: 2+1+3+1= 7 op

init. de la boucle 2op
i évolue de 1 à n donc la boucle exécutée n fois 
corps de boucle la ligne "if(...)" :  ```(i==1)``` 1 op exécutée n fois (donc 1 X n) et corps de boucle la ligne "esle (...)" : 4 op exécutées (n-1) fois (donc 4 X (n-1) ) 
incrémentation dans la boucle: 2 op exécutées n fois (donc 2 X n)
test de sortie de boucle : 1 op exécutée (n+1) fois (donc 1 X (n+1) )
coût total = 7 + 2 + n + 1 + 4 x (n-1) + 2 x n + 1 x (n+1) = 8n + 7

exercice 2)

a.
```java
boolean estPremier1 (int n){ // 0 op (par convention)
	boolean ret = true; // 2 op
	int div , reste; // 2 op
	
	if ( (n == 0) || (n == 1) ) ret == false; // 4 op (on compte 3)
	
	else if (n>3){ // 1 op
	
		div = 2; // 1 op
		
		while ( (div < n) && ret){ // 2 op
			reste = n % div; // 2 op
			
			if (reste == 0 ) { // 1 op
				ret = false ; // 1 op
			}
			
			div++; // 2 op
		}
	}
	return ret; // 0 op (par convention)
}
```

9 opération avant la boucle 

div évolue 2 à (n-1) donc la boucle est exécutée ( (n-1) -  2 + 1) = (n - 2) fois
corps de la boucle : 2+1 +2 = 5 op exécutée (n-2) fois
test de sortie de boucle : 2 op exécutées (n-1) fois 

coût total = 9 + 5 X (n-2) + 2 X (n-1) = 7n-3