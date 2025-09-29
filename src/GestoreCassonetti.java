import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestoreCassonetti {
    private List <Cassonetto> cassonetti;

    public GestoreCassonetti() {
        this.cassonetti = new ArrayList<Cassonetto>();
    }

    public void addCassonetto(Cassonetto cassonetto) {
        this.cassonetti.add(cassonetto);
    }

    public Cassonetto getCassonetto(String codiceID) {
        for (Cassonetto c : cassonetti) {
            if (c.getCodiceID().equals(codiceID)) {
                return c;
            }
        }
        return null;
    }

    public void removeCassonetto(Cassonetto cassonetto) {
        this.cassonetti.remove(cassonetto);
    }

    public void updateSvuotamento(String codiceID, LocalDate newSvuotamento) {
        Cassonetto c = getCassonetto(codiceID);
        if (c != null) {
            c.setSvuotamento(newSvuotamento);
        }
    }

    public List<Cassonetto> CassonettiByTipologia(Tipologia tipologia) {
        List<Cassonetto> result = new ArrayList<Cassonetto>();
        for (Cassonetto c : cassonetti) {
            if (c.getTipologia() == tipologia) {
                result.add(c);
            }
        }
        return result;
    }

    public List<Cassonetto> ricercaCassonettoByZona(double xMin, double xMax, double yMin, double yMax) {
        List<Cassonetto> result = new ArrayList<Cassonetto>();
        for (Cassonetto c : cassonetti) {
            Coordinate coord = c.getCoordinate();
            if (coord.getX() >= xMin && coord.getX() <= xMax && coord.getY() >= yMin && coord.getY() <= yMax) {
                result.add(c);
            }
        }
        return result;
    }
}
