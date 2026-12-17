package vaccinoclient;

import java.util.List;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import vaccino.Individuo;
import vaccino.VaccinoRemote;

public class VaccinoClient {

    public static void main(String[] args) throws NamingException {

        Context ctx = new InitialContext();

        VaccinoRemote ejb = (VaccinoRemote) ctx.lookup(
            "java:global/Vaccino/IndividuoEJB!vaccino.VaccinoRemote"
        );

        // A.3.a - Individui che hanno contratto il Covid
        System.out.println("Individui che hanno contratto il Covid:");

        List<Individuo> listaCovid = ejb.findAllByContrattoCovid();

        for (Individuo i : listaCovid) {
            System.out.println(i);
        }

        // A.3.b - Docenti con meno di 55 anni
        System.out.println("\nDocenti con meno di 55 anni:");

        List<Individuo> listaDocenti = ejb.findAllByDocentiAndEtaMinore();

        for (Individuo i : listaDocenti) {
            System.out.println(i);
        }

        // A.3.c - Pensionati interessati al vaccino
        System.out.println("\nPensionati interessati al vaccino:");

        List<Individuo> listaPensionati = ejb.findAllByPensionatiAndInteressati();

        for (Individuo i : listaPensionati) {
            System.out.println(i);
        }

        ctx.close();
    }
}