package exercice01;


/**
 * Exemple d’utilisation de l’annotation personnalisée @Author
 * et de la future annotation @Version.
 */
@Author(name = "John Doe", date = "2023-06-15")
@Version(1.1)
public class AnnotatedClass {
    
    public void afficherInfo() {
        System.out.println("Classe annotée avec @Author et @Version");
    }
    
    public static void main(String[] args) {
        AnnotatedClass obj = new AnnotatedClass();
        obj.afficherInfo();
        
        // L’accès aux annotations sera vu dans l’étape suivante
    }
}
