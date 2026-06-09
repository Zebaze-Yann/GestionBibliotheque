package mesEssais;

/**
 * Représente un livre dans la bibliothèque.
 * Contient les informations essentielles : titre, auteur, ISBN,
 * année de publication, genre et statut de disponibilité.
 */

public class Book {
	 String title;
	 String author;
	 String ISBN;
	 int publication_year;
	 String genre;
	 boolean available;  // true=disponible , false=emprunté

	public Book( String title,
	 String author,
	 String ISBN,
	 int publication_year,
	 String genre) {
		// TODO Auto-generated constructor stub
		 this.title=title;
		 this.author=author;
		 this.ISBN=ISBN;
		 this.publication_year=publication_year;
		 this.genre=genre;
		this.available=true;
	}
	
	    public String getTitle(){
		 return title;
		 }
		 public void setTitle(String newTitle){
		 title=newTitle;
		 }
		 
		 
		 public String getAuthor(){
			 return author;
			 }
			 public void setAuthor(String newName){
			 author=newName;
			 }
			 
			 public String getISBN(){
				 return ISBN;
				 }
				 public void setISBN(String newISBN){
				 ISBN=newISBN;
				 }
				 
				 public int getPublication_year(){
					 return publication_year;
					 }
					 public void setPublication_year(int newPublication_year){
					 publication_year=newPublication_year;
					 }
					 public String getGenre(){
						 return genre;
						 }
						 public void setGenre(String newGenre){
						 genre=newGenre;
						 }
						 
						 public boolean isAvailable() {
							 return available;
						 }
						 public void setAvailable(boolean available) {
							 this.available=available;
						 }
						 
/** 
	* Retourne une représentation textuelle du livre
	* avec toutes ses informations et son statut.  
	
	**/
						 
	@Override
	public String toString() {
		String statut=available?"Disponible":"Emprunté";
		return "Titre  : " + title + "\n"
	             + "   Auteur : " + author
	             + "  |  Genre : " + genre
	             + "  |  Année : " + publication_year
	             + "  |  ISBN  : " + ISBN
	             + "  |  Statut : " + statut;
	}
						 
}
