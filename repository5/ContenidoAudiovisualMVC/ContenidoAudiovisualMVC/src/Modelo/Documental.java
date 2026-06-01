package Modelo;

public class Documental
extends ContenidoAudiovisual {

private String tema;

public Documental(int id,
              String titulo,
              int anio,
              String tema) {

super(id,titulo,anio);
this.tema = tema;
}

@Override
public void mostrarInformacion() {

System.out.println(
    "Documental: "
    + titulo +
    " Tema: "
    + tema);
  }
}