package bookstore;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Main {

    public static void main(String[] args) {
            
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("BookStorePU");

        EntityManager em = emf.createEntityManager();

        Scanner scanner = new Scanner(System.in);

        int scelta = -1;

        try {

            while (scelta != 0) {

                System.out.println("\n===== BOOKSTORE =====");
                System.out.println("1. Aggiungi libro");
                System.out.println("2. Rimuovi libro");
                System.out.println("3. Visualizza tutti i libri");
                System.out.println("4. Cerca libro per titolo");
                System.out.println("5. Cerca libro per ISBN");
                System.out.println("0. Esci");

                System.out.print("Inserisci la scelta: ");

                try {
                    scelta = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Inserisci un numero valido!");
                    continue;
                }

                switch (scelta) {

                    // AGGIUNTA LIBRO
                    case 1: {

                        System.out.println("\n--- AGGIUNGI LIBRO ---");

                        try {

                            System.out.print("ID: ");
                            long id = Long.parseLong(scanner.nextLine());

                            // Controllo ID già esistente
                            Book existingBook = em.find(Book.class, id);

                            if (existingBook != null) {
                                System.out.println("ID già esistente!");
                                break;
                            }

                            System.out.print("Titolo: ");
                            String title = scanner.nextLine();

                            System.out.print("Prezzo: ");
                            float price = Float.parseFloat(
                                    scanner.nextLine().replace(",", ".")
                            );

                            System.out.print("Descrizione: ");
                            String description = scanner.nextLine();

                            System.out.print("ISBN: ");
                            String isbn = scanner.nextLine();

                            System.out.print("Numero di pagine: ");
                            Integer nbOfPage =
                                    Integer.parseInt(scanner.nextLine());

                            System.out.print("Contiene illustrazioni? (true/false): ");
                            Boolean illustration =
                                    Boolean.parseBoolean(scanner.nextLine());

                            // Creazione del libro
                            Book book = new Book(
                                    id,
                                    title,
                                    price,
                                    description,
                                    isbn,
                                    nbOfPage,
                                    illustration
                            );

                            // Salvataggio tramite JPA
                            em.getTransaction().begin();

                            em.persist(book);

                            em.getTransaction().commit();

                            System.out.println("Libro aggiunto correttamente!");

                        } catch (NumberFormatException e) {

                            System.out.println("Errore nei valori numerici inseriti!");

                        } catch (RuntimeException e) {

                            if (em.getTransaction().isActive()) {
                                em.getTransaction().rollback();
                            }

                            System.out.println("Errore durante il salvataggio!");
                            e.printStackTrace();
                        }

                        break;
                    }

                    // RIMOZIONE LIBRO
                    case 2: {

                        System.out.println("\n--- RIMUOVI LIBRO ---");

                        try {

                            System.out.print("Inserisci ID del libro: ");

                            long id = Long.parseLong(scanner.nextLine());

                            Book book = em.find(Book.class, id);

                            if (book != null) {

                                em.getTransaction().begin();

                                em.remove(book);

                                em.getTransaction().commit();

                                System.out.println("Libro rimosso correttamente!");

                            } else {

                                System.out.println("Libro non trovato!");
                            }

                        } catch (NumberFormatException e) {

                            System.out.println("ID non valido!");

                        } catch (RuntimeException e) {

                            if (em.getTransaction().isActive()) {
                                em.getTransaction().rollback();
                            }

                            System.out.println("Errore durante la rimozione!");
                            e.printStackTrace();
                        }

                        break;
                    }

                    // VISUALIZZAZIONE LIBRI
                    case 3: {

                        System.out.println("\n--- LISTA LIBRI ---");

                        List<Object[]> books = em.createQuery(
                                "SELECT b.id, b.title, b.price, "
                                + "b.description, b.isbn, "
                                + "b.nbOfPage, b.illustration "
                                + "FROM Book b",
                                Object[].class
                        ).getResultList();

                        stampaLibri(books);

                        break;
                    }

                    // RICERCA PER TITOLO
                    case 4: {

                        System.out.println("\n--- CERCA PER TITOLO ---");

                        System.out.print("Inserisci titolo: ");
                        String title = scanner.nextLine();

                        List<Object[]> books = em.createQuery(
                                "SELECT b.id, b.title, b.price, "
                                + "b.description, b.isbn, "
                                + "b.nbOfPage, b.illustration "
                                + "FROM Book b "
                                + "WHERE LOWER(b.title) LIKE :title",
                                Object[].class
                        )
                        .setParameter(
                                "title",
                                "%" + title.toLowerCase() + "%"
                        )
                        .getResultList();

                        stampaLibri(books);

                        break;
                    }

                    // RICERCA PER ISBN
                    case 5: {

                        System.out.println("\n--- CERCA PER ISBN ---");

                        System.out.print("Inserisci ISBN: ");
                        String isbn = scanner.nextLine();

                        List<Object[]> books = em.createQuery(
                                "SELECT b.id, b.title, b.price, "
                                + "b.description, b.isbn, "
                                + "b.nbOfPage, b.illustration "
                                + "FROM Book b "
                                + "WHERE b.isbn = :isbn",
                                Object[].class
                        )
                        .setParameter("isbn", isbn)
                        .getResultList();

                        stampaLibri(books);

                        break;
                    }

                    // USCITA
                    case 0: {

                        System.out.println("Chiusura applicazione...");
                        break;
                    }

                    default: {

                        System.out.println("Scelta non valida!");
                        break;
                    }
                }
            }

        } finally {

            em.close();
            emf.close();
            scanner.close();
        }
    }

    // Metodo per visualizzare i libri
    private static void stampaLibri(List<Object[]> books) {

        if (books.isEmpty()) {

            System.out.println("Nessun libro trovato!");
            return;
        }

        for (Object[] b : books) {

            System.out.println("-------------------------");
            System.out.println("ID: " + b[0]);
            System.out.println("Titolo: " + b[1]);
            System.out.println("Prezzo: " + b[2]);
            System.out.println("Descrizione: " + b[3]);
            System.out.println("ISBN: " + b[4]);
            System.out.println("Numero pagine: " + b[5]);
            System.out.println("Illustrazioni: " + b[6]);
        }

        System.out.println("-------------------------");
    }
}