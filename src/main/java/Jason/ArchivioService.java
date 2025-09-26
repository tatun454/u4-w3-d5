package Jason;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class ArchivioService {
    public void aggiungiElemento(ElementoCatalogo elemento) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(elemento);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void rimuoviElementoByIsbn(String isbn) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            ElementoCatalogo elemento = em.find(ElementoCatalogo.class, isbn);
            if (elemento != null) {
                em.remove(elemento);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public ElementoCatalogo cercaPerIsbn(String isbn) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(ElementoCatalogo.class, isbn);
        } finally {
            em.close();
        }
    }

    public List<ElementoCatalogo> cercaPerAnno(int anno) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<ElementoCatalogo> query = em.createQuery(
                "SELECT e FROM ElementoCatalogo e WHERE e.annoPubblicazione = :anno", ElementoCatalogo.class);
            query.setParameter("anno", anno);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Libro> cercaPerAutore(String autore) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Libro> query = em.createQuery(
                "SELECT l FROM Libro l WHERE l.autore = :autore", Libro.class);
            query.setParameter("autore", autore);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<ElementoCatalogo> cercaPerTitolo(String titolo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<ElementoCatalogo> query = em.createQuery(
                "SELECT e FROM ElementoCatalogo e WHERE LOWER(e.titolo) LIKE LOWER(:titolo)", ElementoCatalogo.class);
            query.setParameter("titolo", "%" + titolo + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Prestito> cercaPrestitiPerNumeroTessera(String numeroTessera) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Prestito> query = em.createQuery(
                "SELECT p FROM Prestito p WHERE p.utente.numeroTessera = :numeroTessera AND p.dataRestituzioneEffettiva IS NULL", Prestito.class);
            query.setParameter("numeroTessera", numeroTessera);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<Prestito> cercaPrestitiScadutiNonRestituiti() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Prestito> query = em.createQuery(
                "SELECT p FROM Prestito p WHERE p.dataRestituzioneEffettiva IS NULL AND p.dataRestituzionePrevista < CURRENT_DATE", Prestito.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
