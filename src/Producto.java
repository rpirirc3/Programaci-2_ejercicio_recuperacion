public class Producto {

    private final int id;
    private String nombre;
    private Categoria categoria;
    private double precioBase;
    private int stock;

    public Producto(int id, String nombre, Categoria categoria, double precioBase, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format(
                "Producto{id=%d, nombre='%s', categoria=%s, precioBase=%.2f, stock=%d}",
                id, nombre, categoria, precioBase, stock
        );
    }
}
