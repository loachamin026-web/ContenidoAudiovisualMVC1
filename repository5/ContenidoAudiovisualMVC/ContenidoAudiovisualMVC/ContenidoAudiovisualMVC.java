package test;

import Org.junit.jupiter.api;
import Modelo.Pelicula;

class PeliculaTest {

      //@Test
    void pruebaTitulo() {

        Pelicula pelicula =
                new Pelicula(
                        1,
                        "Avatar",
                        2009,
                        "Cameron");

        assertequals(
                "Avatar",
                pelicula.getTitulo());
    }

	  private void assertequals(String string, String titulo) {
		// TODO Auto-generated method stub
		
	  }
}
