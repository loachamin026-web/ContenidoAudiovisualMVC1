package interfaces;

public interface Persistencia {

    void guardar(String archivo);

    void leer(String archivo);
}