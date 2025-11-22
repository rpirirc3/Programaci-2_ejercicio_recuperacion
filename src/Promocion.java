public class Promocion {

    private final int id;
    private String nombre;
    private double porcentajeDescuento;
    private int temporadaId;

    // Si productoId != null -> aplica a ese producto
    private Integer productoId;

    // Si categoria != null y productoId == null -> aplica a la categoria
    private Categoria categoria;

    public Promocion(int id,
                     String nombre,
                     double porcentajeDescuento,
                     int temporadaId,
                     Integer productoId,
                     Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.porcentajeDescuento = porcentajeDescuento;
        this.temporadaId = temporadaId;
        this.productoId = productoId;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public int getTemporadaId() {
        return temporadaId;
    }

    public Integer getProductoId() {
        return productoId;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public void setTemporadaId(int temporadaId) {
        this.temporadaId = temporadaId;
    }

    public void setProductoId(Integer productoId) {
        this.productoId = productoId;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    /**
     * Verifica si esta promocion aplica a un producto.
     */
    public boolean aplicaA(Producto producto) {
        if (productoId != null) {
            return producto.getId() == productoId;
        }
        if (categoria != null) {
            return producto.getCategoria() == categoria;
        }
        // Si no tiene productoId ni categoria, aplica a todos
        return true;
    }

    @Override
    public String toString() {
        String alcance;
        if (productoId != null) {
            alcance = "Producto ID " + productoId;
        } else if (categoria != null) {
            alcance = "Categoria " + categoria;
        } else {
            alcance = "Todos los productos";
        }

        return String.format(
                "Promocion{id=%d, nombre='%s', descuento=%.2f%%, temporadaId=%d, alcance=%s}",
                id, nombre, porcentajeDescuento, temporadaId, alcance
        );
    }
}
