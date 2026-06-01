package Modelo;

public class Pelicula
extends ContenidoAudiovisual {

private String director;

public Pelicula(int id,
            String titulo,
            int anio,
            String director) {

super(id,titulo,anio);
this.director = director;
}

public String getDirector() {
return director;
}

@Override
public void mostrarInformacion() {

System.out.println(
    "Pelicula: "
    + titulo +
    " Director: "
    + director);
}
}
