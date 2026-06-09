package mesEssais;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


/**
 * Point d'entrée principal du programme.
 * Gère l'interface console et permet à l'utilisateur d'interagir
 * avec le système de gestion de bibliothèque.
 * 
 * Fonctionnalités disponibles :
 * - Afficher, ajouter, supprimer et modifier des livres
 * - Rechercher un livre (linéaire ou binaire)
 * - Trier les livres (bubble, selection ou quicksort)
 * - Emprunter et retourner des livres
 * - Consulter l'historique des emprunts et les activités récentes
 */


public class Main {
	
	// Méthode principale — lance le programme et gère la boucle du menu.

	public static void main(String[] args) {
		
	 /**
     * Affiche la liste complète des livres avec leur numéro, 
     * leurs informations et leur statut de disponibilité.
     */
	
		 // Initialisation des structures de données
        List<Book> books = new ArrayList<>();
        Bookcase bookcase = new Bookcase();
        ActivityStack activities = new ActivityStack();
        BorrowingHistory history = new BorrowingHistory();

        Scanner scanner = new Scanner(System.in);

        // Quelques livres de départ pour tester facilement
        bookcase.addBook(books, "Le Petit Prince",  "Antoine de Saint-Exupéry", "978-2-07-040850-4", "Conte",   1943);
        bookcase.addBook(books, "1984",             "George Orwell",            "978-0-45-228285-3", "Fiction", 1949);
        bookcase.addBook(books, "Les Misérables",   "Victor Hugo",              "978-2-07-040834-4", "Roman",   1862);
        bookcase.addBook(books, "Harry Potter T1",  "J.K. Rowling",             "978-2-07-054090-1", "Fantasy", 1997);
        bookcase.addBook(books, "L'Alchimiste",     "Paulo Coelho",             "978-2-08-121088-7", "Roman",   1988);

        activities.push("Démarrage du programme");

        boolean running = true;

        while (running) {

            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║      SYSTÈME DE GESTION DE LIVRES    ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Afficher tous les livres          ║");
            System.out.println("║  2. Ajouter un livre                  ║");
            System.out.println("║  3. Supprimer un livre                ║");
            System.out.println("║  4. Modifier un livre                 ║");
            System.out.println("║  5. Rechercher un livre               ║");
            System.out.println("║  6. Trier les livres                  ║");
            System.out.println("║  7. Emprunter un livre                ║");
            System.out.println("║  8. Retourner un livre                ║");
            System.out.println("║  9. Voir l'historique des emprunts    ║");
            System.out.println("║  10. Voir les activités récentes      ║");
            System.out.println("║  0. Quitter                           ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine().trim();

            switch (choix) {

                // 1. AFFICHER TOUS LES LIVRES
                case "1":
                    afficherLivres(books);
                    activities.push("Consultation de la liste des livres");
                    break;

                // 2. AJOUTER UN LIVRE
                case "2":
                    System.out.println("\n── Ajout d'un nouveau livre ──");
                    System.out.print("Titre        : ");
                    String titre = scanner.nextLine();
                    System.out.print("Auteur       : ");
                    String auteur = scanner.nextLine();
                    System.out.print("ISBN         : ");
                    String isbn = scanner.nextLine();
                    System.out.print("Genre        : ");
                    String genre = scanner.nextLine();
                    System.out.print("Année de publication : ");
                    int annee = lireEntier(scanner); // lireEntier() est utilisée ici
                    bookcase.addBook(books, titre, auteur, isbn, genre, annee);
                    System.out.println("✔ Livre ajouté avec succès !");
                    activities.push("Ajout du livre : " + titre);
                    break;

                // 3. SUPPRIMER UN LIVRE
                case "3":
                    System.out.println("\n── Suppression d'un livre ──");
                    System.out.print("Titre du livre à supprimer : ");
                    String titreSupp = scanner.nextLine();
                    bookcase.deleteBook(books, titreSupp);
                    activities.push("Suppression du livre : " + titreSupp);
                    break;

                // 4. MODIFIER UN LIVRE
                case "4":
                    System.out.println("\n── Modification d'un livre ──");
                    System.out.print("Titre du livre à modifier : ");
                    String titreMod = scanner.nextLine();
                    System.out.print("Nouvel auteur : ");
                    String nouvelAuteur = scanner.nextLine();
                    System.out.print("Nouveau genre : ");
                    String nouveauGenre = scanner.nextLine();
                    bookcase.updateBook(books, titreMod, nouvelAuteur, nouveauGenre);
                    activities.push("Modification du livre : " + titreMod);
                    break;

                // 5. RECHERCHER UN LIVRE
                case "5":
                    System.out.println("\n── Recherche ──");
                    System.out.println("Rechercher par :");
                    System.out.println("  a. Titre (linéaire)");
                    System.out.println("  b. Auteur (linéaire)");
                    System.out.println("  c. ISBN   (linéaire)");
                    System.out.println("  d. Titre  (binaire — trie la liste automatiquement)");
                    System.out.print("Votre choix : ");
                    String typeRecherche = scanner.nextLine().trim().toLowerCase();

                    Book resultat = null;

                    if (typeRecherche.equals("a")) {
                        System.out.print("Entrez le titre : ");
                        String val = scanner.nextLine();
                        resultat = bookcase.linearResearchByTitle(books, val);
                        activities.push("Recherche linéaire par titre : " + val);
                    } else if (typeRecherche.equals("b")) {
                        System.out.print("Entrez l'auteur : ");
                        String val = scanner.nextLine();
                        resultat = bookcase.linearResearchByAuthor(books, val);
                        activities.push("Recherche linéaire par auteur : " + val);
                    } else if (typeRecherche.equals("c")) {
                        System.out.print("Entrez l'ISBN : ");
                        String val = scanner.nextLine();
                        resultat = bookcase.linearResearchByISBN(books, val);
                        activities.push("Recherche linéaire par ISBN : " + val);
                    } else if (typeRecherche.equals("d")) {
                        System.out.print("Entrez le titre : ");
                        String val = scanner.nextLine();
                        bookcase.bubbleSortByTitle(books); // tri obligatoire avant recherche binaire
                        resultat = bookcase.binarySearchByTitle(books, val);
                        activities.push("Recherche binaire par titre : " + val);
                    } else {
                        System.out.println("Choix invalide.");
                    }

                    if (resultat != null) {
                        System.out.println("\n✔ Livre trouvé :");
                        System.out.println(resultat); // toString() est appelé automatiquement
                    } else if (typeRecherche.matches("[abcd]")) {
                        System.out.println("✘ Aucun livre trouvé.");
                    }
                    break;

                // 6. TRIER LES LIVRES
                case "6":
                    System.out.println("\n── Tri des livres ──");
                    System.out.println("Choisir l'algorithme :");
                    System.out.println("  1. Tri à bulles     (Bubble Sort)");
                    System.out.println("  2. Tri par sélection (Selection Sort)");
                    System.out.println("  3. Tri rapide       (Quick Sort)");
                    System.out.print("Votre choix : ");
                    String algoChoix = scanner.nextLine().trim();

                    String algo = "";
                    if      (algoChoix.equals("1")) algo = "bubble";
                    else if (algoChoix.equals("2")) algo = "selection";
                    else if (algoChoix.equals("3")) algo = "quick";
                    else { System.out.println("Choix invalide."); break; }

                    System.out.println("Trier par :");
                    System.out.println("  a. Titre");
                    System.out.println("  b. Auteur");
                    System.out.println("  c. Année de publication");
                    System.out.print("Votre choix : ");
                    String critereChoix = scanner.nextLine().trim().toLowerCase();

                    String critere = "";
                    if      (critereChoix.equals("a")) critere = "title";
                    else if (critereChoix.equals("b")) critere = "author";
                    else if (critereChoix.equals("c")) critere = "year";
                    else { System.out.println("Choix invalide."); break; }

                    bookcase.sort(books, algo, critere);
                    System.out.println("✔ Livres triés avec succès !");
                    afficherLivres(books);
                    activities.push("Tri par " + critere + " avec " + algo + " sort");
                    break;

                // 7. EMPRUNTER UN LIVRE
                case "7":
                    System.out.println("\n── Emprunt d'un livre ──");
                    System.out.print("Titre du livre à emprunter : ");
                    String titreEmprunte = scanner.nextLine();

                    // On cherche le livre dans la liste
                    Book livreEmprunte = bookcase.linearResearchByTitle(books, titreEmprunte);

                    if (livreEmprunte == null) {
                        System.out.println("✘ Livre introuvable.");
                    } else if (!livreEmprunte.isAvailable()) {
                        // Le livre existe mais il est déjà emprunté
                        System.out.println("✘ Ce livre est déjà emprunté, il n'est pas disponible.");
                    } else {
                        // Le livre existe et est disponible → on enregistre l'emprunt
                        System.out.print("Nom de l'emprunteur : ");
                        String emprunteur = scanner.nextLine();
                        livreEmprunte.setAvailable(false); // on le marque comme emprunté
                        history.addBorrower(emprunteur + " → " + titreEmprunte);
                        System.out.println("✔ Emprunt enregistré !");
                        activities.push("Emprunt : " + emprunteur + " a pris « " + titreEmprunte + " »");
                    }
                    break;

                // 8. RETOURNER UN LIVRE
                case "8":
                    System.out.println("\n── Retour d'un livre ──");
                    System.out.print("Titre du livre à retourner : ");
                    String titreRetour = scanner.nextLine();

                    Book livreRetour = bookcase.linearResearchByTitle(books, titreRetour);

                    if (livreRetour == null) {
                        System.out.println("✘ Livre introuvable.");
                    } else if (livreRetour.isAvailable()) {
                        System.out.println("⚠ Ce livre n'était pas marqué comme emprunté.");
                    } else {
                        livreRetour.setAvailable(true); // on le remet disponible
                        System.out.println("✔ Livre retourné, il est de nouveau disponible.");
                        activities.push("Retour du livre : " + titreRetour);
                    }
                    break;

                // 9. HISTORIQUE DES EMPRUNTS
                case "9":
                    history.display();
                    activities.push("Consultation de l'historique des emprunts");
                    break;

                // 10. ACTIVITÉS RÉCENTES
                case "10":
                    activities.display();
                    break;

                // 0. QUITTER
                case "0":
                    System.out.println("\nAu revoir ! À bientôt.");
                    running = false;
                    break;

                default:
                    System.out.println("⚠ Choix invalide, veuillez réessayer.");
            }
        }

        scanner.close();
    }
	 // Affiche tous les livres en utilisant toString() de Book
    // Elle est static car appelée depuis main() qui est static
    private static void afficherLivres(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("La bibliothèque est vide.");
            return;
        }
        System.out.println("\n── Liste des livres (" + books.size() + ") ──");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i)); // toString() appelé automatiquement
        }
    }

    // Redemande la saisie tant que l'utilisateur ne tape pas un nombre entier valide
    // Elle est static car appelée depuis main() qui est static
    private static int lireEntier(Scanner scanner) {
        while (true) {          // boucle infinie volontaire : on sort uniquement via return
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;     // saisie valide → on sort de la boucle et de la méthode
            } catch (NumberFormatException e) {
                // saisie invalide → on affiche un message et on recommence la boucle
                System.out.print("Veuillez entrer un nombre entier : ");
            }
        }
    }

		
		
	}


