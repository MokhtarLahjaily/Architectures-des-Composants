package ma.lahjaily.springxml.presentation;

import ma.lahjaily.springxml.metier.Gestion;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringAnnotation {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("ma.lahjaily.springxml");
        try {
            Gestion gestion = context.getBean("gestion", Gestion.class);
            System.out.println("Annotation: gestion.calcul() = " + gestion.calcul());
        } finally {
            context.close();
        }
    }
}
