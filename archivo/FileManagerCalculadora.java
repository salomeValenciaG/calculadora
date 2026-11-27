package calculadora.archivo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileManagerCalculadora {
   public static List<String> leerArchivo(File historial){
       //lista que almacena el contenido del archivo
       final var lista=new ArrayList<String>();
       try{
           //Scanner lee el archivo linea por linea
           final var sc = new Scanner(historial);
           while(sc.hasNextLine()){
               lista.add(sc.nextLine());
           }
           sc.close();
       }catch(FileNotFoundException e){
           System.err.println("Error: No se pudo abrir el archivo"+ e.getMessage());
       }
       return lista;
    }

    public static void escribirArchivo(File historial, List<String>lista){
       try{
           //FileWriter escribe texto dentro del archivo
           final var escribirArchi=new FileWriter(historial);

           //recorrer la lista
           for(var linea:lista){
               //escribe cada linea con un slato de linea
               final var lineaEscribir=String.format("%s%n", linea);
               escribirArchi.write(lineaEscribir);
           }
           escribirArchi.close();
       }catch(IOException e){
           System.err.println("Error, No s epuede escribir en el archivo"+e.getMessage());
       }
    }
}


