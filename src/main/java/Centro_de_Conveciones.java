import java.util.Random;
import java.util.Scanner;

public class Centro_de_Conveciones {


    static Scanner leer = new Scanner(System.in);
    static Random aleatorio = new Random();

    // Arreglos para guardar hasta 100 fichas vendidas
    static String[] codigos = new String[100];
    static String[] asistentes = new String[100];
    static String[] tipos = new String[100];
    static int[] horas = new int[100];
    static int[] precios = new int[100];
    static int totalFichas = 0;

    static String[] dispNombres = new String[200];
    static String[] dispMacs = new String[200];
    static String[] dispFichas = new String[200];
    static int[] dispSalones = new int[200];
    static int totalDisp = 0;

    public static boolean iniciarSesion() {
        String usuarioCorrecto = "admin";
        String contraCorrecta = "utez2026";
        int intentos = 0;

        System.out.println("=== SISTEMA DE FICHAS UTEZ ===");
        while (intentos < 3) {
            System.out.print("Usuario: ");
            String user = leer.nextLine();
            System.out.print("Contraseña: ");
            String pass = leer.nextLine();

            if (user.equals(usuarioCorrecto) && pass.equals(contraCorrecta)) {
                System.out.println("\nBienvenido al sistema.\n");
                return true;
            }
            intentos++;
            System.out.println("Datos incorrectos. Intentos restantes: " + (3 - intentos) + "\n");
        }
        return false;
    }

    public static void mostrarMenu() {
        System.out.println("====================================");
        System.out.println("1. Vender ficha");
        System.out.println("2. Agregar tiempo a ficha (Máx. 3 días)");
        System.out.println("3. Ver fichas vendidas");
        System.out.println("4. Buscar ficha por código");
        System.out.println("5. Conectar dispositivo");
        System.out.println("6. Desconectar dispositivo");
        System.out.println("7. Dispositivos conectados por salón");
        System.out.println("8. Estadísticas");
        System.out.println("9. Salir");
        System.out.print("Elige una opción: ");
    }

    public static int buscarFicha(String codigo) {
        for (int i = 0; i < totalFichas; i++) {
            if (codigos[i].equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public static int contarConectados(int salon) {
        int cantidad = 0;
        for (int i = 0; i < totalDisp; i++) {
            if (dispSalones[i] == salon) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public static int limiteSalon(int salon) {
        if (salon == 1) {
            return 5;
        } else if (salon == 2) {
            return 8;
        } else {
            return 6;
        }
    }

    public static void venderFicha() {
        if (totalFichas == 100) {
            System.out.println("Ya no hay espacio para más fichas.\n");
            return;
        }

        System.out.println("\n--- VENDER FICHA ---");
        System.out.print("Nombre del asistente: ");
        String nombre = leer.nextLine();

        System.out.println("Tipo de ficha:");
        System.out.println("1. 1 hora ($20)");
        System.out.println("2. 1 día  ($80)");
        System.out.println("3. 3 días ($180)");
        System.out.print("Opción: ");
        int tipoOp = leer.nextInt();
        leer.nextLine();

        String tipoTexto = "";
        int hrs = 0;
        int costo = 0;

        if (tipoOp == 1) {
            tipoTexto = "1 hora";
            hrs = 1;
            costo = 20;
        } else if (tipoOp == 2) {
            tipoTexto = "1 día";
            hrs = 24;
            costo = 80;
        } else if (tipoOp == 3) {
            tipoTexto = "3 días";
            hrs = 72;
            costo = 180;
        } else {
            System.out.println("Opción no válida.\n");
            return;
        }

        // Genera un código con Random
        String codigoNuevo;
        do {
            codigoNuevo = "UTEZ-" + (1000 + aleatorio.nextInt(9000));
        } while (buscarFicha(codigoNuevo) != -1);

        codigos[totalFichas] = codigoNuevo;
        asistentes[totalFichas] = nombre;
        tipos[totalFichas] = tipoTexto;
        horas[totalFichas] = hrs;
        precios[totalFichas] = costo;
        totalFichas++;

        System.out.println("\n--- COMPROBANTE DE VENTA ---");
        System.out.println("Código   : " + codigoNuevo);
        System.out.println("Asistente: " + nombre);
        System.out.println("Tipo     : " + tipoTexto);
        System.out.println("Precio   : $" + costo);
        System.out.println("----------------------------\n");
    }

    public static void agregarTiempo() {
        System.out.println("\n--- AGREGAR TIEMPO A FICHA ---");
        System.out.print("Ingresa el código de la ficha: ");
        int posicion = buscarFicha(leer.nextLine());

        if (posicion == -1) {
            System.out.println("Código no encontrado.\n");
        } else if (horas[posicion] == 72) {
            System.out.println("Esta ficha ya tiene el máximo de 3 días.\n");
        } else {
            System.out.println("Plan actual: " + tipos[posicion] + " ($" + precios[posicion] + ")");
            if (horas[posicion] == 1) {
                System.out.println("2. Subir a 1 día ($80)  -> Paga diferencia: $60");
                System.out.println("3. Subir a 3 días ($180) -> Paga diferencia: $160");
            } else if (horas[posicion] == 24) {
                System.out.println("3. Subir a 3 días ($180) -> Paga diferencia: $100");
            }

            System.out.print("Elige el nuevo plan: ");
            int nuevoPlan = leer.nextInt();
            leer.nextLine();

            if (nuevoPlan == 2 && horas[posicion] < 24) {
                int diferencia = 80 - precios[posicion];
                tipos[posicion] = "1 día";
                horas[posicion] = 24;
                precios[posicion] = 80;
                System.out.println("Actualizado. Diferencia cobrada: $" + diferencia + "\n");
            } else if (nuevoPlan == 3 && horas[posicion] < 72) {
                int diferencia = 180 - precios[posicion];
                tipos[posicion] = "3 días";
                horas[posicion] = 72;
                precios[posicion] = 180;
                System.out.println("Actualizado. Diferencia cobrada: $" + diferencia + "\n");
            } else {
                System.out.println("Opción inválida.\n");
            }
        }
    }

    public static void verFichas() {
        System.out.println("\n--- FICHAS VENDIDAS ---");
        for (int i = 0; i < totalFichas; i++) {
            System.out.println(codigos[i] + " | " + asistentes[i] + " | " + tipos[i] + " | $" + precios[i]);
        }
        System.out.println();
    }

    public static void buscarPorCodigo() {
        System.out.println("\n--- BUSCAR FICHA ---");
        System.out.print("Código de la ficha: ");
        int posicion = buscarFicha(leer.nextLine());

        if (posicion == -1) {
            System.out.println("No existe esa ficha.\n");
        } else {
            System.out.println("Código   : " + codigos[posicion]);
            System.out.println("Asistente: " + asistentes[posicion]);
            System.out.println("Tipo     : " + tipos[posicion]);
            System.out.println("Precio   : $" + precios[posicion] + "\n");
        }
    }

    public static void conectarDispositivo() {
        System.out.println("\n--- CONECTAR DISPOSITIVO ---");
        System.out.print("Código de la ficha: ");
        String codigo = leer.nextLine();
        int posicion = buscarFicha(codigo);

        if (posicion == -1) {
            System.out.println("No existe esa ficha.\n");
            return;
        }

        System.out.print("Salón (1 = A, 2 = B, 3 = C): ");
        int salon = leer.nextInt();
        leer.nextLine();

        if (salon < 1 || salon > 3) {
            System.out.println("Salón no válido.\n");
            return;
        }

        if (contarConectados(salon) == limiteSalon(salon)) {
            System.out.println("El salón está lleno (límite " + limiteSalon(salon) + ").\n");
            return;
        }

        System.out.print("Nombre del dispositivo: ");
        dispNombres[totalDisp] = leer.nextLine();
        System.out.print("MAC del dispositivo: ");
        dispMacs[totalDisp] = leer.nextLine();
        dispFichas[totalDisp] = codigos[posicion];
        dispSalones[totalDisp] = salon;

        System.out.println("\nDispositivo conectado: " + dispNombres[totalDisp] + " | MAC: " + dispMacs[totalDisp]);
        System.out.println("Ficha: " + codigos[posicion] + " | " + asistentes[posicion] + " | " + tipos[posicion] + "\n");
        totalDisp++;
    }

    public static void desconectarDispositivo() {
        System.out.println("\n--- DESCONECTAR DISPOSITIVO ---");
        System.out.print("Código de la ficha: ");
        String codigo = leer.nextLine();

        for (int i = 0; i < totalDisp; i++) {
            if (dispSalones[i] != 0 && dispFichas[i].equalsIgnoreCase(codigo)) {
                dispSalones[i] = 0;
                System.out.println("Dispositivo desconectado.\n");
                return;
            }
        }
        System.out.println("No hay dispositivos conectados con esa ficha.\n");
    }

    public static void verDispositivos() {
        System.out.println("\n--- DISPOSITIVOS POR SALÓN ---");
        for (int salon = 1; salon <= 3; salon++) {
            System.out.println("Salón " + salon + " (" + contarConectados(salon) + " de " + limiteSalon(salon) + "):");
            for (int i = 0; i < totalDisp; i++) {
                if (dispSalones[i] == salon) {
                    System.out.println(" - Ficha: " + dispFichas[i] + " | " + dispNombres[i] + " | " + dispMacs[i]);
                }
            }
        }
        System.out.println();
    }

    public static void mostrarEstadisticas() {
        System.out.println("\n--- ESTADÍSTICAS ---");
        int dineroTotal = 0;
        for (int i = 0; i < totalFichas; i++) {
            dineroTotal = dineroTotal + precios[i];
        }
        System.out.println("Cantidad de fichas vendidas: " + totalFichas);
        System.out.println("Total cobrado en caja: $" + dineroTotal + "\n");
    }

    public static void main(String[] args) {

        // Si falló 3 veces, se cierra el programa
        if (!iniciarSesion()) {
            System.out.println("Has superado el máximo de 3 intentos. Sistema bloqueado.");
            return;
        }

        int opcion = 0;
        while (opcion != 9) {
            mostrarMenu();
            opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {
                case 1:
                    venderFicha();
                    break;
                case 2:
                    agregarTiempo();
                    break;
                case 3:
                    verFichas();
                    break;
                case 4:
                    buscarPorCodigo();
                    break;
                case 5:
                    conectarDispositivo();
                    break;
                case 6:
                    desconectarDispositivo();
                    break;
                case 7:
                    verDispositivos();
                    break;
                case 8:
                    mostrarEstadisticas();
                    break;
                case 9:
                    System.out.print("\n¿Seguro que quieres salir? (S/N): ");
                    String confirmar = leer.nextLine();
                    if (confirmar.equalsIgnoreCase("S")) {
                        mostrarEstadisticas();
                        System.out.println("Programa finalizado.");
                    } else {
                        opcion = 0; // Para no salir del while
                        System.out.println("Regresando al menú...\n");
                    }
                    break;
                default:
                    System.out.println("Opción incorrecta.\n");
            }
        }
    }
}

