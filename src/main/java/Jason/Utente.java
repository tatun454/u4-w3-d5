package Jason;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "utente")
public class Utente {
    @Id
    @Column(name = "numero_tessera", unique = true, nullable = false)
    private String numeroTessera;
    private String nome;
    private String cognome;
    @Convert(converter = LocalDateAttributeConverter.class)
    private LocalDate dataNascita;

    @OneToMany(mappedBy = "utente", cascade = CascadeType.ALL)
    private Set<Prestito> prestiti = new HashSet<>();

    public Utente() {}

    public String getNumeroTessera() { return numeroTessera; }
    public void setNumeroTessera(String numeroTessera) { this.numeroTessera = numeroTessera; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }
    public LocalDate getDataNascita() { return dataNascita; }
    public void setDataNascita(LocalDate dataNascita) { this.dataNascita = dataNascita; }
    public Set<Prestito> getPrestiti() { return prestiti; }
    public void setPrestiti(Set<Prestito> prestiti) { this.prestiti = prestiti; }
}