package ejercicio1;
import java.util.Scanner;
public class Ejercicio1 {
    public static void main(String[] args) {
       try (Scanner entrada = new Scanner(System.in)) { 
            System.out.print("Nombre: "); String nombre = entrada.nextLine(); 
            System.out.print("Edad: "); int edad = entrada.nextInt(); entrada.nextLine(); 
            System.out.print("Carrera: "); String carrera = entrada.nextLine(); 
            System.out.print("Estatura en metros: "); double estatura = entrada.nextDouble(); 
        } 
    } 
}
