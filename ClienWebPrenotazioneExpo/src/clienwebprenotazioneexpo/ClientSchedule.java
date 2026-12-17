package clienwebprenotazioneexpo;


import java.util.List;

public class ClientSchedule {

    public static void main(String[] args) {

        ArchivioEJBService service = new ArchivioEJBService();

        ArchivioEJB port = service.getArchivioEJBPort();

        List<Archivio> lista = port.getSchedule();

        for (Archivio a : lista) {

            System.out.println(
                  a.getPosizioneExpo() + " | "
                + a.getNomeStand() + " | "
                + a.getId() + " | "
                + a.getInizioOcc() + " - "
                + a.getFineOcc() + " | "
                + a.getStatoPrenotazione() + " | "
                + a.getNomeEsp()
            );
        }
    }
}