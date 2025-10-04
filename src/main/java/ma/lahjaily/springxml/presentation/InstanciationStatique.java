package ma.lahjaily.springxml.presentation;

import ma.lahjaily.springxml.dao.CalculV1;
import ma.lahjaily.springxml.dao.ICalcul;
import ma.lahjaily.springxml.metier.Gestion;

public class InstanciationStatique {
    public static void main(String[] args) {
        ICalcul calcul = new CalculV1();
        Gestion gestion = new Gestion();
        gestion.setCal(calcul);
        System.out.println("Statique: gestion.calcul() = " + gestion.calcul());
    }
}


