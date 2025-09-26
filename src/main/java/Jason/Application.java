package Jason;

import jakarta.persistence.EntityManager;

public class Application {
    public static void main(String[] args) {
        ArchivioService archivio = new ArchivioService();

        // Aggiunta di un libro
        Libro libro = new Libro();
        libro.setIsbn("1234567890");
        libro.setTitolo("Il Signore degli Anelli");
        libro.setAnnoPubblicazione(1954);
        libro.setNumeroPagine(1200);
        libro.setAutore("J.R.R. Tolkien");
        libro.setGenere("Fantasy");
        archivio.aggiungiElemento(libro);
        System.out.println("Libro aggiunto!");

        // Aggiunta di una rivista
        Rivista rivista = new Rivista();
        rivista.setIsbn("9876543210");
        rivista.setTitolo("Focus");
        rivista.setAnnoPubblicazione(2023);
        rivista.setNumeroPagine(100);
        rivista.setPeriodicita(Periodicita.MENSILE);
        archivio.aggiungiElemento(rivista);
        System.out.println("Rivista aggiunta!");

        // Ricerca per ISBN
        ElementoCatalogo trovato = archivio.cercaPerIsbn("1234567890");
        System.out.println(trovato != null ? "Trovato: " + trovato.getTitolo() : "Nessun elemento trovato con questo ISBN.");

        // Ricerca per anno pubblicazione
        System.out.println("Elementi pubblicati nel 2023:");
        for (ElementoCatalogo e : archivio.cercaPerAnno(2023)) {
            System.out.println(e.getTitolo());
        }

        // Ricerca per autore
        System.out.println("Libri di J.R.R. Tolkien:");
        for (Libro l : archivio.cercaPerAutore("J.R.R. Tolkien")) {
            System.out.println(l.getTitolo());
        }

        // Ricerca per titolo o parte di esso
        System.out.println("Elementi con 'Signore' nel titolo:");
        for (ElementoCatalogo e : archivio.cercaPerTitolo("Signore")) {
            System.out.println(e.getTitolo());
        }

        // Simulazione utente e prestito
        Utente utente = new Utente();
        utente.setNumeroTessera("T123");
        utente.setNome("Mario");
        utente.setCognome("Rossi");
        utente.setDataNascita(java.time.LocalDate.of(1990, 1, 1));
        Prestito prestito = new Prestito();
        prestito.setUtente(utente);
        prestito.setElementoPrestato(libro);
        prestito.setDataInizioPrestito(java.time.LocalDate.now().minusDays(40));
        prestito.setDataRestituzionePrevista(java.time.LocalDate.now().minusDays(10));
        prestito.setDataRestituzioneEffettiva(null);
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(utente);
        em.persist(prestito);
        em.getTransaction().commit();
        em.close();

        // Ricerca prestiti attivi per tessera
        System.out.println("Prestiti attivi per tessera T123:");
        for (Prestito p : archivio.cercaPrestitiPerNumeroTessera("T123")) {
            System.out.println(p.getElementoPrestato().getTitolo());
        }

        // Ricerca prestiti scaduti e non restituiti
        System.out.println("Prestiti scaduti e non restituiti:");
        for (Prestito p : archivio.cercaPrestitiScadutiNonRestituiti()) {
            System.out.println(p.getElementoPrestato().getTitolo());
        }

        // Rimozione di un elemento tramite ISBN
        archivio.rimuoviElementoByIsbn("9876543210");
        System.out.println("Rivista rimossa!");
    }
}
