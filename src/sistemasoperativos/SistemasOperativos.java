package sistemasoperativos;

import java.util.Scanner; // Permite leer datos ingresados por el usuario desde consola

public class SistemasOperativos {

    // Variables estáticas para controlar el tamaño, cantidad de elementos y opción elegida
    static int tam, cont, opt;
    static String[] lista; // Arreglo donde se almacenan los datos ingresados

    // Constructor que inicializa el tamaño de la lista y el contador
    public SistemasOperativos(int tam) {
        this.tam = tam;
        lista = new String[tam];
        cont = 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Objeto para capturar entradas del usuario

        // Solicita el tamaño de la lista y valida que sea un número
        while (true) {
            System.out.print("Ingresa el tamaño máximo de la lista: ");
            if (sc.hasNextInt()) {
                tam = sc.nextInt();
                sc.nextLine();
                break;
            } else {
                System.out.println("No se permiten letras");
                sc.nextLine();
            }
        }

        SistemasOperativos so = new SistemasOperativos(tam); // Crea el objeto con el tamaño indicado

        // Bucle que muestra el menú y ejecuta las opciones hasta elegir salir
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1- Agregar   2- Eliminar  3- Editar");
            System.out.println("4- Mostrar  5- Salir");
            System.out.print("Opción: ");

            // Validación para evitar entradas no numéricas
            if (!sc.hasNextInt()) {
                System.out.println("No se permiten letras");
                sc.nextLine();
                continue;
            }
            opt = sc.nextInt();
            sc.nextLine();

            // Dependiendo de la opción elegida, ejecuta las funciones correspondientes
            switch (opt) {
                case 1: // Agregar un nuevo dato si hay espacio disponible
                    if (cont < tam) {
                        System.out.print("Valor: ");
                        String p = sc.nextLine();
                        agregar(p);
                    } else {
                        System.out.println("La lista está llena");
                    }
                    break;

                case 2: // Eliminar el primer dato de la lista y recorrer el resto
                    eliminar();
                    break;

                case 3: // Editar un dato existente según la posición
                    if (cont > 0) {
                        System.out.print("Posición a editar: ");
                        if (!sc.hasNextInt()) {
                            System.out.println("No se permiten letras");
                            sc.nextLine();
                            break;
                        }
                        int pos = sc.nextInt();
                        sc.nextLine();
                        if (pos >= 0 && pos < cont) {
                            System.out.print("Nuevo valor: ");
                            String p = sc.nextLine();
                            editar(pos, p);
                        } else {
                            System.out.println("Posición inválida.");
                        }
                    } else {
                        System.out.println("No hay datos para editar.");
                    }
                    break;

                case 4: // Mostrar los elementos actuales en la lista
                    mostrar();
                    break;

                case 5: // Salir del programa
                    System.out.println("Saliendo del programa...");
                    break;

                default: // Manejo de opción no válida
                    System.out.println("Opción no válida.");
                    break;
            }

        } while (opt != 5); // Repite hasta que el usuario elija salir

        sc.close(); // Cierra el Scanner
    }

    // Agrega un nuevo elemento al final de la lista
    public static void agregar(String p) {
        lista[cont] = p;
        System.out.println("Dato agregado: ");
        cont++;
    }

    // Elimina el primer elemento de la lista y recorre el resto hacia adelante
    public static void eliminar() {
        if (cont > 0) {
            System.out.println("Dato eliminado: " + lista[0]);
            for (int i = 0; i < cont - 1; i++) {
                lista[i] = lista[i + 1];
            }
            lista[cont - 1] = null;
            cont--;
        } else {
            System.out.println("No hay datos para eliminar.");
        }
    }

    // Reemplaza un dato existente en una posición dada
    public static void editar(int pos, String p) {
        lista[pos] = p;
        System.out.println("Posición " + pos + " actualizada con valor: " + p);
    }

    // Muestra todos los elementos almacenados en la lista
    public static void mostrar() {
        if (cont == 0) {
            System.out.println("La lista está vacía.");
        } else {
            System.out.println("Lista de elementos:");
            for (int i = 0; i < cont; i++) {
                System.out.println(" " + lista[i]);
            }
        }
    }
}
