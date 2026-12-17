package prenotaioneexpo;
import java.io.Serializable;

public class ArchivioDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String stato;

    public ArchivioDTO() {
    }

    public ArchivioDTO(int id, String stato) {
        this.id = id;
        this.stato = stato;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }
}