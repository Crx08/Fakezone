import java.io.Serializable;
import java.util.ArrayList;

public class Prodotto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String codice;
    private String descrizione;
    private ArrayList<String> immagini; // Corretto il punto e virgola mancante
    private double costo;

    public Prodotto(String codice, String descrizione, double costo) {
        this.codice = codice;
        this.descrizione = descrizione;
        this.costo = costo;
        this.immagini = new ArrayList<>(); // Inizializziamo la lista vuota per le immagini
    }

    // Metodo per aggiungere un'immagine alla lista (chiamato da Azienda.java)
    public void aggiungiImmagine(String percorsoImmagine) {
        this.immagini.add(percorsoImmagine);
    }

    public String getCodice() { return codice; }
    public void setCodice(String codice) { this.codice = codice; }
    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }
    public ArrayList<String> getImmagini() { return immagini; }
    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }

    @Override
    public String toString() {
        return "Prodotto [Codice=" + codice + ", Descrizione=" + descrizione +
                ", Costo=€" + costo + ", Immagini=" + immagini + "]";
    }
}