package Config;

public class ConfiguracionSistema {

    private static ConfiguracionSistema instancia;

    private String directorioSalida = "/reportes/";
    private String formatoPorDefecto = "pdf";
    private boolean mostrarMarcaAgua = true;

    private ConfiguracionSistema() {}

    public static ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }

    public String getDirectorioSalida() { return directorioSalida; }
    public void setDirectorioSalida(String d) { directorioSalida = d; }

    public String getFormatoPorDefecto() { return formatoPorDefecto; }
    public void setFormatoPorDefecto(String f) { formatoPorDefecto = f; }

    public boolean isMostrarMarcaAgua() { return mostrarMarcaAgua; }
    public void setMostrarMarcaAgua(boolean m) { mostrarMarcaAgua = m; }
}