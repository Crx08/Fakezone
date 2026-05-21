import java.io.Serializable;
import java.time.LocalDate;

public class Utente implements Serializable {
    private static final long serialVersionUID = 1L;

    private int userID;
    private String password;
    private String nome;
    private String cognome;
    private LocalDate dataNascita;
    private char sesso;
    private String codiceFiscale;
    private String email;
    private String indirizzo;
    private String telefono;

    public Utente(int userID, String password, String nome, String cognome,
                  LocalDate dataNascita, String codiceFiscale, char sesso,
                  String email, String indirizzo, String telefono) {
        this.userID = userID;
    
        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNascita;
        this.codiceFiscale = codiceFiscale;
        this.sesso = sesso;
        this.email = email;
        this.indirizzo = indirizzo;
        this.telefono = telefono;
    }
    // Getter e Setter standard
    public int getUserID() { return userID; }
    public void setUserID(int userID) { this.userID = userID; }
    public String getPassword() { return password; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }
    public LocalDate getDataNascita() { return dataNascita; }
    public void setDataNascita(LocalDate dataNascita) { this.dataNascita = dataNascita; }
    public char getSesso() { return sesso; }
    public void setSesso(char sesso) { this.sesso = sesso; }
    public String getCodiceFiscale() { return codiceFiscale; }
    public void setCodiceFiscale(String codiceFiscale) { this.codiceFiscale = codiceFiscale; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getIndirizzo() { return indirizzo; }
    public void setIndirizzo(String indirizzo) { this.indirizzo = indirizzo; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return "Utente [ID=" + userID + ", Nome=" + nome + ", Cognome=" + cognome +
                ", Password=" + password + ", Email=" + email + "]";
    }
}