package exercice01;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class AnnotationProcesso1 {
    
    public static void processClass(Class<?> clazz) {
        System.out.println("🔍 Traitement de la classe: " + clazz.getName());
        
        // Vérifier si la classe a l'annotation @Author
        if (clazz.isAnnotationPresent(Author.class)) {
            Author author = clazz.getAnnotation(Author.class);
            System.out.println("Auteur: " + author.name());
            System.out.println("Date: " + author.date());
        }
        
        // Vérifier si la classe a l'annotation @Version
        if (clazz.isAnnotationPresent(Version.class)) {
            Version version = clazz.getAnnotation(Version.class);
            System.out.println("Version: " + version.value());
        }
        
        // Afficher toutes les annotations de la classe
        System.out.println("\n📜 Toutes les annotations sur la classe:");
        Annotation[] annotations = clazz.getAnnotations();
        for (Annotation annotation : annotations) {
            System.out.println(" - " + annotation);
        }

        // 🔽 Nouveau code : traitement des annotations de méthodes
        System.out.println("\n⚙️ Traitement des méthodes annotées:");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            if (method.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo methodInfo = method.getAnnotation(MethodInfo.class);
                System.out.println("Méthode: " + method.getName());
                System.out.println("  Description: " + methodInfo.description());
                System.out.println("  Tags: " + String.join(", ", methodInfo.tags()));
                System.out.println("  Révision: " + methodInfo.revision());
                System.out.println();
            }
        }
    }
    
    public static void main(String[] args) {
        // Traiter la classe AnnotatedClass
        processClass(AnnotatedClass.class);
    }
}
