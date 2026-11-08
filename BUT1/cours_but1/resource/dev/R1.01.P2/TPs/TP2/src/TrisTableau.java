class TrisTableau {
	
	SimplesTableau monSpleTab = new SimplesTableau();
	long cpt;
	
	void principal () {
		//~ rechercheDicho();
		//~ testCasRechercheDicho();
		//~ testRechercheDicho ();
		//~ rechercheSeq ();
		//~ testCasRechercheSeq();
		//~ testRechercheSeq ();
		testRechercheDichoEfficacite ();
		testRechercheSeqEfficacite ();
		testTriSimpleEfficacite();
		testTriRapideEfficacite() ;
		
	}
	
	/**
	 * recherche de manière séquentiel
	 * @param leTab tableau de la méthode
	 * @param nbElem nombre délément de cette même méthode 
	 * @param aRech entier a chercher dans le tableau
	 * @return ret retourne l'indice ou apparait l'entier dans le tableau ou -1 si il n'apparais pas 
	 */
	int rechercheSeq(int[] leTab , int nbElem, int aRech){
		int i, ret;
		boolean trouve ;
		i = 0;
		trouve = false; 
		ret = -1;
		while( ( trouve == false ) && ( i < nbElem ) ) {
			 if ( aRech == leTab[i] ) {
				trouve = true;
				ret = i; 
			}
			i++;
		}
		return ret ; 
	}
	
	boolean verifTri (int[] leTab, int nbElem) {
		boolean rep = true;
		int i = 0;
		while(i<nbElem){
			if (i<i+1){
				i++;
			}else{
				rep = false;
				i = nbElem;
			}
		}
		return rep;
	}
	
	void testCasVerifTri (int[] leTab, int nbElem, boolean res){
		boolean resVerif = verifTri(leTab,nbElem);
		if (resVerif == res){
			System.out.println("ok");
		}else{
			System.err.println("pas ok");²
		}
	}
	
	void testVerifTri () {
		
	}
	
	/**
	 * test de la méthode rechercheSeq
	 * @param leTab tableau de la méthode
	 * @param nbElem nombre délément de cette même méthode 
	 * @param aRech entier a chercher dans le tableau
	 * @return ret retourne l'indice ou apparait l'entier dans le tableau ou -1 si il n'apparais pas 
	 */
	void testCasRechercheSeq (int[] leTab , int nbElem, int aRech){
		
	}
	
	
	void testRechercheSeq (){
		
	}
	
	/**
	 * recherche dans un tableau de mannière dichotomique
	 * @param leTab tableau de la méthode
	 * @param nbElem nombre délément de cette même méthode 
	 * @param aRech entier a chercher dans le tableau
	 */
	int rechercheDicho(int[] leTab , int nbElem, int aRech){
		int indD, indF, indM, ret;
		indD = 0;
		indF = nbElem - 1;
		while ( indD != indF ) {
			indM = ( indD + indF ) / 2;
			if ( aRech > leTab[indM] ) {
				indD = indM + 1;
			}else{
				indF = indM;
			}
		}
		if ( aRech == leTab [indD] ) {
			ret = indD;
		}else ret = -1; 
		return ret; 
	} 
	
	/**
	 * 
	 */
	void testCasRechercheDicho (int[] leTab , int nbElem, int aRech){
		
	}
	
	/**
	 * 
	 */
	void testRechercheDicho (){
		
	}
	
	/**
	 * test l'efficacité de la méthode rechercheSeq
	 */
	void testRechercheSeqEfficacite(){
		int[] tab;
		int n;
		int indice;
		long t1, t2, diffT;
		double log2n;
		n = SimpleInput.getInt("choisisez le nombre de case du tableau : ");
		for (int i = 1; i <= 6; i++ ) {
			tab = new int[n];
			System.out.println ( "Nbre de valeurs = " + n );
			cpt = 0;
			t1 = System.nanoTime();
			indice = rechercheDicho ( tab, n, 45 );
			t2 = System.nanoTime();
			diffT = ( t2 - t1 );
			System.out.println ( "Tps = " + diffT + " ns" );
			log2n = Math.log10(n) / Math.log10(2);
			System.out.println ( "cpt / log2n = " + (double)cpt/log2n + " constant = 1" );
			n = n * 2;
		}
	}
	
	/**
	 * test l'efficacité de la méthode rechercheDicho
	 */
	void testRechercheDichoEfficacite ( ) {
		int[] tab;
		int n;
		int indice;
		long t1, t2, diffT;
		double log2n;
		n = SimpleInput.getInt("choisisez le nombre de case du tableau : ");
		for (int i = 1; i <= 6; i++ ) {
			tab = new int[n];
			System.out.println ( "Nbre de valeurs = " + n );
			cpt = 0;
			t1 = System.nanoTime();
			indice = rechercheDicho ( tab, n, 45 );
			t2 = System.nanoTime();
			diffT = ( t2 - t1 );
			System.out.println ( "Tps = " + diffT + " ns" );
			log2n = Math.log10(n) / Math.log10(2);
			System.out.println ( "cpt / log2n = " + (double)cpt/log2n + " constant = 1" );
			n = n * 2;
		}
	}
	
	void testTriSimpleEfficacite(){
		
	}
	
	void testTriRapideEfficacite(){
		
	}
}
