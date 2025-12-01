import Config.ConfiguracionSistema;
import Decorator.EncabezadoDecorador;
import Decorator.MarcaAguaDecorador;
import Decorator.PieConFechaDecorador;
import Factory.ReporteFactory;
import Reportes.Reporte;

public class Main {

    public static void main(String[] args) {
        //punto 3 configuracion sistema
    
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        config.setDirectorioSalida("/user/reportes/");
        config.setFormatoPorDefecto("pdf");
        config.setMostrarMarcaAgua(true);
        
        //punto 1

        //pprueba reporte pdf 
        String tipoReporte = "pdf"; 

        Reporte reporte = ReporteFactory.crearReporte(tipoReporte);
        System.out.println(reporte.generarContenido());
        System.out.println("--------------------------------------------");

        //prueba reporte excel
        tipoReporte = "excel";
        
        reporte = ReporteFactory.crearReporte(tipoReporte);
        System.out.println(reporte.generarContenido());

        //punto 2
        System.out.println("-----------------------------------------------------");
        
        reporte = new EncabezadoDecorador(reporte);
        reporte = new MarcaAguaDecorador(reporte);
        reporte = new PieConFechaDecorador(reporte);

        System.out.println(reporte.generarContenido());
        System.out.println("-----------------------------------------------------");

        //punto 3 prueba configuracion sistema
        reporte = ReporteFactory.crearReporte(config.getFormatoPorDefecto());

        System.out.println("Directorio salida actual: " + config.getDirectorioSalida());
        System.out.println("=================================");
        System.out.println(reporte.generarContenido());

        //cambiar configuracion para pruebas
        config.setMostrarMarcaAgua(false);

        Reporte otroReporte = ReporteFactory.crearReporte("html");
        otroReporte = new MarcaAguaDecorador(otroReporte);

        System.out.println("\n=== Otro reporte sin marca de agua ===");
        System.out.println(otroReporte.generarContenido());
    }
}
