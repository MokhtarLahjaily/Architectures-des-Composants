package ma.lahjaily.springxml.presentation;

import ma.lahjaily.springxml.dao.ICalcul;
import ma.lahjaily.springxml.metier.Gestion;

public class InstanciationDynamique {
    public static void main(String[] args) throws Exception {
        // Dynamically choose implementation by fully-qualified class name
        String className = args.length > 0 ? args[0] : "ma.lahjaily.springxml.dao.CalculV1";
        Class<?> clazz = Class.forName(className);
        Object instance = clazz.getDeclaredConstructor().newInstance();

        if (!(instance instanceof ICalcul)) {
            throw new IllegalArgumentException("Class does not implement ICalcul: " + className);
        }

        ICalcul calcul = (ICalcul) instance;
        Gestion gestion = new Gestion();
        gestion.setCal(calcul);
        System.out.println("Dynamique(" + className + "): gestion.calcul() = " + gestion.calcul());
    }
}


