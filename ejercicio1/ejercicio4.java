import java.util.Scanner; 
public class ejercicio4 { 
    public static void main(String[] args) { 
        try (Scanner entrada = new Scanner(System.in)) { 
            System.out.print("Ingrese la nota: "); double nota = entrada.nextDouble(); 
            if (nota >= 7) System.out.println("Aprobado"); 
            else System.out.println("Reprobado"); 
        } 
    } 
}
