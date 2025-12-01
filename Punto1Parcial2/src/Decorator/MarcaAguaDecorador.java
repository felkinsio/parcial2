package Decorator;
import Config.ConfiguracionSistema;
import Reportes.Reporte;

public class MarcaAguaDecorador extends ReporteDecorador {

    public MarcaAguaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        // 🔹 Acceso al Singleton desde un DECORADOR
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        
        if (config.isMostrarMarcaAgua()) {
            return super.generarContenido() + "\nMarca de Agua (global)";
        } else {
            return super.generarContenido();
        }
    }
}