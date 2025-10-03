/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.deber16;

/**
 *
 * @author User
 */
  import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class Deber16 {

    public static void main(String[] args) {
        // Escritura del archivo
        try (FileWriter fw = new FileWriter("mis_notas.txt");
             PrintWriter pw = new PrintWriter(fw)) {
            
          // Escribimos varias líneas de notas personales
            pw.println("Hoy es un buen día para sonreír y agradecer lo que tienes.");
            pw.println("No hay atajos para llegar a donde vale la pena ir.");
            pw.println("La perseverancia es lo que convierte los fracasos en triunfos.");
            
            System.out.println("Archivo escrito correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
            // Lectura del archivo
        try (BufferedReader br = new BufferedReader(new FileReader("mis_notas.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
