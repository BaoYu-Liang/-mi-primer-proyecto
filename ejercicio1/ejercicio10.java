import java.util.Scanner; 
/** @author Bao Yu Liang Farez */ 
public class ejercicio10 { 
    public static void main(String[] args) { 
       Scanner sc = new Scanner(System.in);
        int suma = 0;
        int numero;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el numero " + i + ": ");
            numero = sc.nextInt();
            suma += numero;
        }
        double promedio = (double) suma / 10;
        System.out.println("\nSuma = " + suma);
        System.out.println("Promedio = " + promedio);
    }
}
