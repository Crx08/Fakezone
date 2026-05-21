import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class Ordine implements Serializable {
    private static final long serialVersionUID = 1L;

    private Utente utente;
    private LocalDate data;
    private ArrayList<Prodotto> prodotti;
    private ArrayList<Integer> quantita;
    private double importo;
    private char stato; // E = Effettuato, S = Spedito, C = Consegnato, X = Annullato

    // Il costruttore adesso accetta esattamente quello che invia Azienda.java
    public Ordine(Utente utente, LocalDate data, Prodotto[] prodottiArray, int[] quantitaArray) {
        this.utente = utente;
        this.data = data;
        this.stato = 'E'; // Un ordine appena inserito parte come 'Effettuato'
        this.prodotti = new ArrayList<>();
        this.quantita = new ArrayList<>();
        this.importo = 0.0;

        // Trasferiamo i dati dagli array fissi alle nostre ArrayList flessibili e calcoliamo il prezzo
        for (int i = 0; i < prodottiArray.length; i++) {
            this.prodotti.add(prodottiArray[i]);
            this.quantita.add(quantitaArray[i]);
            // Importo totale = somma di (costo prodotto * quantita acquistata)
            this.importo += prodottiArray[i].getCosto() * quantitaArray[i];
        }
    }

    public Utente getUtente() { return utente; }
    public LocalDate getData() { return data; }
    public ArrayList<Prodotto> getProdotti() { return prodotti; }
    public ArrayList<Integer> getQuantita() { return quantita; }
    public double getImporto() { return importo; }
    public char getStato() { return stato; }

    public void setStato(char stato) {
        this.stato = stato;
    }

    @Override
    public String toString() {
        return "Ordine dell'utente: " + utente.getNome() + " " + utente.getCognome() +
                "\nData: " + data + " | Stato: " + stato +
                "\nProdotti ordinati: " + prodotti +
                "\nQuantità per prodotto: " + quantita +
                "\nImporto Totale dell'ordine: €" + String.format("%.2f", importo);
    }
}