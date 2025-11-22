import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class AppElectroMain {

    private static final InventarioService inventario = new InventarioService();
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarProducto();
                    break;
                case 2:
                    listarProductos();
                    break;
                case 3:
                    registrarTemporada();
                    break;
                case 4:
                    listarTemporadas();
                    break;
                case 5:
                    registrarPromocion();
                    break;
                case 6:
                    listarPromociones();
                    break;
                case 7:
                    calcularPrecioConPromociones();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

            System.out.println();

        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("======================================");
        System.out.println("  SISTEMA CONTROL DE PRODUCTOS");
        System.out.println("======================================");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Registrar temporada");
        System.out.println("4. Listar temporadas");
        System.out.println("5. Registrar promocion");
        System.out.println("6. Listar promociones");
        System.out.println("7. Calcular precio de producto con promociones");
        System.out.println("0. Salir");
        System.out.println("======================================");
    }

    // ===== Opciones de menu =====

    private static void registrarProducto() {
        System.out.println("=== Registrar producto ===");
        String nombre = leerLineaNoVacia("Nombre del producto: ");

        System.out.println("Categoria:");
        System.out.println("1. Audio");
        System.out.println("2. Video");
        System.out.println("3. Computacion");
        System.out.println("4. Linea Blanca");
        System.out.println("5. Otros");
        int opcionCat = leerEntero("Seleccione categoria: ");

        Categoria categoria = Categoria.fromOpcion(opcionCat);
        double precio = leerDouble("Precio base: ");
        int stock = leerEntero("Stock inicial: ");

        Producto p = inventario.crearProducto(nombre, categoria, precio, stock);
        System.out.println("Producto registrado con exito. ID asignado: " + p.getId());
    }

    private static void listarProductos() {
        System.out.println("=== Lista de productos ===");
        List<Producto> productos = inventario.obtenerProductos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    private static void registrarTemporada() {
        System.out.println("=== Registrar temporada ===");
        String nombre = leerLineaNoVacia("Nombre de la temporada: ");
        LocalDate inicio = leerFecha("Fecha de inicio (yyyy-MM-dd): ");
        LocalDate fin = leerFecha("Fecha de fin (yyyy-MM-dd): ");

        if (fin.isBefore(inicio)) {
            System.out.println("La fecha de fin no puede ser anterior a la fecha de inicio.");
            return;
        }

        Temporada t = inventario.crearTemporada(nombre, inicio, fin);
        System.out.println("Temporada registrada con exito. ID asignado: " + t.getId());
    }

    private static void listarTemporadas() {
        System.out.println("=== Lista de temporadas ===");
        List<Temporada> temporadas = inventario.obtenerTemporadas();
        if (temporadas.isEmpty()) {
            System.out.println("No hay temporadas registradas.");
            return;
        }
        for (Temporada t : temporadas) {
            System.out.println(t);
        }
    }

    private static void registrarPromocion() {
        System.out.println("=== Registrar promocion ===");

        List<Temporada> temporadas = inventario.obtenerTemporadas();
        if (temporadas.isEmpty()) {
            System.out.println("Primero debe registrar al menos una temporada.");
            return;
        }

        String nombre = leerLineaNoVacia("Nombre de la promocion: ");
        double porcentaje = leerDouble("Porcentaje de descuento (ej. 15 para 15%): ");

        System.out.println("Temporadas disponibles:");
        for (Temporada t : temporadas) {
            System.out.println(t.getId() + ". " + t.getNombre() + " (" + t.getFechaInicio() + " a " + t.getFechaFin() + ")");
        }
        int idTemporada = leerEntero("Ingrese el ID de la temporada: ");
        Temporada temporadaSeleccionada = inventario.buscarTemporadaPorId(idTemporada);
        if (temporadaSeleccionada == null) {
            System.out.println("Temporada no encontrada.");
            return;
        }

        System.out.println("Alcance de la promocion:");
        System.out.println("1. Producto especifico");
        System.out.println("2. Categoria completa");
        System.out.println("3. Todos los productos");
        int alcance = leerEntero("Seleccione opcion: ");

        Integer productoId = null;
        Categoria categoria = null;

        switch (alcance) {
            case 1:
                List<Producto> productos = inventario.obtenerProductos();
                if (productos.isEmpty()) {
                    System.out.println("No hay productos registrados. No se puede crear promocion por producto.");
                    return;
                }
                System.out.println("Productos disponibles:");
                for (Producto p : productos) {
                    System.out.println(p.getId() + ". " + p.getNombre() + " (" + p.getCategoria() + ")");
                }
                productoId = leerEntero("Ingrese ID del producto: ");
                Producto producto = inventario.buscarProductoPorId(productoId);
                if (producto == null) {
                    System.out.println("Producto no encontrado.");
                    return;
                }
                break;
            case 2:
                System.out.println("Categoria para la promocion:");
                System.out.println("1. Audio");
                System.out.println("2. Video");
                System.out.println("3. Computacion");
                System.out.println("4. Linea Blanca");
                System.out.println("5. Otros");
                int opcCat = leerEntero("Seleccione categoria: ");
                categoria = Categoria.fromOpcion(opcCat);
                break;
            case 3:
                // Todos los productos -> productoId y categoria quedan en null
                break;
            default:
                System.out.println("Opcion de alcance no valida.");
                return;
        }

        Promocion promo = inventario.crearPromocion(nombre, porcentaje, idTemporada, productoId, categoria);
        System.out.println("Promocion registrada con exito. ID asignado: " + promo.getId());
    }

    private static void listarPromociones() {
        System.out.println("=== Lista de promociones ===");
        List<Promocion> promociones = inventario.obtenerPromociones();
        if (promociones.isEmpty()) {
            System.out.println("No hay promociones registradas.");
            return;
        }
        for (Promocion p : promociones) {
            System.out.println(p);
        }
    }

    private static void calcularPrecioConPromociones() {
        System.out.println("=== Calcular precio con promociones ===");

        List<Producto> productos = inventario.obtenerProductos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        System.out.println("Productos disponibles:");
        for (Producto p : productos) {
            System.out.println(p.getId() + ". " + p.getNombre() + " (" + p.getCategoria() + "), precio base=" + p.getPrecioBase());
        }

        int idProducto = leerEntero("Ingrese ID del producto: ");
        Producto producto = inventario.buscarProductoPorId(idProducto);
        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        LocalDate fecha = leerFecha("Ingrese fecha de consulta (yyyy-MM-dd): ");

        double precioFinal = inventario.calcularPrecioConPromociones(producto, fecha);
        System.out.printf("Precio base: %.2f%n", producto.getPrecioBase());
        System.out.printf("Precio con promociones para la fecha %s: %.2f%n",
                fecha.format(DATE_FORMAT), precioFinal);
    }

    // ===== Utilidades de lectura =====

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String linea = scanner.nextLine();
                return Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido, ingrese un numero entero.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String linea = scanner.nextLine();
                return Double.parseDouble(linea.trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido, ingrese un numero decimal.");
            }
        }
    }

    private static String leerLineaNoVacia(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine();
            if (!linea.trim().isEmpty()) {
                return linea.trim();
            }
            System.out.println("El valor no puede estar vacio.");
        }
    }

    private static LocalDate leerFecha(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String linea = scanner.nextLine();
                return LocalDate.parse(linea.trim(), DATE_FORMAT);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha invalido. Use yyyy-MM-dd (ejemplo: 2025-11-22).");
            }
        }
    }
}
