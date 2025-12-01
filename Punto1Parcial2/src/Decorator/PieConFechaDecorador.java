package Decorator;
import Reportes.Reporte;
import java.time.LocalDate;

public class PieConFechaDecorador extends ReporteDecorador {

    public PieConFechaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return super.generarContenido()
                + "\nFecha: " + LocalDate.now();
    }
}