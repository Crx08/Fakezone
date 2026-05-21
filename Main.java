import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static Azienda azienda = new Azienda();
    private static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Benvenuto in FakeZone ===");
        menu();
    }

    public static void menu() {
        int scelta = -1;
        do {
            System.out.println("\n========== MENU PRINCIPALE ==========");
            System.out.println("1. Inserisci utente");
            System.out.println("2. Visualizza utente");
            System.out.println("3. Inserisci prodotto");
            System.out.println("4. Visualizza prodotto");
            System.out.println("5. Inserisci ordine");
            System.out.println("6. Visualizza ordine");
            System.out.println("7. Modifica stato ordine");
            System.out.println("8. Visualizza incasso in un dato periodo");
            System.out.println("9. Esporta dati su file");
            System.out.println("10. Importa dati da file");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");

            try {
                scelta = Integer.parseInt(s.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero valido.");
                continue;
            }

            switch (scelta) {
                case 1 -> menuInserisciUtente();
                case 2 -> menuVisualizzaUtente();
                case 3 -> menuInserisciProdotto();
                case 4 -> menuVisualizzaProdotto();
                case 5 -> menuInserisciOrdine();
                case 6 -> menuVisualizzaOrdine();
                case 7 -> menuModificaOrdine();
                case 8 -> menuCalcolaIncassoPeriodo();
                case 9 -> menuEsportaDati();
                case 10 -> menuImportaDati();
                case 0 -> System.out.println("Arrivederci!");
                default -> System.out.println("Opzione non valida.");
            }
        } while (scelta != 0);
    }

    private static void menuInserisciUtente() {
        try {
            System.out.println("\n--- Inserimento Utente ---");
            System.out.print("ID utente (numero intero): ");
            int id = Integer.parseInt(s.nextLine());
            System.out.print("Password: ");
            String password = s.nextLine();
            System.out.print("Nome: ");
            String nome = s.nextLine();
            System.out.print("Cognome: ");
            String cognome = s.nextLine();
            System.out.print("Data di nascita (YYYY-MM-DD): ");
            LocalDate dataNascita = LocalDate.parse(s.nextLine());
            System.out.print("Codice fiscale: ");
            String cf = s.nextLine();
            System.out.print("Sesso (M/F): ");
            char sesso = s.nextLine().toUpperCase().charAt(0);
            System.out.print("Email: ");
            String email = s.nextLine();
            System.out.print("Indirizzo: ");
            String indirizzo = s.nextLine();
            System.out.print("Telefono: ");
            String telefono = s.nextLine();

            Utente u = new Utente(id, password, nome, cognome, dataNascita, cf, sesso, email, indirizzo, telefono);
            azienda.inserisciUtente(u);
        } catch (Exception e) {
            System.out.println("Errore nell'inserimento dei dati dell'utente. Controlla i formati.");
        }
    }

    private static void menuVisualizzaUtente() {
        try {
            System.out.print("\nID utente da visualizzare: ");
            int id = Integer.parseInt(s.nextLine());
            azienda.visualizzaUtente(id);
        } catch (NumberFormatException e) {
            System.out.println("Inserisci un numero id valido.");
        }
    }

    private static void menuInserisciProdotto() {
        try {
            System.out.println("\n--- Inserimento Prodotto ---");
            System.out.print("Codice Prodotto: ");
            String codice = s.nextLine();
            System.out.print("Descrizione: ");
            String descrizione = s.nextLine();
            System.out.print("Costo (es. 19.99): ");
            double costo = Double.parseDouble(s.nextLine());
            System.out.print("Quante immagini vuoi associare? ");
            int nImg = Integer.parseInt(s.nextLine());
            String[] immagini = new String[nImg];
            for (int i = 0; i < nImg; i++) {
                System.out.print("Percorso/URL immagine " + (i + 1) + ": ");
                immagini[i] = s.nextLine();
            }
            azienda.inserisciProdotto(codice, descrizione, immagini, costo);
        } catch (NumberFormatException e) {
            System.out.println("Errore nei dati numerici digitati.");
        }
    }

    private static void menuVisualizzaProdotto() {
        System.out.print("\nCodice prodotto da cercare: ");
        String codice = s.nextLine();
        azienda.visualizzaProdotto(codice);
    }

    private static void menuInserisciOrdine() {
        try {
            System.out.println("\n--- Inserimento Ordine ---");
            System.out.print("ID dell'utente che acquista: ");
            int userID = Integer.parseInt(s.nextLine());
            System.out.print("Data dell'ordine (YYYY-MM-DD): ");
            String data = s.nextLine();
            System.out.print("Quanti tipi di prodotti diversi ci sono nell'ordine? ");
            int n = Integer.parseInt(s.nextLine());

            Prodotto[] prodottiArray = new Prodotto[n];
            int[] quantitaArray = new int[n];

            for (int i = 0; i < n; i++) {
                System.out.print("Codice del prodotto " + (i + 1) + ": ");
                String codice = s.nextLine();
                Prodotto p = azienda.cercaProdotto(codice);
                if (p == null) {
                    System.out.println("Prodotto non registrato nel sistema! Interruzione ordine.");
                    return;
                }
                prodottiArray[i] = p;
                System.out.print("Quantità per questo prodotto: ");
                quantitaArray[i] = Integer.parseInt(s.nextLine());
            }
            azienda.inserisciOrdine(userID, data, prodottiArray, quantitaArray);
        } catch (NumberFormatException e) {
            System.out.println("Dati inseriti non validi. Compilazione ordine annullata.");
        }
    }

    private static void menuVisualizzaOrdine() {
        try {
            if (azienda.getOrdini().isEmpty()) {  //Il comando isEmpty controlla se l'ArrayList è vuoto o no
                System.out.println("Nessun ordine presente nel registro.");
                return;
            }
            System.out.print("\nInserisci l'indice dell'ordine (da 0 a " + (azienda.getOrdini().size() - 1) + "): ");
            int indice = Integer.parseInt(s.nextLine());
            azienda.visualizzaOrdine(indice);
        } catch (NumberFormatException e) {
            System.out.println("Inserisci un numero valido.");
        }
    }

    private static void menuModificaOrdine() {
        try {
            System.out.print("\nIndice dell'ordine da modificare: ");
            int indice = Integer.parseInt(s.nextLine()); // Corretto la parentesi che mancava qui!
            System.out.print("Nuovo stato (E=Effettuato, S=Spedito, C=Consegnato, X=Annullato): ");
            char stato = s.nextLine().charAt(0);
            azienda.modificaOrdine(indice, stato);
        } catch (Exception e) {
            System.out.println("Input errato.");
        }
    }

    private static void menuCalcolaIncassoPeriodo() {
        try {
            System.out.print("\nInserisci data d'inizio periodo (YYYY-MM-DD): ");
            LocalDate inizio = LocalDate.parse(s.nextLine());
            System.out.print("Inserisci data di fine periodo (YYYY-MM-DD): ");
            LocalDate fine = LocalDate.parse(s.nextLine());
            azienda.visualizzaIncassoPeriodo(inizio, fine);
        } catch (Exception e) {
            System.out.println("Formato data errato. Assicurati di scriverla come AAAA-MM-GG.");
        }
    }

    private static void menuEsportaDati() {
        System.out.print("\nNome del file di backup su cui salvare i dati (es: backup.dat): ");
        String percorso = s.nextLine();
        azienda.esportaDati(percorso);
    }

    private static void menuImportaDati() {
        System.out.print("\nNome del file da cui caricare i dati (es: backup.dat): ");
        String percorso = s.nextLine();
        azienda.importaDati(percorso);
    }
}