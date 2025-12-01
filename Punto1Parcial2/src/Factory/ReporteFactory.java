package Factory;
import Config.ConfiguracionSistema;
import Reportes.Reporte;
import Reportes.ReporteExcel;
import Reportes.ReporteHTML;
import Reportes.ReportePDF;

public class ReporteFactory {

    //consultar la configuracion del sistema desde la fabrica
    ConfiguracionSistema config = ConfiguracionSistema.getInstancia();

    public static Reporte crearReporte(String tipo) {
        switch (tipo.toLowerCase()) {
            case "pdf":
                return new ReportePDF();
            case "excel":
                return new ReporteExcel();
            case "html":
                return new ReporteHTML();
            default:
                throw new IllegalArgumentException("Formato no soportado");
        }
    }
}
