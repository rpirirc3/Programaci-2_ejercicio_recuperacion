import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InventarioService {

    private final List<Producto> productos = new ArrayList<>();
    private final List<Temporada> temporadas = new ArrayList<>();
    private final List<Promocion> promociones = new ArrayList<>();

    private int siguienteProductoId = 1;
    private int siguienteTemporadaId = 1;
    private int siguientePromocionId = 1;

    // ===== Productos =====

    public Producto crearProducto(String nombre, Categoria categoria, double precioBase, int stock) {
        Producto producto = new Producto(siguienteProductoId++, nombre, categoria, precioBase, stock);
        productos.add(producto);
        return producto;
    }

    public List<Producto> obtenerProductos() {
        return new ArrayList<>(productos);
    }

    public Producto buscarProductoPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // ===== Temporadas =====

    public Temporada crearTemporada(String nombre, LocalDate inicio, LocalDate fin) {
        Temporada temporada = new Temporada(siguienteTemporadaId++, nombre, inicio, fin);
        temporadas.add(temporada);
        return temporada;
    }

    public List<Temporada> obtenerTemporadas() {
        return new ArrayList<>(temporadas);
    }

    public Temporada buscarTemporadaPorId(int id) {
        for (Temporada t : temporadas) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    // ===== Promociones =====

    public Promocion crearPromocion(String nombre,
                                    double porcentajeDescuento,
                                    int temporadaId,
                                    Integer productoId,
                                    Categoria categoria) {
        Promocion promocion = new Promocion(
                siguientePromocionId++,
                nombre,
                porcentajeDescuento,
                temporadaId,
                productoId,
                categoria
        );
        promociones.add(promocion);
        return promocion;
    }

    public List<Promocion> obtenerPromociones() {
        return new ArrayList<>(promociones);
    }

    /**
     * Calcula el precio con la mejor promocion aplicable en una fecha.
     * Estrategia simple: toma el mayor porcentaje de descuento que aplique.
     */
    public double calcularPrecioConPromociones(Producto producto, LocalDate fecha) {
        double precioBase = producto.getPrecioBase();
        double mejorDescuento = 0.0;

        for (Promocion promo : promociones) {
            Temporada temporada = buscarTemporadaPorId(promo.getTemporadaId());
            if (temporada == null) {
                continue;
            }
            if (!temporada.contiene(fecha)) {
                continue;
            }
            if (!promo.aplicaA(producto)) {
                continue;
            }
            if (promo.getPorcentajeDescuento() > mejorDescuento) {
                mejorDescuento = promo.getPorcentajeDescuento();
            }
        }

        double precioFinal = precioBase * (1 - mejorDescuento / 100.0);
        return Math.max(precioFinal, 0.0);
    }
}
