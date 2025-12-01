package Reportes;

public class ReportePDF implements Reporte {
    @Override
    public String generarContenido() {
        return "reporte en formato PDF";
    }
}
