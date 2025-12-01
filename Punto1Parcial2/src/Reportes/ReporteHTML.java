package Reportes;

public class ReporteHTML implements Reporte {
    @Override
    public String generarContenido() {
        return "reporte en formato HTML";
    }
}
