package dao;

import interfaces.Persistencia;
import java.io.BufferedReader;
import java.io.FileReader;

public class ArchivoCSVDAO implements Persistencia{ 
     
    @Override
    public void guardar(String archivo) {

        System.out.println(
            "Guardando en "
            + archivo);
    }
    @Override
    public void leer(String archivo) {

        System.out.println(
            "Leyendo "
            + archivo); 
    }
    public void leerPeliculas() {

        try {

            BufferedReader br =
                new BufferedReader(
                new FileReader(
                "peliculas.csv"));

            String linea;

            while((linea =
                br.readLine()) != null) {

                System.out.println(linea);
            }

            br.close();}

        catch(Exception e) {

            e.printStackTrace();
            }
    }}