algo 1 :
```java
int a = 0; // 2op
for ( int i=0; i<n+1; i++ ) { // 6 op
	a = i; // 1op
	if ( a >= n ){  //1op
		a = a - i; //2op
	} 
} 

System.out.println ( "Algo1 val de a = " + a );
```
avant la boucle : 2 op
int i das for : 2 op
comparaison : (n+2)2
incrémentation : (n+1)2
corps: n2+4

total : 6n+14
(l'algo retourne tjr 0)

algo 2 :
```java
int a = 0; // 2 op
for ( int i=1; i<=n; i++ ) { // 5 op
	for ( int j=1; j<n+1; j++ ) { // 6 op
		a = a + i; // 2op
	} 
}

System.out.println ( "Algo2 val de a = " + a );
```
avant
2 op
corps de la boucle interne : nn2
int j : n2
comp j : (n+1)n2
incré j : nn2

int i = 2op

comp i = n+1
incre i = n2


total : 6n²+7n+5


algo mystère: 

```java
int algoMystere ( int n ) { 
	int valeur, nb1, reste; // 3 op
	int ret; //1
	
	valeur = n; //1
	nb1 = 0;//1
	 while ( valeur != 0 ) { //1op
		reste = valeur % 10;  // 2 op
		valeur = (int) (valeur / 10); // 2 op
		if ( reste = = 1 ) {  //1 op
			nb1++; //2op
		} 
	} 
	
	if ( (nb1 % 2) = = 0 ) { //2op
	ret = n * 10; //2op
	} 
	else { 
		ret = (n  10) + 1; //3op
	}
	
	return ret;
}
```

1) nb op en fonctions de k : 
		-avant la boucle while : 7 x k + k+1
		-boucle while 7 x k +k+1
		-après boucle : 5 op
	f(k) = 6+8k +1+5 = 8k+12
-la valeur de n qui faut atteindre ce pire des cas c'es est n =111

k= log10(n)+1

f(n) = 8(log10(n)+1+12)
	=8log10(n)+20
n = m x10 ^ p

n= 10 = 1 x 10¹
n = 100 = 1x10²

n = 111 = 1,11 x 10²


f(k) = 8k +12

n = m x 10^k-1

log(n) = log10(m)+log10(10 ^ k-1 )
on a log10(10)~= 0

log(n) = k-1
k = log10(n)+1
f(n)=8 log10(n)+20
