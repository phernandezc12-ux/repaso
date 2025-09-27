/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Xxped
 */
public class repaso {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         System.out.println("\n=== MENÚ DE OPERACIONES CON MATRICES ===");
        System.out.println("1. -2A + 3B");
        System.out.println("2. 2B - 4A");
        System.out.println("3. A - B");
        System.out.println("4. B + 3A");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción (1-5): ");
    }
    
   
    public static int[][] ingresarMatriz(String nombre, int filas, int columnas, Scanner scanner) {
        int[][] matriz = new int[filas][columnas];
        System.out.println("\nIngrese los valores de la matriz " + nombre + " (" + filas + "x" + columnas + "):");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(nombre + "[" + (i+1) + "][" + (j+1) + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }
        return matriz;
    }
    
  
    public static void mostrarMatriz(String nombre, int[][] matriz) {
        System.out.println("\nMatriz " + nombre + ":");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.printf("%4d", matriz[i][j]);
            }
            System.out.println();
        }
    }
    
    
    public static int[][] sumarMatrices(int[][] a, int[][] b) {
        int filas = a.length;
        int columnas = a[0].length;
        int[][] resultado = new int[filas][columnas];
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = a[i][j] + b[i][j];
            }
        }
        return resultado;
    }
    
    
    public static int[][] restarMatrices(int[][] a, int[][] b) {
        int filas = a.length;
        int columnas = a[0].length;
        int[][] resultado = new int[filas][columnas];
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = a[i][j] - b[i][j];
            }
        }
        return resultado;
    }
    
   
    public static int[][] multiplicarPorEscalar(int escalar, int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;
        int[][] resultado = new int[filas][columnas];
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = escalar * matriz[i][j];
            }
        }
        return resultado;
    }
    
   
    public static void opcion1(int[][] a, int[][] b) {
        System.out.println("\n--- Operación: -2A + 3B ---");
        mostrarMatriz("A", a);
        mostrarMatriz("B", b);
        
        int[][] menosDosA = multiplicarPorEscalar(-2, a);
        int[][] tresB = multiplicarPorEscalar(3, b);
        int[][] resultado = sumarMatrices(menosDosA, tresB);
        
        mostrarMatriz("-2A", menosDosA);
        mostrarMatriz("3B", tresB);
        mostrarMatriz("Resultado (-2A + 3B)", resultado);
    }
    
   
    public static void opcion2(int[][] a, int[][] b) {
        System.out.println("\n--- Operación: 2B - 4A ---");
        mostrarMatriz("A", a);
        mostrarMatriz("B", b);
        
        int[][] dosB = multiplicarPorEscalar(2, b);
        int[][] cuatroA = multiplicarPorEscalar(4, a);
        int[][] resultado = restarMatrices(dosB, cuatroA);
        
        mostrarMatriz("2B", dosB);
        mostrarMatriz("4A", cuatroA);
        mostrarMatriz("Resultado (2B - 4A)", resultado);
    }
    
  
    public static void opcion3(int[][] a, int[][] b) {
        System.out.println("\n--- Operación: A - B ---");
        mostrarMatriz("A", a);
        mostrarMatriz("B", b);
        
        int[][] resultado = restarMatrices(a, b);
        mostrarMatriz("Resultado (A - B)", resultado);
    }
    
   
    public static void opcion4(int[][] a, int[][] b) {
        System.out.println("\n--- Operación: B + 3A ---");
        mostrarMatriz("A", a);
        mostrarMatriz("B", b);
        
        int[][] tresA = multiplicarPorEscalar(3, a);
        int[][] resultado = sumarMatrices(b, tresA);
        
        mostrarMatriz("3A", tresA);
        mostrarMatriz("Resultado (B + 3A)", resultado);
    }
    
    
    public static boolean verificarDimensiones(int[][] a, int[][] b) {
        return a.length == b.length && a[0].length == b[0].length;
    }
    
   
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== PROGRAMA DE OPERACIONES CON MATRICES ===");
        
      
        int filas = 2;
        int columnas = 2;
        
    
        System.out.println("Las matrices son de dimensiones " + filas + "x" + columnas);
        int[][] a = ingresarMatriz("A", filas, columnas, scanner);
        int[][] b = ingresarMatriz("B", filas, columnas, scanner);
        
       
        if (!verificarDimensiones(a, b)) {
            System.out.println("❌ Error: Las matrices deben tener las mismas dimensiones");
            return;
        }
        
        int opcion;
        
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    opcion1(a, b);
                    break;
                case 2:
                    opcion2(a, b);
                    break;
                case 3:
                    opcion3(a, b);
                    break;
                case 4:
                    opcion4(a, b);
                    break;
                case 5:
                    System.out.println("\n¡Gracias por usar el programa! ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("\n❌ Opción inválida. Por favor, seleccione una opción del 1 al 5.");
            }
            
            
            
    
    
}
