package mesEssais;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémente une pile (stack) pour enregistrer les activités récentes.
 * Utilise une ArrayList en interne pour simuler le comportement LIFO
 * (Last In, First Out — dernier entré, premier sorti).
 */

public class ActivityStack {
	
	    private List<String> stack = new ArrayList<>();

	    // Ajoute une activité au sommet de la pile
	    public void push(String activity) {
	        stack.add(activity);
	    }

	    // Retire et retourne l'activité du sommet
	    public String pop() {
	        if (!stack.isEmpty()) {
	            return stack.remove(stack.size() - 1);
	        }
	        return null;
	    }

	    // Consulte le sommet SANS le retirer
	    public String peek() {
	        if (!stack.isEmpty()) {
	            return stack.get(stack.size() - 1);
	        }
	        return null;
	    }

	    // Affiche toutes les activités
	    public void display() {
	        System.out.println("=== Activités récentes ===");
	        for (int i = stack.size() - 1; i >= 0; i--) {
	            System.out.println(stack.get(i));
	        }
	    }
	}


