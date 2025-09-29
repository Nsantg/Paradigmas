import java.util.*;
import java.util.stream.*;

public class GestorFuncional {

    public static List<String> agregarTarea(List<String> tareas, String nuevaTarea) {
        return Stream.concat(
                tareas.stream(),
                Stream.of(nuevaTarea)
        ).collect(Collectors.toList());
    }

    public static List<String> eliminarTarea(List<String> tareas, int indice) {
        return IntStream.range(0, tareas.size())
                .filter(i -> i != indice)
                .mapToObj(tareas::get)
                .collect(Collectors.toList());
    }

    public static void mostrarTareas(List<String> tareas) {
        System.out.println("\nLISTA DE TAREAS:");

        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas");
            return;
        }

        IntStream.range(0, tareas.size())
                .forEach(i -> System.out.println((i + 1) + ". " + tareas.get(i)));

        System.out.println("\nTotal: " + tareas.size() + " tarea(s)");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("GESTOR DE TAREAS - FUNCIONAL");

        List<String> tareas = new ArrayList<>();
        boolean continuar = true;

        while (continuar) {
            System.out.println("\nMENU");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("3. Eliminar tarea");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("\nNueva tarea: ");
                    String tarea = scanner.nextLine();
                    tareas = agregarTarea(tareas, tarea);
                    System.out.println("Tarea agregada");
                    break;

                case 2:
                    mostrarTareas(tareas);
                    break;

                case 3:
                    mostrarTareas(tareas);
                    if (tareas.isEmpty()) break;

                    System.out.print("\nNumero de tarea a eliminar: ");
                    int numero = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (numero >= 0 && numero < tareas.size()) {
                        String eliminada = tareas.get(numero);
                        tareas = eliminarTarea(tareas, numero);
                        System.out.println("Tarea eliminada: \"" + eliminada + "\"");
                    } else {
                        System.out.println("Indice invalido");
                    }
                    break;

                case 4:
                    continuar = false;
                    System.out.println("\nHasta pronto!");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }
        }

        scanner.close();
    }
}