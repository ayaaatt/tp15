package exercice01;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation personnalisée @Author
 * Permet d’associer un auteur et une date à une classe.
 */
@Retention(RetentionPolicy.RUNTIME) // Disponible à l’exécution
@Target(ElementType.TYPE)            // Applicable uniquement aux classes
public @interface Author {
    String name();  // Nom de l’auteur
    String date();  // Date de création
}
