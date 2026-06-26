GestionInventario: Representación de un administrador de inventario de productos,
en base a dos clases principales:
- Producto: representa un producto, con su nombre, categoría, precio y stock.
- Inventario: representa el inventario de un depósito, usando un ARREGLO de tamaño
  fijo (Producto[]) para almacenar los productos, y ofreciendo consultas que
  devuelven tanto ArrayList como arreglos.

Tareas a implementar en clase Producto:
- Implementar el constructor de la clase, incluyendo el chequeo de precondición
  (se describe la funcionalidad esperada en el comentario del método).
- Implementar funcionalidad de:
    public void aumentarStock(int cantidad)
  incluyendo chequeo de precondición (@PRE) y postcondición (assert).
- Implementar funcionalidad de:
    public String toString()
  (se describe el formato esperado en el comentario del método).

Tareas a implementar en clase Inventario:
- Implementar funcionalidad de:
    public void agregarProducto(Producto producto)
  incluyendo chequeo de precondición y postcondición (usar assert).
  Práctica de: arreglos[], precondición, postcondición.

- Implementar funcionalidad de:
    public ArrayList<Producto> obtenerProductosPorCategoria(String categoria)
  Práctica de: recorrido con for-each, manejo de un arreglo con posiciones
  parcialmente ocupadas, construcción de un ArrayList como resultado.

- Implementar funcionalidad de:
    public double calcularValorTotalInventario()
  Práctica de: for clásico (con índice), acumulación de un resultado numérico.

- Implementar funcionalidad de:
    public String[] obtenerNombresProductos()
  Práctica de: creación de un nuevo arreglo, for clásico (con índice).

- Implementar funcionalidad de:
    public boolean repOK()
  Práctica de: invariante de representación, dobles for anidados para
  detectar duplicados, validación de los límites del arreglo (null más allá
  de "cantidad").

Notas:
- El método "existeProducto" ya está implementado, y puede usarse como
  ayuda dentro de "agregarProducto".
- El constructor de Inventario ya está implementado, como ejemplo de cómo
  chequear precondiciones y la postcondición (repOK) al final del constructor.
- Recordar la convención de @PRE en los comandos (métodos que modifican el
  estado del objeto), y postcondiciones con assert para verificar el efecto
  esperado.
