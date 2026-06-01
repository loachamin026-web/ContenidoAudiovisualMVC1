package controlador;
import dao.ArchivoCSVDAO;
import vista.VistaConsola;

public class ControladorContenido {

    private VistaConsola vista;
    private ArchivoCSVDAO dao;

    public ControladorContenido(
            VistaConsola vista,
            ArchivoCSVDAO dao) {

        this.vista = vista;
        this.dao = dao;
    }

    public void iniciar() {

        vista.mostrarMensaje(
            "Sistema iniciado");

        dao.leerPeliculas();
    }
}
