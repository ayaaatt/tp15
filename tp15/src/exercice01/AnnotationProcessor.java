package com.example.annotations;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public class AnnotationProcessor {

    // Traiter les annotations répétables @Bug
    public static void processClassWithBugs(Class<?> clazz) {
        System.out.println("=== Traitement de la classe : " + clazz.getName() + " ===");

        if (clazz.isAnnotationPresent(Bug.class)) {
            Bug[] bugs = clazz.getAnnotationsByType(Bug.class);
            for (Bug bug : bugs) {
                System.out.println("Bug ID: " + bug.id());
                System.out.println("Description: " + bug.description());
                System.out.println("Status: " + bug.status());
                System.out.println("--------------------------");
            }
        } else {
            System.out.println("Aucun bug trouvé pour cette classe.");
        }
    }

    // Méthode générique pour traiter d'autres annotations
    public static void processClass(Class<?> clazz) {
        System.out.println("=== Traitement de la classe : " + clazz.getName() + " ===");

        // Exemple : annotations Author et Version
        if (clazz.isAnnotationPresent(Author.class)) {
            Author author = clazz.getAnnotation(Author.class);
            System.out.println("Auteur  : " + author.name());
            System.out.println("Date    : " + author.date());
        }
        if (clazz.isAnnotationPresent(Version.class)) {
            Version version = clazz.getAnnotation(Version.class);
            System.out.println("Version : " + version.value());
        }

        // Toutes les annotations de la classe
        System.out.println("\n--- Toutes les annotations présentes ---");
        Annotation[] annotations = clazz.getAnnotations();
        for (Annotation annotation : annotations) {
            System.out.println(annotation);
        }

        // Traitement des méthodes annotées
        System.out.println("\n--- Traitement des méthodes annotées ---");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            if (method.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo methodInfo = method.getAnnotation(MethodInfo.class);
                System.out.println("Méthode     : " + method.getName());
                System.out.println("Description : " + methodInfo.description());
                System.out.println("Tags        : " + String.join(", ", methodInfo.tags()));
                System.out.println("Révision    : " + methodInfo.revision());
                System.out.println();
            }
        }
    }
}
