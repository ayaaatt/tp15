package exercice01;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Cette annotation peut être utilisée sur des MÉTHODES
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MethodInfo {
    String description();         // Une description textuelle
    String[] tags() default {};   // Liste de mots-clés
    int revision() default 1;     // Numéro de révision
}
