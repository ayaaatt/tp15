package exercice01;

import java.util.ArrayList;
import java.util.List;

/**
 * Exemple d’utilisation des annotations standard de Java :
 * - @Deprecated
 * - @Override
 * - @SuppressWarnings
 */
public class StandardAnnotationsDemo {
    
    /**
     * Méthode obsolète, à ne plus utiliser.
     * L’annotation @Deprecated indique que cette méthode sera supprimée à terme.
     */
    @Deprecated(since = "1.2", forRemoval = true)
    public void ancienneMethode() {
        System.out.println("Cette méthode est obsolète");
    }
    
    /**
     * Remplace la méthode toString() héritée de la classe Object.
     * L’annotation @Override garantit que la signature est correcte.
     */
    @Override
    public String toString() {
        return "StandardAnnotationsDemo";
    }
    
    /**
     * Exemple d’utilisation de @SuppressWarnings pour supprimer un avertissement du compilateur.
     * Ici, on ignore l’avertissement de type "unchecked" dû à la conversion de type non contrôlée.
     */
    @SuppressWarnings("unchecked")
    public List<String> getList() {
        // Génère normalement un avertissement "unchecked"
        ArrayList list = new ArrayList();
        return list;
    }
    
    /**
     * Méthode principale pour tester les annotations standard.
     */
    public static void main(String[] args) {
        StandardAnnotationsDemo demo = new StandardAnnotationsDemo();
        
        // ✅ Utilisation d'une méthode dépréciée
        demo.ancienneMethode();
        
        // ✅ Appel à la méthode toString() surchargée
        System.out.println(demo);
        
        // ✅ Utilisation d'une méthode avec avertissement supprimé
        List<String> liste = demo.getList();
        System.out.println("Liste créée: " + liste);
    }
}
