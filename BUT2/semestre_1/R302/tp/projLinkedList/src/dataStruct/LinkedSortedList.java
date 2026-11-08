package dataStruct;
import java.util.Iterator;

/**
 * Classe de liste chainée simple et triée
 * @param <E> type des éléments de la liste
 * 
 * @inv size >= 0
 * @inv sentinel != null
 * @inv sentinel.theValue == null
 * @inv size == 0 => sentinel.next == sentinel
 */
public class LinkedSortedList<E extends Comparable<E>> implements SortedList<E> {
	
	/**
	 * taille de la liste chainée
	 */
	private int size;
	
	/**
	 * élément évitant les cas particuliers (sa valeur est forcément null)
	 */
	private Element sentinel;
	
	/**
	 * Indique si la liste est triée par ordre croissant (true) ou décroissant (false)
	 */
	private boolean increasing;
	
	/**
	 * constructeur initiant la taille a 0, 
	 * la sentinel a null, increasing a true, 
	 * et créant un lien entre la sentinel et elle-même
	 */
	public LinkedSortedList() {
		this.size = 0;
		this.increasing = true;
		this.sentinel = new Element(null, null);
		this.sentinel.next = this.sentinel;
		assert invariant() : "Invariant non respecté à la construction";
	}

	/**
	 * insert un élément dans la liste chainée et refait les liens nécessaires
	 * 
	 * @param data donnée à insérer
	 * @pre data != null
	 * @post size == size@pre + 1
	 * @post l'élément est inséré en respectant l'ordre de tri
	 */
	public void insert(E data) {
		if (data == null) {
			throw new IllegalArgumentException("data ne peut pas être null");
		}
		
		Element current = this.sentinel;
		
		if (this.increasing) {
			while (current.next != this.sentinel && data.compareTo(current.next.theValue) > 0) {
				current = current.next;
			}
		} else {
			while (current.next != this.sentinel && data.compareTo(current.next.theValue) < 0) {
				current = current.next;
			}
		}
		Element nouvelElement = new Element(data, current.next);
		current.next = nouvelElement;
		this.size++;
		
		assert invariant() : "Invariant non respecté après l'insertion";
	}
	
	/**
	 * vérifie si la liste est vide ou non 
	 */
	public boolean isEmpty() {
		return this.size == 0;
	}
	
	/**
	 * renvoie la taille a l'instant T de la liste
	 */
	public int getSize() {
		return this.size;
	}
	
	public String toString() {
		String texte = "[";
		if (!isEmpty()) {
		    Element monCur = sentinel.next;
		    for (int i = 0; i < this.size; i++) {
		        texte += monCur.theValue.toString();
		        if (i < this.size - 1) {
		            texte += ", ";
		        }
		        monCur = monCur.next;
		    }
		}
		texte += "]";
		return texte;
	}
	
	/**
	 * inverse la liste
	 * 
	 * @post increasing == !increasing@pre
	 */
	public void reverseList() {
		Element prev = this.sentinel;
		Element current = this.sentinel.next;
		Element nextNode;
		
		while (current != this.sentinel) {
			nextNode = current.next;
			current.next = prev;
			prev = current;
			current = nextNode;
		}
		this.sentinel.next = prev;
		this.increasing = !this.increasing;
		
		assert invariant() : "Invariant non respecté après l'inversion de la liste";
	}
	
	
	public Iterator<E> getIterator(){
		return new Itr();
	}
	
	/**
	 * invariant de la classe LinkedSortedList
	 * @return true si pas d'erreur / lève une exception sinon
	 */
	public boolean invariant() {
		if (this.size < 0) {
			throw new IllegalStateException("size ne peut pas être négatif.");
		}
		if (this.sentinel == null) {
			throw new IllegalStateException("la sentinel en elle-même ne peut pas être null.");
		}
		if (this.sentinel.theValue != null) {
			throw new IllegalStateException("la valeur theValue de la sentinel doit être null.");
		}
		if(this.size == 0 && this.sentinel.next != this.sentinel) {
			throw new IllegalStateException("si la liste est vide, la sentinel doit pointer sur elle-même.");
		}
		return true;
	}
	
	/**
	 * classe interne Element qui sera implémentée dans la Linked Sorted List
	 */
	private class Element{
		/**
		 * lien vers le prochain élément
		 */
		Element next; // connexion à l'élément suivant de la liste
		
		/**
		 * valeur de l'élément
		 */
		E theValue;   // donnée stockée
		
		/**
		 * constructeur d'élément
		 * @param data_n valeur à donner à l'élément
		 * @param next_n lien à donner pour faire le lien dans la liste
		 */
		Element(E data_n, Element next_n){
			this.next = next_n;
			this.theValue = data_n;
		}
	}
	
	/**
	 * @inv current != null
	 * @inv pastCurrent != null
	 */
	public class Itr implements Iterator<E>{
		Element current;
		Element pastCurrent;
		
		public Itr(){
			this.current = sentinel;
			this.pastCurrent = sentinel;
			assert invariant() : "Invariant Itr non respecté à la création";
		}
		
		public boolean hasNext() {
			return !this.current.next.equals(sentinel);
		}
		
		/**
		 * @pre hasNext() == true
		 * @post pastCurrent pointe sur l'ancien current
		 */
		public E next() {
			if (!hasNext()) {
				throw new java.util.NoSuchElementException("Aucun élément suivant disponible.");
			}
			this.pastCurrent = this.current;
			this.current = this.current.next;
			
			assert invariant() : "Invariant Itr non respecté après next()";
			return this.current.theValue;
		}
		
		/**
		 * @pre current != pastCurrent
		 * @post size == size@pre - 1
		 * @post current == pastCurrent
		 */
		public void remove() {
			if (this.current == this.pastCurrent) {
				throw new IllegalStateException("Vous ne pouvez pas supprimer 2 fois d'affilée, veuillez utiliser next() avant de réutiliser remove().");
			}
			
			this.pastCurrent.next = this.current.next;
			this.current.next = null;
			this.current = this.pastCurrent;
			LinkedSortedList.this.size--;
			
			assert invariant() : "Invariant Itr non respecté après remove()";
			assert LinkedSortedList.this.invariant() : "Invariant LinkedSortedList non respecté après remove()";
		}
		
		/**
		 * invariant de la classe Itr
		 * @return true si pas d'erreur / lève une exception sinon
		 */
		public boolean invariant() {
			if (this.current == null) {
				throw new IllegalStateException("current ne peut pas être null.");
			}
			if (this.pastCurrent == null) {
				throw new IllegalStateException("pastCurrent ne peut pas être null.");
			}
			return true;
		}
	}
}