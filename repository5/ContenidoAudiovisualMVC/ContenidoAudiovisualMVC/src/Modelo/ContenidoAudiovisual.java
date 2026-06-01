package Modelo;

public abstract class ContenidoAudiovisual {

    protected int id;
    protected String titulo;
    protected int anio;

    public ContenidoAudiovisual(int id,
                                String titulo,
                                int anio) {

        this.id = id;
        this.titulo = titulo;
        this.anio = anio;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnio() {
        return anio;
    }

    public abstract void mostrarInformacion();
}
