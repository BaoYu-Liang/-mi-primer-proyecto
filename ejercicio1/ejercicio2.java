import java.util.Scanner; 
public class Ejercicio2 { 
    public static void main(String[] args) { 
        try (Scanner entrada = new Scanner(System.in)) { 
            System.out.print("Primer numero entero: "); 
            int a = entrada.nextInt(); 
            System.out.print("Segundo numero entero: "); 
            int b = entrada.nextInt(); 
            System.out.println("Suma: " + (a + b)); 
            System.out.println("Resta: " + (a - b)); 
            System.out.println("Multiplicacion: " + (a * b)); 
            if (b != 0) { 
                System.out.println("Division: " + ((double) a / b)); 
                System.out.println("Residuo: " + (a % b)); 
            } else { 
                System.out.println("División y residuo no definidos porque el divisor es cero."); 
            } 
        } 
    } 
}