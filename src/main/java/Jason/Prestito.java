package Jason;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "prestito")
public class Prestito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "numero_tessera", nullable = false)
    private Utente utente;

    @ManyToOne
    @JoinColumn(name = "isbn", nullable = false)
    private ElementoCatalogo elementoPrestato;

    @Convert(converter = LocalDateAttributeConverter.class)
    private LocalDate dataInizioPrestito;

    @Convert(converter = LocalDateAttributeConverter.class)
    private LocalDate dataRestituzionePrevista;

    @Convert(converter = LocalDateAttributeConverter.class)
    private LocalDate dataRestituzioneEffettiva;

    public Prestito() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Utente getUtente() { return utente; }
    public void setUtente(Utente utente) { this.utente = utente; }
    public ElementoCatalogo getElementoPrestato() { return elementoPrestato; }
    public void setElementoPrestato(ElementoCatalogo elementoPrestato) { this.elementoPrestato = elementoPrestato; }
    public LocalDate getDataInizioPrestito() { return dataInizioPrestito; }
    public void setDataInizioPrestito(LocalDate dataInizioPrestito) { this.dataInizioPrestito = dataInizioPrestito; }
    public LocalDate getDataRestituzionePrevista() { return dataRestituzionePrevista; }
    public void setDataRestituzionePrevista(LocalDate dataRestituzionePrevista) { this.dataRestituzionePrevista = dataRestituzionePrevista; }
    public LocalDate getDataRestituzioneEffettiva() { return dataRestituzioneEffettiva; }
    public void setDataRestituzioneEffettiva(LocalDate dataRestituzioneEffettiva) { this.dataRestituzioneEffettiva = dataRestituzioneEffettiva; }
}