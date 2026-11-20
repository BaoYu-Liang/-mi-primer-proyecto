import java.util.Scanner; 
/** Imprime una tabla de multiplicar del 1 al 12. @author Bao Yu Liang Farez */ 
public class ejercicio9 { 
    public static void main(String[] args) { 
        try (Scanner entrada = new Scanner(System.in)) { 
            System.out.print("Ingrese un numero entero: ");
            int numero = entrada.nextInt(); 
            for (int i = 1; i <= 12; i++) { 
                System.out.println(numero + " x " + i + " = " + (numero * i));
            } 
        } 
    } 
}