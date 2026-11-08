

Q1)
```java
private void readFile(String fileName){
	try{
		Scanner read = new Scanner ( new FileReader(fileName));
		read.useDelimiter(",|\\n");
		while (read.hasNext()){
			System.out.println(read.next(),read.next());
		}
		read.close();
	}catch(FileNotFoundException e){
		System.out.println("ReadFile - fichier non trouver");	
	}
}
```

Q2)
```java
public final class Annuaire{
	private HashMap<String,String> numeros;
	private Static Annuaire instance = null;
	private Anuaire(){
		this.numeros=new HashMap<>();
		this.readFile("../data/Anuaire.txt");
	} 
}

//Q5
public static Annuaire getInstance(){
	if(Annuaire.instance == null){
		Annuaire.instance = new Annuaire();
	}
	return Annuaire.instance;
}

```

Q3) 
```java
public String toString(){
	String ret = "***Anuaire***\n";
	for(String s:this.numeros.keyset()){
		ret+="="+this.numeros.get(s)+"\n";
	}
	return ret;
}
```

Q4) c'est de patron singleton
```java
//Annuaire a = new Annuaire(); <- ne compile pas
Annuaire a1 = Annuaire.getInstance();
if(a1 == Annuaire.getInstance()){
	System.out.println("singleton ok!");
}
```

Q6)
```java
public void mettreAjour(String fileName){
	this.readFile(fileName);
}
```



ex2)

2)factory (fabrique)
Boulangerie crée des viennoiseries (type abstract)
soit des pains au choco, soit des chocolatines (types concrets) en fonction son instance en paramètre

Ce patron de conception est utiliser pour instancier des objets dérivés d'un tyoe abstract. La chaise dy type réel est conditionné à la valeur d'un paramètre

3)
"
Sublime
Miam!
"

a) DRY = don't repeat yourself (limiter les répétitions en utilisant des méthodes et des super class)

b) YAGNI = you ain't gonna need it (Ne pas développer des fonctionnalités non demandées par le cahier des charges).

c) KISS : keep it simple, stupid (ne as complexifier inutillement)



ex 4)

```java
//nouveaux fichier
public class Scodoc {

	public static void main (String [] args){
		ApiEDTExterne edt = new ApiEDTExterne();
	}
	
	String zaza = edt.getRessource(...);
}

//nouveaux fichier
public interface ServiceEdt{
	public String getRessource(int day,int month, int numCreneau, String prof);
}

// nouveaux fichier
public class EDTAdapter implements ServiceEdt {
	private ApiEDTExterne api;
	public EDTAdapter (APIEDTExterne api){
		this.api = new ApiEDTExterne();
	}
	
	public String getRessource(int day, int month, int numCreneau, String Prof){
		
		return this.api.getNomModule(prof,jour,mois,Creneau);
	}
}
```

```java
public static void main(String[] args) { 
	ApiEDTExterne edt = new ApiEDTExterne(); 
	ServiceEDT edt = new EDTaDAPTER(API);
	// Code du cours ayant lieu au créneau 1 du 21/3 avec Mme Naert : 
	String cours = edt.getRessource(21,3,1,"Naert"); 
	// Recherche du code du cours ayant lieu au créneau 3 du 17/2 avec M Kamp : 
	String coursGenial = edt.getRessource(17,2,3,"Kamp"); 
	String superCours = edt.getRessource(1,1,4,"Fleurquin"); 
	System.out.println("J’étais présent au cours de : " + cours); 
	System.out.println("J’étais absent au cours de : " + coursGenial); 
	System.out.println("Je ne sais plus trop pour le cours de : " + superCours); 
	// ... pleins d’autres appels sur l’api 
	}
```