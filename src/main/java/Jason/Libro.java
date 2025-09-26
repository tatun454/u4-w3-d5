package Jason;

import jakarta.persistence.*;

@Entity
@Table(name = "libro")
@PrimaryKeyJoinColumn(name = "isbn")
public class Libro extends ElementoCatalogo {

    private String autore;
    private String genere;

    public Libro() {}

    public String getAutore() { return autore; }
    public void setAutore(String autore) { this.autore = autore; }
    public String getGenere() { return genere; }
    public void setGenere(String genere) { this.genere = genere; }
}