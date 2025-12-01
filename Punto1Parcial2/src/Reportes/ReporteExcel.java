package Reportes;

public class ReporteExcel implements Reporte {
    @Override
    public String generarContenido() {
        return "reporte en formato Excel";
    }
}
