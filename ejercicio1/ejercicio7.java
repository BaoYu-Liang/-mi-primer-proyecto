import java.util.Scanner; 
/**@author Bao Yu Liang Farez */ 
public class ejercicio7 { 
    public static void main(String[] args) { 
        try (Scanner entrada = new Scanner(System.in)) { 
            int cantidad = 0; 
            long suma = 0; 
            System.out.print("Ingrese un numero positivo o uno negativo para terminar: "); 
            int numero = entrada.nextInt(); 
            while (numero >= 0) { 
                cantidad++; suma += numero; 
                System.out.print("Ingrese otro numero: "); 
                numero = entrada.nextInt(); 
            } 
            System.out.println("Cantidad de numeros ingresados: " + cantidad); 
            System.out.println("Suma total: " + suma); 
        } 
    } 
}