package clienwebprenotazioneexpo;


public class ClientInteressati {

    public static void main(String[] args) {

        ArchivioEJBService service = new ArchivioEJBService();

        ArchivioEJB port = service.getArchivioEJBPort();

        port.incrementaInteressati(1);
    }
}