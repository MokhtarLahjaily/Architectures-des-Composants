package ma.lahjaily.springxml.presentation;

import ma.lahjaily.springxml.metier.Gestion;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringXmlApplication{
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("SpringConfig.xml");
        try {
            Gestion gestion = context.getBean( Gestion.class);
            System.out.println("XML: gestion.calcul() = " + gestion.calcul());
        } finally {
            context.close();
        }
    }

}
