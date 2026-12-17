/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calcolatriceclient;

import calcolatriceapi.CalcolatriceRemote;
import java.util.Scanner;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

/**
 *
 * @author l3gix
 */
public class CalcolatriceClient {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws NamingException {
         Scanner scanner = new Scanner(System.in);
        Context ctx = new InitialContext();
        CalcolatriceRemote bean = (CalcolatriceRemote) ctx.lookup(
        "java:global/Calcolatrice/CalcolatriceEJB!calcolatriceapi.CalcolatriceRemote"
        );
        
        int scelta;

            do {

                System.out.println("\n===== CALCOLATRICE EJB =====");
                System.out.println("1. Addizione");
                System.out.println("2. Sottrazione");
                System.out.println("3. Moltiplicazione");
                System.out.println("4. Conteggio operazioni");
                System.out.println("0. Esci");
                System.out.print("Scegli un'operazione: ");

                scelta = scanner.nextInt();

                float a, b;

                switch (scelta) {

                    case 1:
                        System.out.print("Inserisci il primo numero: ");
                        a = scanner.nextFloat();

                        System.out.print("Inserisci il secondo numero: ");
                        b = scanner.nextFloat();

                        System.out.println("Risultato: " + bean.add(a, b));
                        break;

                    case 2:
                        System.out.print("Inserisci il primo numero: ");
                        a = scanner.nextFloat();

                        System.out.print("Inserisci il secondo numero: ");
                        b = scanner.nextFloat();

                        System.out.println("Risultato: " + bean.sub(a, b));
                        break;

                    case 3:
                        System.out.print("Inserisci il primo numero: ");
                        a = scanner.nextFloat();

                        System.out.print("Inserisci il secondo numero: ");
                        b = scanner.nextFloat();

                        System.out.println("Risultato: " + bean.multiply(a, b));
                        break;

                    case 4:
                        System.out.println("Operazioni totali: " + bean.count());
                        break;

                    case 0:
                        System.out.println("Chiusura del client...");
                        break;

                    default:
                        System.out.println("Scelta non valida!");
                }

            } while (scelta != 0);

            ctx.close();
            
            scanner.close();
        } 

        
    }
    
