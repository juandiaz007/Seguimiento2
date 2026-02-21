import exceptions.*;

import java.io.Serializable;

public class Portafolio implements Serializable {
    private Proveedor[] proveedor;
    private Cliente[] cliente;
    private Producto[] producto;
    private int nProveedores;
    private int nClientes;
    private int nProductos;

    public Portafolio(int maxProveedores, int maxClientes, int maxProductos) {
        proveedor = new Proveedor[maxProveedores];
        cliente = new Cliente[maxClientes];
        producto = new Producto[maxProductos];
        nProveedores = 0;
        nClientes = 0;
        nProductos = 0;
    }

    public void agregarProveedor(Proveedor p) throws CapacidadMaximaException, CodigoDuplicadoException {
        if (nProveedores >= proveedor.length)
            throw new CapacidadMaximaException("Capacidad maxima de proveedores ya alcanzada");
        for (int i = 0; i < nProveedores; i++) {
            if (proveedor[i].getId() == p.getId())
                throw new CodigoDuplicadoException("El codigo esta duplicado");
        }
        proveedor[nProveedores++] = p;
    }

    public void agregarCliente(Cliente c) throws CapacidadMaximaException, CodigoDuplicadoException {
        if (nClientes >= cliente.length)
            throw new CapacidadMaximaException("Capacidad maxima de clientes ya alcanzada");
        for (int i = 0; i < nClientes; i++) {
            if (cliente[i].getId() == c.getId())
                throw new CodigoDuplicadoException("El ID ya existe");
        }
        cliente[nClientes++] = c;
    }

    public void agregarProducto(Producto p) throws CapacidadMaximaException, CodigoDuplicadoException, ProveedorNoExisteException {
        if (nProductos >= producto.length)
            throw new CapacidadMaximaException("Capacidad maxima de productos ya alcanzada");
        for (int i = 0; i < nProductos; i++) {
            if (producto[i].getCodigo() == p.getCodigo())
                throw new CodigoDuplicadoException("El codigo ya existe");
        }
        if (buscarProveedor(p.getIdProveedor()) == null)
            throw new ProveedorNoExisteException("Proveedor no existe");
        if (p.getPrecio() <= 0)
            throw new IllegalArgumentException("Precio mayor que 0");
        if (p.getStock() < 0)
            throw new IllegalArgumentException("Stock mayor que 0");
        producto[nProductos++] = p;

    }
    public Proveedor buscarProveedor(int idProveedor) {
        for (int i = 0; i < nProveedores; i++) {
            if (proveedor[i].getId() == idProveedor) {
                return proveedor[i];
            }
        }
        return null;
    }
    public Producto buscarProducto(int idProducto) {
        for (int i = 0; i < nProductos; i++) {
            if (producto[i].getCodigo() == idProducto) {
                return producto[i];
            }
        }
        return null;
    }

    public void listarClientes() {
        for (int i = 0; i < nClientes; i++) {
            System.out.println(cliente[i]);
        }
    }
    public void listarProductos() {
        for (int i = 0; i < nProductos; i++) {
            System.out.println(producto[i]);
        }
    }
    public void listarProveedores() {
        for (int i = 0; i < nProveedores; i++) {
            Producto p = producto[i];
            Proveedor prov = buscarProveedor(p.getIdProveedor());

            if (prov != null) {
                System.out.println(p + " | Proveedor: " + prov.getNombre());
            } else {
                System.out.println(p + " | Proveedor: Desconocido");
            }
        }
    }

    public void aumentarStockProducto(int codigo, int cantidad) throws ProductoNoExisteException {
        Producto p = buscarProducto(codigo);
        if (p == null) {
            throw new ProductoNoExisteException("Producto no existe");
        }
        p.aumentarStock(cantidad);

    }
    public void venderProducto(int codigo,int cantidad) throws ProductoNoExisteException, StockInsuficienteException {
        Producto p = buscarProducto(codigo);
        if (p == null) {
            throw new ProductoNoExisteException("Producto no existe");
        }
        if (p.getStock() < cantidad) {
            throw new StockInsuficienteException("Cantidad insuficiente");
        }
        p.vender(cantidad);
    }


}