import java.util.Scanner; 
public class ejercicio5 { 
    public static void main(String[] args) { 
        try (Scanner entrada = new Scanner(System.in)) { 
            System.out.print("Calificacion entre 0 y 10: "); double nota = entrada.nextDouble(); 
            if (nota >= 9) System.out.println("Excelente"); 
            else if (nota >= 8) System.out.println("Muy Bueno"); 
            else if (nota >= 7) System.out.println("Bueno"); 
            else if (nota >= 5) System.out.println("Regular"); 
            else System.out.println("Deficiente"); 
        } 
    } 
}