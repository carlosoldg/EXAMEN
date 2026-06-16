import java.util.Scanner; 
public class SumaNumeros { 
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
System.out.print("Introduce el primer número: "); 
int numero1 = scanner.nextInt();  
System.out.print("Introduce el segundo número: "); 
int numero2 = scanner.nextInt(); 
s 
int suma = numero1 - numero2; 
// Mostrar el resultado de la suma 
System.out.println("La suma de " + numero1 + " y " + numero2 + " es: " + suma); 
// Cerrar el scanner 
scanner.close(); 
} 
} 