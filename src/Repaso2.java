
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Xxped
 */
public class Repaso2 {

    /**
     * @param args the command line arguments
     */
    public static void OperacionesVectores(String[] args) {
        // TODO code application logic here
    
        System.out.println("\n=== MENÚ DE OPERACIONES CON VECTORES ===");
        System.out.println("1. (2a + 3b)");
        System.out.println("2. (a + b + c)");
        System.out.println("3. (a - b)");
        System.out.println("4. (3c - 5a)");
        System.out.println("5. (a - c) + (3b - 4a)");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción (1-6): ");
    }
     
    public static int[] ingresarVector(String nombre, Scanner scanner) {
        int[] vector = new int[3];
        System.out.println("\nIngrese los valores del vector " + nombre + ":");
        for (int i = 0; i < 3; i++) {
            System.out.print("Componente " + (i + 1) + ": ");
            vector[i] = scanner.nextInt();
        }
        return vector;
    }
    
   
    public static void mostrarVector(String nombre, int[] vector) {
        System.out.print(nombre + " = (");
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i]);
            if (i < vector.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println(")");
    }
    
    
    public static int[] sumarVectores(int[] a, int[] b) {
        int[] resultado = new int[3];
        for (int i = 0; i < 3; i++) {
            resultado[i] = a[i] + b[i];
        }
        return resultado;
    }
    
    
    public static int[] restarVectores(int[] a, int[] b) {
        int[] resultado = new int[3];
        for (int i = 0; i < 3; i++) {
            resultado[i] = a[i] - b[i];
        }
        return resultado;
    }
    
    
    public static int[] multiplicarPorEscalar(int escalar, int[] vector) {
        int[] resultado = new int[3];
        for (int i = 0; i < 3; i++) {
            resultado[i] = escalar * vector[i];
        }
        return resultado;
    }
    
    
    public static void opcion1(int[] a, int[] b) {
        System.out.println("\n--- Operación: (2a + 3b) ---");
        mostrarVector("a", a);
        mostrarVector("b", b);
        
        int[] dosA = multiplicarPorEscalar(2, a);
        int[] tresB = multiplicarPorEscalar(3, b);
        int[] resultado = sumarVectores(dosA, tresB);
        
        mostrarVector("2a", dosA);
        mostrarVector("3b", tresB);
        mostrarVector("Resultado (2a + 3b)", resultado);
    }
    
  
    public static void opcion2(int[] a, int[] b, int[] c) {
        System.out.println("\n--- Operación: (a + b + c) ---");
        mostrarVector("a", a);
        mostrarVector("b", b);
        mostrarVector("c", c);
        
        int[] ab = sumarVectores(a, b);
        int[] resultado = sumarVectores(ab, c);
        
        mostrarVector("a + b", ab);
        mostrarVector("Resultado (a + b + c)", resultado);
    }
    
   
    public static void opcion3(int[] a, int[] b) {
        System.out.println("\n--- Operación: (a - b) ---");
        mostrarVector("a", a);
        mostrarVector("b", b);
        
        int[] resultado = restarVectores(a, b);
        mostrarVector("Resultado (a - b)", resultado);
    }
    
    
    public static void opcion4(int[] a, int[] c) {
        System.out.println("\n--- Operación: (3c - 5a) ---");
        mostrarVector("a", a);
        mostrarVector("c", c);
        
        int[] tresC = multiplicarPorEscalar(3, c);
        int[] cincoA = multiplicarPorEscalar(5, a);
        int[] resultado = restarVectores(tresC, cincoA);
        
        mostrarVector("3c", tresC);
        mostrarVector("5a", cincoA);
        mostrarVector("Resultado (3c - 5a)", resultado);
    }
    
   
    public static void opcion5(int[] a, int[] b, int[] c) {
        System.out.println("\n--- Operación: (a - c) + (3b - 4a) ---");
        mostrarVector("a", a);
        mostrarVector("b", b);
        mostrarVector("c", c);
        
        int[] aMenosC = restarVectores(a, c);
        int[] tresB = multiplicarPorEscalar(3, b);
        int[] cuatroA = multiplicarPorEscalar(4, a);
        int[] tresBMenosCuatroA = restarVectores(tresB, cuatroA);
        int[] resultado = sumarVectores(aMenosC, tresBMenosCuatroA);
        
        mostrarVector("(a - c)", aMenosC);
        mostrarVector("(3b - 4a)", tresBMenosCuatroA);
        mostrarVector("Resultado final", resultado);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PROGRAMA DE OPERACIONES CON VECTORES ===");
        
        // Ingresar los vectores
        int[] a = ingresarVector("a", scanner);
        int[] b = ingresarVector("b", scanner);
        int[] c = ingresarVector("c", scanner);
        
        int opcion;
        
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    opcion1(a, b);
                    break;
                case 2:
                    opcion2(a, b, c);
                    break;
                case 3:
                    opcion3(a, b);
                    break;
                case 4:
                    opcion4(a, c);
                    break;
                case 5:
                    opcion5(a, b, c);
                    break;
                case 6:
                    System.out.println("\n¡Gracias por usar el programa! ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("\n❌ Opción inválida. Por favor, seleccione una opción del 1 al 6.");
            }
            
            if (opcion != 6) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine(); 
                scanner.nextLine(); 
            }
            
        } while (opcion != 6);
        
        scanner.close();
    }
     }
    

