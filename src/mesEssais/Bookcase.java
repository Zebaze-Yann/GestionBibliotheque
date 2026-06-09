package mesEssais;
import java.util.List;


public class Bookcase {
	
	
//=============RECHERCHE LINEAIRE=====================	
	public  Book linearResearchByTitle(List<Book> books,String title) {
		for(Book book:books) {
			if(book.getTitle().equals(title)) {
				return book;
			}
		}
		return null;
	}
	
	public  Book linearResearchByAuthor(List<Book> books,String author) {
		for(Book book:books) {
			if(book.getAuthor().equals(author)) {
				return book;
			}
		}
		return null;
	}
	
	
	public  Book linearResearchByISBN(List<Book> books,String ISBN) {
		for(Book book:books) {
			if(book.getISBN().equals(ISBN)) {
				return book;
			}
		}
		return null;
	}
	
	
	
	//===================TRI A BULLES PAR TITRE=====================
	
	
	public void bubbleSortByTitle(List<Book> books) {
		int n=books.size();
		for(int i=0;i<n-1;i++) {
			for(int j=0; j<n-1-i;j++) {
				if(books.get(j).getTitle().compareTo(books.get(j+1).getTitle())>0) {
					
					Book tmp=books.get(j+1);
					books.set(j+1, books.get(j));
					books.set(j, tmp);
				}
					
			}
		}
	}
	
	
	//===================TRI A BULLES PAR AUTEUR=====================
	
	
		public void bubbleSortByAuthor(List<Book> books) {
			int n=books.size();
			for(int i=0;i<n-1;i++) {
				for(int j=0; j<n-1-i;j++) {
					if(books.get(j).getAuthor().compareTo(books.get(j+1).getAuthor())>0) {
						
						Book tmp=books.get(j+1);
						books.set(j+1, books.get(j));
						books.set(j, tmp);
					}
						
				}
			}
		}
		
		
		//===================TRI A BULLES PAR ANNEE=====================
		
		
			public void bubbleSortByYear(List<Book> books) {
				int n=books.size();
				for(int i=0;i<n-1;i++) {
					for(int j=0; j<n-1-i;j++) {
						if(books.get(j).getPublication_year()>books.get(j+1).getPublication_year()) {
							
							Book tmp=books.get(j+1);
							books.set(j+1, books.get(j));
							books.set(j, tmp);
						}
							
					}
				}
			}
	
//====================RECHERCHE BINAIRE PAR TITRE=========================
	
	public Book binarySearchByTitle(List<Book> books, String title) {
		
		int debut=0;
		int fin=books.size()-1;
		while(debut<=fin) {
			
			int milieu=(debut+fin)/2;
			String titreMilieu=books.get(milieu).getTitle();
			
			if(titreMilieu.equals(title)) {
				return books.get(milieu);
			}
			
			if(titreMilieu.compareTo(title)>0) {
				fin=milieu-1;
			}else {
				debut=milieu+1;
			}
		}
		return null;
		
	}
	
	
	
	//====================RECHERCHE BINAIRE PAR AUTEUR=========================
	
		public Book binarySearchByAuthor(List<Book> books, String author) {
			
			int debut=0;
			int fin=books.size()-1;
			while(debut<=fin) {
				
				int milieu=(debut+fin)/2;
				String auteurMilieu=books.get(milieu).getAuthor();
				
				if(auteurMilieu.equals(author)) {
					return books.get(milieu);
				}
				
				if(auteurMilieu.compareTo(author)>0) {
					fin=milieu-1;
				}else {
					debut=milieu+1;
				}
			}
			return null;
			
		}
		
		
		
		//====================RECHERCHE BINAIRE PAR ISBN=========================
		
		public Book binarySearchByISBN(List<Book> books, String ISBN) {
			
			int debut=0;
			int fin=books.size()-1;
			while(debut<=fin) {
				
				int milieu=(debut+fin)/2;
				String isbnMilieu=books.get(milieu).getISBN();
				
				if(isbnMilieu.equals(ISBN)) {
					return books.get(milieu);
				}
				
				if(isbnMilieu.compareTo(ISBN)>0) {
					fin=milieu-1;
				}else {
					debut=milieu+1;
				}
			}
			return null;
			
		}
	//=======================SELECTION SORT PAR TITRE=========================
	
	void selectionSortByTitle(List<Book> books){
		int n=books.size();

		for(int i=0;i<n-1;i++){
		   int imin=i;
		   for(int j=i+1;j<n;j++){
		      if(books.get(j).getTitle().compareToIgnoreCase(books.get(imin).getTitle())<0){
		        imin=j;
		        }
		        }
		        if(imin!=i){
		       Book tmp=books.get(i);
		        books.set(i,books.get(imin));        
		        books.set(imin,tmp); 
		        }                
		        }
		        }
	
	
	//=======================SELECTION SORT PAR AUTEUR=========================
	
	void selectionSortByAuthor(List<Book> books){
		int n=books.size();

		for(int i=0;i<n-1;i++){
		   int imin=i;
		   for(int j=i+1;j<n;j++){
		      if(books.get(j).getAuthor().compareToIgnoreCase(books.get(imin).getAuthor())<0){
		        imin=j;
		        }
		        }
		        if(imin!=i){
		       Book tmp=books.get(i);
		        books.set(i,books.get(imin));        
		        books.set(imin,tmp); 
		        }                
		        }
		        }
	
	
	
	
	//=======================SELECTION SORT PAR ANNEE=========================
	
		void selectionSortByYear(List<Book> books){
			int n=books.size();

			for(int i=0;i<n-1;i++){
			   int imin=i;
			   for(int j=i+1;j<n;j++){
			      if(books.get(j).getPublication_year()<books.get(imin).getPublication_year()){
			        imin=j;
			        }
			        }
			        if(imin!=i){
			       Book tmp=books.get(i);
			        books.set(i,books.get(imin));        
			        books.set(imin,tmp); 
			        }                
			        }
			        }
	
//==========================QUICK SORT BY TITLE================================================
	
	public void quickSortByTitle(List<Book> books, int gauche, int droite) {
	    if (gauche < droite) {
	        int indexPivot = partitionByTitle(books, gauche, droite);
	        quickSortByTitle(books, gauche, indexPivot - 1);  // partie gauche
	        quickSortByTitle(books, indexPivot + 1, droite);  // partie droite
	    }
	}
	
	
	// Place le pivot à sa bonne position et retourne son index

	private int partitionByTitle(List<Book> books, int gauche, int droite) {
	    String pivot = books.get(droite).getTitle(); // on prend le dernier comme pivot
	    int i = gauche - 1;

	    for (int j = gauche; j < droite; j++) {
	        if (books.get(j).getTitle().compareTo(pivot) <= 0) {
	            i++;
	            Book tmp = books.get(i);      // swap
	            books.set(i, books.get(j));
	            books.set(j, tmp);
	        }
	    }
	    // Place le pivot à sa position finale
	    Book tmp = books.get(i + 1);
	    books.set(i + 1, books.get(droite));
	    books.set(droite, tmp);

	    return i + 1; // retourne l'index du pivot
	}
	
	
	
	
	//==========================QUICK SORT BY AUTHOR================================================
	
		public void quickSortByAuthor(List<Book> books, int gauche, int droite) {
		    if (gauche < droite) {
		        int indexPivot = partitionByAuthor(books, gauche, droite);
		        quickSortByAuthor(books, gauche, indexPivot - 1);  // partie gauche
		        quickSortByAuthor(books, indexPivot + 1, droite);  // partie droite
		    }
		}
		
		
		// Place le pivot à sa bonne position et retourne son index

		private int partitionByAuthor(List<Book> books, int gauche, int droite) {
		    String pivot = books.get(droite).getAuthor(); // on prend le dernier comme pivot
		    int i = gauche - 1;

		    for (int j = gauche; j < droite; j++) {
		        if (books.get(j).getAuthor().compareTo(pivot) <= 0) {
		            i++;
		            Book tmp = books.get(i);      // swap
		            books.set(i, books.get(j));
		            books.set(j, tmp);
		        }
		    }
		    // Place le pivot à sa position finale
		    Book tmp = books.get(i + 1);
		    books.set(i + 1, books.get(droite));
		    books.set(droite, tmp);

		    return i + 1; // retourne l'index du pivot
		}
		
		
		
		//==========================QUICK SORT BY YEAR================================================
		
			public void quickSortByYear(List<Book> books, int gauche, int droite) {
			    if (gauche < droite) {
			        int indexPivot = partitionByYear(books, gauche, droite);
			        quickSortByYear(books, gauche, indexPivot - 1);  // partie gauche
			        quickSortByYear(books, indexPivot + 1, droite);  // partie droite
			    }
			}
			
			
			// Place le pivot à sa bonne position et retourne son index

			private int partitionByYear(List<Book> books, int gauche, int droite) {
			    int pivot = books.get(droite).getPublication_year(); // on prend le dernier comme pivot
			    int i = gauche - 1;

			    for (int j = gauche; j < droite; j++) {
			        if (books.get(j).getPublication_year() <= pivot) {
			            i++;
			            Book tmp = books.get(i);      // swap
			            books.set(i, books.get(j));
			            books.set(j, tmp);
			        }
			    }
			    // Place le pivot à sa position finale
			    Book tmp = books.get(i + 1);
			    books.set(i + 1, books.get(droite));
			    books.set(droite, tmp);

			    return i + 1; // retourne l'index du pivot
			}
			
		
	
	
	//=========Choix du critère et de l'algorithme par l'utilisateur===========
    
	public void sort(List<Book> books, String algorithme, String critere) {
	    // D'abord on trie selon le critère choisi
	    if (algorithme.equals("bubble")) {
	        if (critere.equals("title"))  bubbleSortByTitle(books);
	        else if (critere.equals("author")) bubbleSortByAuthor(books);
	        else if (critere.equals("year"))   bubbleSortByYear(books);

	    } else if (algorithme.equals("selection")) {
	        if (critere.equals("title"))  selectionSortByTitle(books);
	        else if (critere.equals("author")) selectionSortByAuthor(books);
	        else if (critere.equals("year"))   selectionSortByYear(books);

	    } else if (algorithme.equals("quick")) {
	        if (critere.equals("title"))  quickSortByTitle(books, 0, books.size()-1);
	        else if (critere.equals("author")) quickSortByAuthor(books, 0, books.size()-1);
	        else if (critere.equals("year"))   quickSortByYear(books, 0, books.size()-1);

	    } else {
	        System.out.println("Algorithme inconnu !");
	    }
	}
	
	
	public void addBook(List<Book> books,String title,String author,String ISBN,String genre,int publication_year){
	    Book newBook=new Book(title, author,ISBN ,publication_year,genre);
	    books.add(newBook);
	        }
	
	
	
	public void deleteBook(List<Book> books,String title) {
		 
		 
		 Book book=linearResearchByTitle(books, title);
		 if(book!=null) {
		 books.remove(book);
		 System.out.println("livre supprimé:"+title);
		 
		 }else {
		 System.out.println("livre introuvable:"+title);
		 }
	}
	
	public void updateBook(List<Book> books, String title, String newAuthor,String newGenre) {
		Book book=linearResearchByTitle(books,title);
		if(book!=null) {
			
			book.setAuthor(newAuthor);
			book.setGenre(newGenre);
			System.out.println("livre mis à jour:"+title);
		}else {
			System.out.println("x livre introuvable :"+title);
			
		}
	
	}


}
