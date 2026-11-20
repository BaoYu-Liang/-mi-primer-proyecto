import java.util.Scanner; 
/** Valida la contraseña java2026. @author Bao Yu Liang Farez */ 
public class ejercicio8 { 
    public static void main(String[] args) { 
        final String CLAVE = "java2026"; 
        try (Scanner entrada = new Scanner(System.in)) { 
            String contraseña; 
            do { 
                System.out.print("Ingrese la contraseña: "); 
                contraseña = entrada.nextLine(); 
                if (!contraseña.equals(CLAVE)) System.out.println("Contraseña incorrecta."); 
            } while (!contraseña.equals(CLAVE)); 
            System.out.println("Acceso concedido."); 
        } 
    } 
}