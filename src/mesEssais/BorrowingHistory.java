package mesEssais;
import java.util.ArrayList;
import java.util.List;

/**
 * Gère l'historique des emprunts sous forme de liste chaînée.
 * Chaque emprunt est stocké dans un nœud (Node) qui pointe vers le suivant.
 * Cette structure permet d'ajouter des emprunts sans limite de taille fixe.
 */

public class BorrowingHistory {
	
	// Noeud de la liste chaînée
    private class Node {
        String borrower;
        Node next;

        Node(String borrower) {
            this.borrower = borrower;
            this.next = null;
        }
    }

    private Node head; // premier noeud de la liste

    // Ajoute un emprunteur à la fin de la liste
    public void addBorrower(String borrower) {
        Node newNode = new Node(borrower);
        if (head == null) {
            head = newNode; // liste vide : le nouveau devient la tête
        } else {
            Node current = head;
            while (current.next != null) { // on avance jusqu'à la fin
                current = current.next;
            }
            current.next = newNode; // on accroche le nouveau noeud
        }
    }

    // Retourne tous les emprunteurs sous forme de liste
    public List<String> getBorrowers() {
        List<String> borrowers = new ArrayList<>();
        Node current = head;
        while (current != null) {
            borrowers.add(current.borrower);
            current = current.next;
        }
        return borrowers;
    }

    // Affiche tout l'historique
    public void display() {
        System.out.println("=== Historique des emprunts ===");
        Node current = head;
        while (current != null) {
            System.out.println(current.borrower);
            current = current.next;
        }
    }
}
