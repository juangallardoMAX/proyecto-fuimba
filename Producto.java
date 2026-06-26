 

/**
 * Representa un producto dentro de un inventario, con su información básica.
 */
public class Producto {

    // nombre del producto
    private String nombre;

    // categoría del producto (ej: "Limpieza", "Alimentos", "Electrónica")
    private String categoria;

    // precio unitario del producto
    private double precio;

    // cantidad en stock del producto
    private int stock;

    /**
     * Crea un nuevo producto con todos sus datos.
     * @param nombre es el nombre del producto
     * @param categoria es la categoría a la que pertenece el producto
     * @param precio es el precio unitario del producto (debe ser mayor o igual a 0)
     * @param stock es la cantidad en stock del producto (debe ser mayor o igual a 0)
     *
     * Precondición: nombre y categoria no deben ser null ni cadenas vacías;
     *               precio >= 0; stock >= 0.
     */
    public Producto(String nombre, String categoria, double precio, int stock) {
        // TODO Implementar este constructor.
        // Recordar chequear la precondición usando assert antes de inicializar los atributos.
        assert nombre != null && !nombre.trim().isEmpty();
        assert categoria != null && !categoria.trim().isEmpty();
        assert precio >= 0;
        assert stock >= 0;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    /**
     * Obtiene el nombre del producto.
     */
    public String obtenerNombre() {
        return nombre;
    }

    /**
     * Obtiene la categoría del producto.
     */
    public String obtenerCategoria() {

        return categoria;
    }

    /**
     * Obtiene el precio unitario del producto.
     */
    public double obtenerPrecio() {
        return precio;
    }

    /**
     * Obtiene el stock actual del producto.
     */
    public int obtenerStock() {
        return stock;
    }

    /**
     * Aumenta el stock del producto en la cantidad indicada.
     * @param cantidad es la cantidad a agregar al stock actual.
     * Precondición: cantidad > 0.
     * Postcondición: el stock queda incrementado en exactamente "cantidad" unidades
     *               respecto al stock que tenía antes de invocar el método.
     */
    public void aumentarStock(int cantidad) {
        // TODO Implementar este método (es un comando: usar @PRE y assert de postcondición).
        assert cantidad > 0;
        int viejoStock = stock;  
        stock = stock + cantidad;
        assert stock == viejoStock + cantidad;
    }

    /**
     * Retorna los detalles del producto, como cadena de caracteres.
     * @return detalles del producto, usando el formato:
     *         "<nombre> [<categoria>] - precio: $<precio> - stock: <stock>"
     */
    public String toString() {
        // TODO Implementar este método.
        String detalle = nombre + "["+categoria+"] - precio : $" + precio + "- stock :" + stock;
        return detalle;
    }

}
