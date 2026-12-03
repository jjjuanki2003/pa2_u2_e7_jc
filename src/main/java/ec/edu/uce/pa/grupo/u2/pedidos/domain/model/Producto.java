package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedQueries ({
    @NamedQuery(name= "Producto.buscarPorNombre", query = "SELECT p FROM Producto p WHERE p.nombre = :nombre")
})
@NamedNativeQuery(name = "Producto.buscarPorNombreNamedNative", query = "SELECT * FROM productos p WHERE p.prod_nombre = :nombre ", resultClass = Producto.class)
@Entity
@Table (name = "productos")
public class Producto {

    @Id 
    @SequenceGenerator(name = "seq_producto", sequenceName = "seq_producto_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_producto")
    private Long id;
    @Column (name = "prod_nombre")
    private String nombre;
    @Column (name = "prod_descripcion")
    private String descripcion;
    @Column (name = "prod_precio")
    private BigDecimal precio;
    @Column (name = "prod_stock")
    private Integer stock;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public BigDecimal getPrecio() {
        return precio;
    }
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
    public Integer getStock() {
        return stock;
    }
    public void setStock(Integer stock) {
        this.stock = stock;
    }
    @Override
    public String toString() {
        return "Producto [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", precio=" + precio
                + ", stock=" + stock + "]";
    }
    
    
}
