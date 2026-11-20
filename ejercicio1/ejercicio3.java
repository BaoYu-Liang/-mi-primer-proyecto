import java.util.Scanner; 
public class ejercicio3 { 
    public static void main(String[] args) { 
        try (Scanner entrada = new Scanner(System.in)) { 
            System.out.print("Ingrese la edad: "); int edad = entrada.nextInt(); 
            if (edad >= 18) { 
                System.out.println("Es mayor de edad."); 
            } 
        } 
    } 
}