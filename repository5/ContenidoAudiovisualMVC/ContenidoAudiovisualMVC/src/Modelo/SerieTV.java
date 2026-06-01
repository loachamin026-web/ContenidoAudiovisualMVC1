package Modelo;

public class SerieTV
extends ContenidoAudiovisual {

private int temporadas;

public SerieTV(int id,
           String titulo,
           int anio,
           int temporadas) {

super(id,titulo,anio);
this.temporadas = temporadas;
}

@Override
public void mostrarInformacion() {

System.out.println(
    "Serie: "
    + titulo +
    " Temporadas: "
    + temporadas);
  }
}
