import java.io.Serializable;

public class Producto implements Serializable {
    private int codigo;
    private String nombre;
    private double precio;
    private int stock;
    private int idProveedor;

    public Producto(int codigo, String nombre, double precio, int stock, int idProveedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.idProveedor = idProveedor;
    }
    public int getStock(){
        return stock;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCodigo() {
        return codigo;
    }

    public int getIdProveedor() {
        return idProveedor;
    }
    public void aumentarStock(int cantidad) {
        if  (cantidad > 0) {
            this.stock += cantidad;
        }

    }
    public void vender(int cantidad) {
        if (cantidad > 0 && cantidad <= stock) {
            this.stock -= cantidad;
        }

    }

    @Override
    public String toString() {
        return "Producto{" +
                "codigo=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", idProveedor=" + idProveedor +
                '}';
    }
}
