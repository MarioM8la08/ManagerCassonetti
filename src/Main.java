import java.time.LocalDate;
import java.util.List;
import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {
        GestoreCassonetti gestore = new GestoreCassonetti();

        Cassonetto[] cassonetti = {
                new Cassonetto("A1", Tipologia.GENERICO, new Coordinate(10, 20), 100, LocalDate.of(2024, 6, 1)),
                new Cassonetto("B2", Tipologia.VETRO, new Coordinate(15, 25), 80, LocalDate.of(2024, 6, 2)),
                new Cassonetto("C3", Tipologia.CARTA, new Coordinate(12, 22), 90, LocalDate.of(2024, 6, 3)),
                new Cassonetto("D4", Tipologia.VETRO, new Coordinate(11, 21), 70, LocalDate.of(2024, 6, 4)),
        };


        for (Cassonetto c : cassonetti) {
            gestore.addCassonetto(c);
        }

        System.out.println("Test getCassonetto (A1): " + gestore.getCassonetto("A1"));

        List<Cassonetto> vetro = gestore.CassonettiByTipologia(Tipologia.VETRO);
        System.out.println("Cassonetti di tipo VETRO:");
        for (Cassonetto c : vetro) {
            System.out.println(c.getCodiceID());
        }

        List<Cassonetto> zona = gestore.ricercaCassonettoByZona(10, 13, 20, 23);
        System.out.println("Cassonetti nella zona (10-13, 20-23):");
        for (Cassonetto c : zona) {
            System.out.println(c.getCodiceID());
        }

        gestore.updateSvuotamento("A1", LocalDate.of(2024, 6, 2));
        System.out.println("Nuovo svuotamento di A1: " + gestore.getCassonetto("A1").getSvuotamento());

        gestore.removeCassonetto(cassonetti[0]);
        System.out.println("Dopo rimozione A1, getCassonetto(A1): " + gestore.getCassonetto("A1"));
    }
}
