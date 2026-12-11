import java.util.*;

public class Panaderia {
    private String nombre;
    private List<Producto> productos;
    private int maxProductos;

    public Panaderia(String nombre, int maxProductos) {
        this.nombre = nombre;
        this.productos = new ArrayList<>();
        this.maxProductos = maxProductos;
    }

    public String getNombre() {
        return this.nombre;
    }

    public boolean espacioDisponible() {
        return this.productos.size() < this.maxProductos;
    }

    public boolean existeNombreProducto(String nombre) {
        Producto producto = null;
        for (Producto p : this.productos) {
            if (p.getNombre().equals(nombre)) {
                // Encontrada
                producto = p;
                break;
            }
        }
        return producto != null;
    }

    public void añadirProducto(String nombre, double precioUnidad, int unidadesDisponibles) {
        Producto producto = new Producto(nombre, precioUnidad, unidadesDisponibles);
        this.productos.add(producto);
    }

    public void actualizarPrecios(double porcentaje) {

        /*
        Stream<Producto> stream = this.productos.stream();
        Stream<Producto> streamSinUnidadesVendidas = stream.filter(p -> p.getUnidadesVendidas() == 0);
        streamSinUnidadesVendidas.forEach(p -> p.actualizarPrecio(porcentaje));
        */

        this.productos.stream().filter(p -> p.getUnidadesVendidas() == 0).forEach(p -> p.actualizarPrecio(porcentaje));

        /*
        for (Producto producto : this.productos) {
            if (productos.getUnidadesVendidas() == 0) {
                double precioActual = producto.getPrecio();
                double incremento = porcentaje * precioActual / 100;
                double precioConIncremento = precioActual + incremento;
                producto.setPrecio(precioConIncremento);
            }
        }
        */
    }

    public int ventasProducto(String nombre) {
        int ventas;
        Producto producto = buscarProductoPorNombre(nombre);
        if (producto != null) {
            ventas = producto.getUnidadesVendidas();    
        }
        else {
            // No hay ningún producto con ese nombre
            ventas = 0;
        }
        return ventas;
    }

    public void eliminarProducto(String nombre) {
        Producto producto = buscarProductoPorNombre(nombre);
        if (producto != null) {
            this.productos.remove(producto);
        }

        //this.productos.remove(referencia);
    }

    private Producto buscarProductoPorNombre(String nombre) {
        Producto producto = null;
        List<Producto> productosPorNombre = this.productos.stream().filter(p -> p.getNombre().equals(nombre)).toList();
        if (productosPorNombre.size() > 0) {
            producto = productosPorNombre.getFirst();
        }
        return producto;
    }

    public String info() {
        String info = this.nombre;
        info += "\n";
        if (this.productos.size() == 0) {
            info += "No hay ningún producto registrado.";
        } else {
            for (Producto producto : this.productos) {
                info += producto.info();
                info += "\n";
            }
        }
        return info;
    }

    public void eliminarProductosSinVentas() {

        List<Producto> productosSinVentas = this.productos.stream().filter(p -> p.getUnidadesVendidas() == 0).toList();
        for (Producto producto : productosSinVentas) {
            this.productos.remove(producto);
        }

        /* ALTERNATIVA CON ITERADORES
        Iterator<Producto> iterator = this.productos.iterator();
        while (iterator.hasNext()) {
            Producto producto = iterator.next();
            if (producto.getUnidadesVendidas() == 0) {
                iterator.remove();
            }
        }
        */

        // ESTO NO FUNCIONA: CON UN BUCLE FOR-EACH NO SE PUEDEN 
        // ELIMINAR ELEMENTOS DE LA LISTA MIENTRAS SE RECORRE
        /*
        for (Producto producto : this.productos) {
            if (producto.getUnidadesVendidas() == 0) {
                this.productos.remove(producto);
            }
        }
        */
    }

    public double totalFacturado() {

        return this.productos.stream().mapToDouble(p -> p.totalFacturado()).sum();

        /*
        double total = 0;
        for (Producto producto : this.productos) {
            total += producto.totalFacturado();
        }
        return total;
        */
    }

    public List<String> nombresProducto() {

        return this.productos.stream().map(p -> p.getNombre()).toList();

        /* ALTERNATIVA
        List<String> nombres = new ArrayList<>();
        for (Producto producto : this.productos) {
            nombres.add(producto.getNombre());
        }
        return nombres;
        */
    }
}