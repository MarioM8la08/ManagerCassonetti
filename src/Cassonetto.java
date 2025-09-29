import java.time.LocalDate;
import java.util.Objects;

public class Cassonetto {
    private String codiceID;
    private Tipologia tipologia;
    private Coordinate coordinate;
    private double volume;
    private LocalDate svuotamento;

    public Cassonetto(String codiceID, Tipologia tipologia, Coordinate coordinate, double volume, LocalDate svuotamento) {
        this.codiceID = codiceID;
        this.tipologia = tipologia;
        this.coordinate = coordinate;
        this.volume = volume;
        this.svuotamento = svuotamento;
    }
    public String getCodiceID() {
        return codiceID;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cassonetto that = (Cassonetto) o;
        return Double.compare(volume, that.volume) == 0 && Objects.equals(codiceID, that.codiceID) && tipologia == that.tipologia && Objects.equals(coordinate, that.coordinate) && Objects.equals(svuotamento, that.svuotamento);
    }

    public void setSvuotamento(LocalDate svuotamento) {
        this.svuotamento = svuotamento;
    }

    public Tipologia getTipologia() {
        return tipologia;
    }

    public void setTipologia(Tipologia tipologia) {
        this.tipologia = tipologia;
    }

    public Coordinate getCoordinate() {
        return coordinate;
    }

    @Override
    public String toString() {
        return "Cassonetto{" +
                "codiceID='" + codiceID + '\'' +
                ", tipologia=" + tipologia +
                ", coordinate=" + coordinate +
                ", volume=" + volume +
                ", svuotamento='" + svuotamento + '\'' +
                '}';
    }

    public LocalDate getSvuotamento() {
        return svuotamento;
    }
}
