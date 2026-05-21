import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Azienda {
    private ArrayList<Utente> utenti;
    private ArrayList<Prodotto> prodotti;
    private ArrayList<Ordine> ordini;

    public Azienda() {
        this.utenti = new ArrayList<>();
        this.prodotti = new ArrayList<>();
        this.ordini = new ArrayList<>();
    }

    // Gestione Utenti
    public void inserisciUtente(Utente u) {  // Registrazione dati utente svolta nel main
        utenti.add(u);
        System.out.println("Utente inserito correttamente: " + u.getNome() + " " + u.getCognome());
    }

    public Utente cercaUtente(int userID) {
        for (Utente u : utenti) {
            if (u.getUserID() == userID) return u;
        }
        return null;
    }

    public void visualizzaUtente(int userID) {
        Utente u = cercaUtente(userID);
        if (u != null) System.out.println(u);
        else System.out.println("Utente con ID " + userID + " non trovato.");
    }

    // Gestione Prodotti
    public void inserisciProdotto(String codice, String descrizione, String[] immagini, double costo) {
        if (cercaProdotto(codice) != null) {
            System.out.println("Errore: Prodotto con codice " + codice + " già esistente.");
            return;
        }
        Prodotto p = new Prodotto(codice, descrizione, costo);
        if (immagini != null) {
            for (String img : immagini) {
                p.aggiungiImmagine(img);
            }
        }
        prodotti.add(p);
        System.out.println("Prodotto inserito con successo: " + codice);
    }

    public Prodotto cercaProdotto(String codice) {
        for (Prodotto p : prodotti) {
            if (p.getCodice().equalsIgnoreCase(codice)) {  // ignora maiuscole e minuscole
                return p;
            }
        }
        return null;
    }

    public void visualizzaProdotto(String codice) {
        Prodotto p = cercaProdotto(codice);
        if (p != null) System.out.println(p);
        else System.out.println("Prodotto con codice " + codice + " non trovato.");
    }

    // Gestione Ordini
    public void inserisciOrdine(int userID, String data, Prodotto[] prodotti, int[] quantita) {
        Utente u = cercaUtente(userID);
        if (u == null) {
            System.out.println("Impossibile creare l'ordine: Utente non trovato.");
            return;
        }
        if (prodotti == null || prodotti.length == 0 || prodotti.length != quantita.length) {
            System.out.println("Errore nei dati dei prodotti o delle quantità.");
            return;
        }

        try {
            LocalDate dataOrdine = LocalDate.parse(data);
            Ordine o = new Ordine(u, dataOrdine, prodotti, quantita);
            ordini.add(o);
            System.out.println("Ordine registrato con successo!");
        } catch (Exception e) {
            System.out.println("Errore nel formato della data dell'ordine.");
        }
    }

    public void visualizzaOrdine(int indice) {
        if (indice < 0 || indice >= ordini.size()) {
            System.out.println("Indice ordine errato.");
            return;
        }
        System.out.println(ordini.get(indice));
    }

    public boolean modificaOrdine(int indice, char stato) {
        if (indice < 0 || indice >= ordini.size()) {
            System.out.println("Indice ordine errato.");
            return false;
        }
        char sUpper = Character.toUpperCase(stato);
        if (sUpper != 'E' && sUpper != 'S' && sUpper != 'C' && sUpper != 'X') {
            System.out.println("Stato non valido. Usa: E=Effettuato, S=Spedito, C=Consegnato, X=Annullato");
            return false;
        }
        ordini.get(indice).setStato(sUpper);
        System.out.println("Stato dell'ordine aggiornato a: " + sUpper);
        return true;
    }

    // Calcolo dell'Incasso in un dato periodo (Traccia soddisfatta!)
    public void visualizzaIncassoPeriodo(LocalDate inizio, LocalDate fine) {
        double totale = 0;
        for (Ordine o : ordini) {
            if (o.getStato() != 'X') { // Non contiamo gli ordini annullati
                LocalDate dataOrdine = o.getData();
                // Controlla se la data è compresa tra inizio e fine (estremi compresi)
                if (!dataOrdine.isBefore(inizio) && !dataOrdine.isAfter(fine)) {
                    totale += o.getImporto();
                }
            }
        }
        System.out.printf("Incasso totale attivo nel periodo [%s / %s]: €%.2f%n", inizio, fine, totale);
    }

// Esportazione e Importazione
public void esportaDati(String percorsoFile) {
    FileOutputStream fileOut = null;
    ObjectOutputStream oos = null;

    try {
        fileOut = new FileOutputStream(percorsoFile);
        oos = new ObjectOutputStream(fileOut);

        oos.writeObject(utenti);
        oos.writeObject(prodotti);
        oos.writeObject(ordini);

        System.out.println("Backup completato con successo nel file: " + percorsoFile);

    } catch (IOException e) {
        System.out.println("Errore nell'esportazione: " + e.getMessage());

    } finally {
        try {
            if (oos != null) oos.close();
            if (fileOut != null) fileOut.close();
        } catch (IOException e) {
            System.out.println("Errore nella chiusura dei file: " + e.getMessage());
        }
    }
}

    public void importaDati(String percorsoFile) {
        FileInputStream fileIn = null;
        ObjectInputStream ois = null;
    
        try {
            fileIn = new FileInputStream(percorsoFile);
            ois = new ObjectInputStream(fileIn);
    
            utenti = (ArrayList<Utente>) ois.readObject();
            prodotti = (ArrayList<Prodotto>) ois.readObject();
            ordini = (ArrayList<Ordine>) ois.readObject();
    
            System.out.println("Dati ripristinati con successo!");
            System.out.println("Caricati: " + utenti.size() + " utenti, "
                    + prodotti.size() + " prodotti, " + ordini.size() + " ordini.");
    
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Errore nell'importazione dei dati: " + e.getMessage());
    
        } finally {
            try {
                if (ois != null) ois.close();
                if (fileIn != null) fileIn.close();
            } catch (IOException e) {
                System.out.println("Errore nella chiusura dei file: " + e.getMessage());
            }
        }
    }
    public ArrayList<Ordine> getOrdini() { return ordini; }
}