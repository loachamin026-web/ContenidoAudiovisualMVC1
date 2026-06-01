package principal;

import controlador.ControladorContenido;
import dao.ArchivoCSVDAO;
import vista.VistaConsola;

public class Main {

    public static void main(
            String[] args) {

        VistaConsola vista =
            new VistaConsola();

        ArchivoCSVDAO dao =
            new ArchivoCSVDAO();

        ControladorContenido controlador =
            new ControladorContenido(
                vista,
                dao);

        controlador.iniciar();
    }
}
