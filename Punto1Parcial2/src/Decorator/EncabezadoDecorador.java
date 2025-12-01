package Decorator;
import Reportes.Reporte;

public class EncabezadoDecorador extends ReporteDecorador {

    public EncabezadoDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return "encabezado personalizado\n"
                + super.generarContenido();
    }
}