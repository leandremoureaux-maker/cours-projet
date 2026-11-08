/**
* jeu de Reversi
* @author: Cossard Mathis
*/

class Reversi{
	int[] test;
	int indideCoup;
	void principal(){
		char motifJoueur;
		char[][] plateau;
		int nbCoup;
		String mdj;
		do{
			mdj= SimpleInput.getString("Solo ou duo ? ");
		} while(!mdj.equals("solo") && !mdj.equals("duo"));
		do{
			plateau=creerTab(SimpleInput.getInt("Entrez le nombres de lignes et collonnes du plateau (doit etre paire et compris entre 4 et 16) : "));
		} while(plateau.length%2 != 0 || plateau.length<4 || plateau.length>16 );
		System.out.println();
		
		motifJoueur = joueurQuiJoue(mdj);
		System.out.println("voici le joueur qui joue : "+motifJoueur);
		afficherTab(plateau);
		System.out.println();
		
		
		
		System.out.println();
		
		nbCoup=positionPossible(plateau,'X' , 'O');
		afficherTab(plateau);
		placerPion(listeCoupPossible(nbCoup,test),plateau,'X');
		cleanCoupPossible(plateau);
		afficherTab(plateau);
		
		motifJoueur = changeJoueur(motifJoueur);
		System.out.println("\nvoici le joueur qui joue : "+motifJoueur);
	}
	
	void placerPion(int[] coordPossible, char[][] plat, char motif){
		int x=SimpleInput.getInt("Entrez la coordonnee x de votre pion a placer (le x correspond aux lignes) : ");
		int y=SimpleInput.getInt("Entrez la coordonnee y de votre pion a placer (le y correspond aux collonnes) : ");
		for(int i=0; i<coordPossible.length; i+=2){
			if(coordPossible[i]==x && coordPossible[i+1]==y){
				modifTab(plat,motif,x,y);
			}
		}
	}
				
	void afficheTab(int[] tab){
		System.out.print("{");
		for(int i=0; i<tab.length-1; i++){
			System.out.print(tab[i]+",");
		}
		if(tab.length!=0){
			System.out.print(tab[tab.length-1]);
		}
		System.out.print("}");
	}
	
	int[] listeCoupPossible(int nb, int[] tab){
		int[] rep= new int[nb*2];
		for(int i=0; i<rep.length; i+=2){
			rep[i]=tab[i];
			rep[i+1]=tab[i+1];
		}
		return rep;
	}
	
	int placerPoint(char[][] tab, char motifJoueur, char motifAdversaire, int x,int y,int j, int i, int modifX, int modifY, int coup){			
		if(tab[x+modifX][y+modifY]==' '){
			modifTab(tab, '.', x+modifX, y+modifY);
			indideCoup+=2;
			test[indideCoup-2]=x+modifX;
			coup++;
			test[indideCoup-1]=y+modifY;
		}else{
			while(tab[x][y]==motifAdversaire && x+modifX<tab.length && y+modifY<tab.length){
				x+=modifX;
				y+=modifY;
			}
			if(tab[x][y]==' '){
				indideCoup+=2;
				test[indideCoup-2]=x;
				coup++;
				test[indideCoup-1]=y;
				modifTab(tab, '.', x, y);
			}
		}	
		return coup;
	}
	
	int positionPossible(char[][] tab, char motifJoueur, char motifAdversaire){
		int x;
		int y;
		boolean limX=false;
		boolean limY=false;
		int limCol=3;
		int limLigne=3;
		int coup = 0;
		indideCoup=0;
		test = new int[tab.length*tab.length];
		for(int i=0; i<tab.length; i++){
			for(int j=0; j<tab.length; j++){
				if(tab[i][j]==motifJoueur){
					x=i-1;
					y=j-1;
					limCol=3;
					limLigne=3;
					limX=false;
					limY=false;
					if(i==tab.length-1){
						limLigne=2;
					}
					if(j==tab.length-1){
						limCol=2;
					}
					if(i==0){
						x+=1;
						limX=true;
						limLigne=2;
					}
					if(j==0){
						y+=1;
						limY=true;
						limCol=2;
					}
					for(int yt=0; yt<=limLigne;yt++){
						if(limY){
							y=j;
						}else{
							y=j-1;
						}
						for(int ab=0;ab<=limCol;ab++){
							
							if(tab[x][y]==motifAdversaire){
								
								if(x>i && y>j && x+1<tab.length && y+1<tab.length){
									coup=placerPoint(tab, motifJoueur, motifAdversaire, x, y, j,  i,  1,  1,  coup);
								}
								
								if(x<i && y>j && x-1>=0 && y+1<tab.length){
									coup=placerPoint(tab, motifJoueur, motifAdversaire, x, y, j,  i,  -1,  1,  coup);
								}
								
								if(x>i && y<j && x+1<tab.length && y-1>=0){
									coup=placerPoint(tab, motifJoueur, motifAdversaire, x, y, j,  i,  1,  -1,  coup);
								}
								
								if(x<i && y<j && x-1>=0 && y-1>=0){
									coup=placerPoint(tab, motifJoueur, motifAdversaire, x, y, j,  i,  -1,  -1,  coup);
								}
								
								if(y>j && x==i && y+1<tab.length){
									coup=placerPoint(tab, motifJoueur, motifAdversaire, x, y, j,  i,  0,  1,  coup);
								}
								
								if(y<j && x==i && y-1>=0){
									coup=placerPoint(tab, motifJoueur, motifAdversaire, x, y, j,  i,  0,  -1,  coup);
								}
								
								if(x>i && y==j && x+1<tab.length){
									coup=placerPoint(tab, motifJoueur, motifAdversaire, x, y, j,  i,  1,  0,  coup);
								}
								
								if(x<i && y==j && x+1>=0){
									coup=placerPoint(tab, motifJoueur, motifAdversaire, x, y, j,  i,  -1,  0,  coup);
								}
							}
							if(limY){
								y=j+ab;
							}else{
								y=j-1+ab;
							}
							
						}
						if(limX){
							x=i+yt;
						}else{
							x=i-1+yt;
						}
						
					}
					
				}
			}
		}
		return coup;
	}
	
	char[][] creerTab(int nb){
		char[][] tableau= new char[nb][nb];	
		for (int i = 0;i < nb; i++) {
			for (int j = 0;j < nb ;j++) {
				tableau[i][j] = ' ';
			}
		}
		tableau[tableau.length/2-1][tableau.length/2-1]='X';
		tableau[tableau.length/2][tableau.length/2]='X';
		tableau[tableau.length/2-1][tableau.length/2]='O';
		tableau[tableau.length/2][tableau.length/2-1]='O';
		return tableau;
	}
	
	void modifTab(char[][] tab, char motif, int x, int y){
		tab[x][y]=motif;
	}	
	
	void cleanCoupPossible(char[][] tab){
		for(int i=0; i<tab.length;i++){
			for(int j=0; j<tab.length;j++){
				if(tab[i][j]=='.'){
					tab[i][j]=' ';
				}
			}
		}
	}
	
	void afficherTab(char[][] tableau){
		int i, j;
		System.out.print("  ");
		for ( i = 0;i < tableau.length; i++) {
			if(i<10){
				System.out.print("   "+i);
			}else{
				System.out.print("  "+i);
			}
		}
		System.out.println();
		
		for ( i = 0;i < tableau.length; i++) {
			for ( j = 0;j < tableau.length;j++) {
				if(j==0){
					if(i<10){
						System.out.print(i+" ");
					}else{
						System.out.print(i);
					}
				}
				System.out.print( " | "+tableau[i][j]);
				if(j==tableau.length-1){
					System.out.print(" | ");
				}
			}
			System.out.println();
		}
	}
	
	char joueurQuiJoue(String mdj){
		char motif = ' ';
		int joueur;
		if (mdj.equals("solo")){
			do{
				joueur = SimpleInput.getInt("vous voulez être joueur 1 (O) ou 2 (X) ? ");
			
			} while(joueur!=1 && joueur!=2);
			if (joueur == 1){
				motif = 'O';
				
			}else{
				motif = 'X';
			}
			
			
		}else if (mdj.equals("duo")){
			motif = 'O';
		}
		return motif;
	}
	
	char changeJoueur(char motif){
		if (motif == 'X'){
			motif = 'O';
		}else{
			motif = 'X';
		}
		return motif;
	}
}
