import java.util.ArrayList;

/**
 * Representa el inventario de un depósito, formado por un arreglo de productos
 * de tamaño fijo. Permite agregar productos, consultar información y
 * verificar su consistencia interna.
 */
public class Inventario {

    // nombre del depósito
    private String nombreDeposito;

    // arreglo de tamaño fijo que almacena los productos
    private Producto[] productos;

    // cantidad de productos efectivamente almacenados en el arreglo
    // (las posiciones desde "cantidad" hasta productos.length - 1 deben estar en null)
    private int cantidad;

    /**
     * Constructor de la clase Inventario. Crea un inventario vacío, con la
     * capacidad máxima indicada.
     * @param nombreDeposito es el nombre del depósito.
     * @param capacidadMaxima es la cantidad máxima de productos que puede
     *        almacenar el inventario.
     * Precondición: nombreDeposito no debe ser null ni vacío; capacidadMaxima > 0.
     */
    public Inventario(String nombreDeposito, int capacidadMaxima) {
        //Completar
        assert nombreDeposito != null && !nombreDeposito.trim().isEmpty();
        assert capacidadMaxima > 0;
        productos = new Producto [capacidadMaxima];
        cantidad = 0;
    }

    /**
     * Agrega un nuevo producto al inventario.
     * @param producto es el producto a agregar.
     * Precondición: producto no debe ser null; no debe existir ya un producto
     *               con el mismo nombre en el inventario; debe haber espacio
     *               disponible en el arreglo (cantidad < productos.length).
     * Postcondición: el producto queda almacenado en el arreglo, en la primera
     *               posición libre, y la cantidad de productos almacenados se
     *               incrementa en 1.
     */
    public void agregarProducto(Producto producto) {
        // TODO Implementar este método.
        // Ayuda:
        // 1) Chequear la precondición con assert (usar el método existeProducto).
        // 2) Guardar "producto" en la posición "cantidad" del arreglo "productos".
        // 3) Incrementar "cantidad".
        // 4) Chequear la postcondición con assert (tamaño y contenido).
        assert producto !=null;
        assert !existeProducto(producto.obtenerNombre());
        assert cantidad < productos.length;
        int cantidadPrevia = cantidad;
        productos [cantidad] = producto;
        cantidad ++; 
        assert productos[cantidadPrevia] == producto;
        assert cantidadPrevia +1 == cantidad;
    }

    /**
     * Indica si ya existe un producto con el nombre dado en el inventario.
     * @param nombre es el nombre a buscar.
     * @return true si existe un producto con ese nombre, false en caso contrario.
     */
    private boolean existeProducto(String nombre) {
        assert nombre !=null && !nombre.trim().isEmpty();
        for ( int i = 0; i < cantidad ; i++){
            if(productos[i].obtenerNombre().equals(nombre)){
                return true;
            }
        
    }
    return false;
    }      

    /**
     * Retorna todos los productos de una categoría dada.
     * @param categoria es la categoría buscada.
     * @return un ArrayList con todos los productos del inventario cuya
     *         categoría coincide con la dada (manteniendo el orden en el que
     *         se encuentran en el arreglo).
     * Precondición: categoria no debe ser null ni vacía.
     */
     public ArrayList<Producto> obtenerProductosPorCategoria(String categoria) {
        // TODO Implementar este método usando un for-each sobre "productos"
        // (cuidado: el arreglo puede tener posiciones en null más allá de "cantidad").
        assert categoria !=null;
        ArrayList<Producto> lista = new ArrayList<Producto>(); 
        for (Producto p : productos){
            if (p != null) {
            if (p.obtenerCategoria().equals(categoria)) {
                lista.add(p);
            }
            }
        }
        return lista;
    }   
    /**
     * Calcula el valor total del inventario, es decir, la suma de
     * (precio * stock) de todos los productos almacenados.
     * @return el valor total del inventario.
     */
    public double calcularValorTotalInventario() {
        // TODO Implementar este método usando un for clásico (con índice)
        // recorriendo solamente las posiciones ocupadas del arreglo.+
        double total = 0; 
        for (int i = 0 ; i < cantidad ; i++){
            if (productos [i] != null){
            total += productos[i].obtenerPrecio() * productos[i].obtenerStock();
            }
        }
        return total;
    }

    /**
     * Retorna un arreglo con los nombres de todos los productos almacenados,
     * respetando el orden en el que se encuentran en el inventario.
     * @return un arreglo de Strings de tamaño "cantidad", con los nombres
     *         de los productos.
     */
    public String[] obtenerNombresProductos() {
        // TODO Implementar este método usando un for clásico (con índice).
        // Ayuda: crear un nuevo arreglo de Strings de tamaño "cantidad" y
        // completarlo recorriendo "productos".
        String [] mostrarNombres = new String [cantidad];
        for ( int i = 0; i < cantidad ; i++){
            mostrarNombres[i] = productos[i].obtenerNombre(); 
        }
        return mostrarNombres;
    }

    /**
     * Invariante de representación de la clase. Un objeto de tipo Inventario
     * es internamente consistente si:
     * - El nombre del depósito es no nulo y no vacío.
     * - "cantidad" está entre 0 y productos.length (inclusive).
     * - Las posiciones del arreglo "productos" desde 0 hasta cantidad - 1 no
     *   son null.
     * - Las posiciones del arreglo "productos" desde cantidad hasta
     *   productos.length - 1 son null.
     * - No hay dos productos distintos con el mismo nombre entre las
     *   posiciones ocupadas del arreglo.
     */
    public boolean repOK() {
        // TODO Implementar este método.
        // Ayuda: usar dos for (uno externo y uno interno, como en Fonoteca.repOK())
        // para comparar cada producto ocupado con los siguientes y descartar nombres repetidos.
        if ( nombreDeposito == null || nombreDeposito.trim().isEmpty()){
            return false;
        }
        if (cantidad < 0 || cantidad > productos.length){
            return false;
        }
        for (int i = 0; i < cantidad ; i++){
            if ( productos[i] == null )
            return false;
        }
        for (int i = cantidad; i < productos.length ; i++){
            if ( productos[i] == null)
            return false;
        }
        for (int i = 0 ; i < cantidad ;i++) {
            Producto p = productos [i];
                for ( int j = i+1; j < cantidad ;j++){
                    if ( p.obtenerNombre().equals(productos[j].obtenerNombre()))
                    return false;
                }
        }
        return true;
    }
}
