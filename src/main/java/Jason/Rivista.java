package Jason;

import jakarta.persistence.*;

@Entity
@Table(name = "rivista")
@PrimaryKeyJoinColumn(name = "isbn")
public class Rivista extends ElementoCatalogo {
    @Enumerated(EnumType.STRING)
    private Periodicita periodicita;

    public Rivista() {}

    public Periodicita getPeriodicita() {
        return periodicita;
    }
    public void setPeriodicita(Periodicita periodicita) {
        this.periodicita = periodicita;
    }
}
