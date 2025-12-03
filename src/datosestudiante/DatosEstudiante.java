/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package datosestudiante;

/**
 *
 * @author emily
 */import java.util.Scanner;
public class DatosEstudiante {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingresa tu carrera: ");
        String carrera = entrada.nextLine();

        System.out.print("Ingresa tu semestre: ");
        int semestre = entrada.nextInt();

        System.out.println("Hola " + nombre + ", estudias " + carrera + " y vas en el semestre " + semestre + ".");

        entrada.close();
    }
}
        // TODO code application logic here
