package ProyectoFinal1;

public class Producto {
    private String nombre;
    private int cantidad;
    private String unidad;
    private String categoria;
    private int prioridad;
    private double precio;

    public Producto(String nombre, int cantidad, String unidad, String categoria, int prioridad, double precio) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.unidad = unidad;
        this.categoria = categoria;
        this.prioridad = prioridad;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getPrioridad() { return prioridad; }
    public void setPrioridad(int prioridad) { this.prioridad = prioridad; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public double getSubtotal() {
        return cantidad * precio;
    }
}
