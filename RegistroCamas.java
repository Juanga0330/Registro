import java.util.Scanner;

public class RegistroCamas {
    
    protected static int num_Pisos = 3;
    protected static int num_Habitaciones = 6;
    protected static int disponible = 0;
    protected static int ocupada = 1;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] camas = new int[num_Pisos][num_Habitaciones];

        ingresarEstadoCamas(scanner, camas);
        
        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    // 2. Mostrar mapa visual
                    mostrarMapaCamas(camas);
                    break;
                    
                case 2:
                    // 3. Mostrar estadísticas
                    mostrarEstadisticas(camas);
                    break;
                    
                case 3:
                    // 4. Buscar una cama específica
                    buscarCama(scanner, camas);
                    break;
                    
                case 4:
                    // 5. Actualizar estado de una cama
                    actualizarCama(scanner, camas);
                    break;
                    
                case 5:
                    System.out.println("\n¡Gracias por usar el sistema de registro del hospital!");
                    break;
                    
                default:
                    System.out.println("\nOpción inválida. Intente de nuevo.");
            }
            
        } while (opcion != 5);
        
        scanner.close();
    }
    
    // Método para ingresar el estado inicial de las camas
    public static void ingresarEstadoCamas(Scanner scanner, int[][] camas) {
        System.out.println("=== INGRESO DE INFORMACIÓN DE CAMAS ===");
        System.out.println("Ingrese el estado de las camas (0=Disponible, 1=Ocupada)\n");
        
        for (int piso = 0; piso < num_Pisos; piso++) {
            System.out.println("--- Piso " + (piso + 1) + " ---");
            for (int habitacion = 0; habitacion < num_Habitaciones; habitacion++) {
                int estado;
                do {
                    System.out.print("Habitación " + (habitacion + 1) + ": ");
                    estado = scanner.nextInt();
                    
                    if (estado != 0 && estado != 1) {
                        System.out.println("Error: Debe ingresar 0 o 1.");
                    }
                } while (estado != 0 && estado != 1);
                
                camas[piso][habitacion] = estado;
            }
            System.out.println();
        }
    }
    

    public static void mostrarMenu() {
        System.out.println("\n========================================");
        System.out.println("   SISTEMA DE REGISTRO DE CAMAS");
        System.out.println("========================================");
        System.out.println("1. Ver mapa de camas");
        System.out.println("2. Ver estadísticas");
        System.out.println("3. Buscar cama específica");
        System.out.println("4. Actualizar estado de cama");
        System.out.println("5. Salir");
        System.out.print("\nSeleccione una opción: ");
    }
    
    public static void mostrarMapaCamas(int[][] camas) {
        System.out.println("\n=== MAPA DE CAMAS ===");
        System.out.println("0 = Disponible  1= Ocupada\n");
        
        for (int piso = 0; piso < num_Pisos; piso++) {
            System.out.print("Piso " + (piso + 1) + ": ");
            for (int habitacion = 0; habitacion < num_Habitaciones; habitacion++) {
                if (camas[piso][habitacion] == disponible) {
                    System.out.print("0");
                } else {
                    System.out.print("1 ");
                }
            }
            System.out.println();
        }
    }
    
    // Método para calcular y mostrar estadísticas
    public static void mostrarEstadisticas(int[][] camas) {
        System.out.println("\n=== ESTADÍSTICAS DEL HOSPITAL ===\n");
        
        // Calcular total de camas disponibles en el hospital
        int totalDisponibles = 0;
        for (int piso = 0; piso < num_Pisos; piso++) {
            for (int habitacion = 0; habitacion < num_Habitaciones; habitacion++) {
                if (camas[piso][habitacion] == disponible) {
                    totalDisponibles++;
                }
            }
        }
        
        System.out.println("Total de camas disponibles en el hospital: " + totalDisponibles);
        System.out.println();
        
        // Calcular camas ocupadas por piso y encontrar piso con mayor disponibilidad
        int[] ocupadasPorPiso = new int[num_Pisos];
        int[] disponiblesPorPiso = new int[num_Pisos];
        int pisoConMayorDisponibilidad = 0;
        int maxDisponibles = 0;
        
        for (int piso = 0; piso < num_Pisos; piso++) {
            for (int habitacion = 0; habitacion < num_Habitaciones; habitacion++) {
                if (camas[piso][habitacion] == ocupada) {
                    ocupadasPorPiso[piso]++;
                } else {
                    disponiblesPorPiso[piso]++;
                }
            }
            
            System.out.println("Piso " + (piso + 1) + " - Ocupadas: " + ocupadasPorPiso[piso] + 
                             " | Disponibles: " + disponiblesPorPiso[piso]);
            
            if (disponiblesPorPiso[piso] > maxDisponibles) {
                maxDisponibles = disponiblesPorPiso[piso];
                pisoConMayorDisponibilidad = piso;
            }
        }
        
        System.out.println("\nPiso con mayor disponibilidad: Piso " + 
                         (pisoConMayorDisponibilidad + 1) + 
                         " (" + maxDisponibles + " camas disponibles)");
    }
    
    // Método para buscar una cama específica
    public static void buscarCama(Scanner scanner, int[][] camas) {
        System.out.println("\n=== BÚSQUEDA DE CAMA ===");
        
        int piso, habitacion;
        
        do {
            System.out.print("Ingrese el piso (1-3): ");
            piso = scanner.nextInt();
            if (piso < 1 || piso > 3) {
                System.out.println("Error: El piso debe estar entre 1 y 3.");
            }
        } while (piso < 1 || piso > 3);
        
        do {
            System.out.print("Ingrese la habitación (1-6): ");
            habitacion = scanner.nextInt();
            if (habitacion < 1 || habitacion > 6) {
                System.out.println("Error: La habitación debe estar entre 1 y 6.");
            }
        } while (habitacion < 1 || habitacion > 6);
        
        // Convertir a índices de matriz (restar 1)
        int indicePiso = piso - 1;
        int indiceHabitacion = habitacion - 1;
        
        System.out.print("\nResultado: La cama está ");
        if (camas[indicePiso][indiceHabitacion] == disponible) {
            System.out.println(" DISPONIBLE");
        } else {
            System.out.println(" OCUPADA");
        }
    }
    
    // Método para actualizar el estado de una cama
    public static void actualizarCama(Scanner scanner, int[][] camas) {
        System.out.println("\n=== ACTUALIZAR CAMA ===");
        
        int piso, habitacion;
        
        do {
            System.out.print("Ingrese el piso (1-3): ");
            piso = scanner.nextInt();
            if (piso < 1 || piso > 3) {
                System.out.println("Error: El piso debe estar entre 1 y 3.");
            }
        } while (piso < 1 || piso > 3);
        
        do {
            System.out.print("Ingrese la habitación (1-6): ");
            habitacion = scanner.nextInt();
            if (habitacion < 1 || habitacion > 6) {
                System.out.println("Error: La habitación debe estar entre 1 y 6.");
            }
        } while (habitacion < 1 || habitacion > 6);
        
        int indicePiso = piso - 1;
        int indiceHabitacion = habitacion - 1;
        
        System.out.println("\nEstado actual: " + 
                         (camas[indicePiso][indiceHabitacion] == disponible ? 
                          " DISPONIBLE" : " OCUPADA"));
        
        int nuevoEstado;
        do {
            System.out.print("Ingrese nueva ocupación (0=Disponible, 1=Ocupada): ");
            nuevoEstado = scanner.nextInt();
            if (nuevoEstado != 0 && nuevoEstado != 1) {
                System.out.println("Error: Debe ingresar 0 o 1.");
            }
        } while (nuevoEstado != 0 && nuevoEstado != 1);
        
        camas[indicePiso][indiceHabitacion] = nuevoEstado;
        
        System.out.println("\nActualizado correctamente.");
        System.out.print("Nuevo estado: Piso " + piso + " → ");
        
        for (int hab = 0; hab < num_Habitaciones; hab++) {
            if (camas[indicePiso][hab] == disponible) {
                System.out.print("0 ");
            } else {
                System.out.print("1");
            }
        }
        System.out.println();
    }
}