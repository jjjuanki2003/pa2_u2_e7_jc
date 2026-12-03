package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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
    @NamedQuery(name = "Pago.buscarPorNumero", query = "SELECT p FROM Pago p WHERE p.numero = :numero")
})
@NamedNativeQuery(name = "Pago.buscarPorNumeroNamedNative", query = "SELECT * FROM pagos p WHERE p.pag_numero = :numero", resultClass = Pago.class)
@Entity 
@Table (name = "pagos")
public class Pago {

    @Id 
    @SequenceGenerator (name = "seq_pago", sequenceName = "seq_pago_db", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_pago")
    private Long id;

    @Column (name = "pag_monto")
    private BigDecimal monto;
    @Column (name = "pag_fecha_pago")
    private LocalDateTime fechaPago;
    @Column (name = "pag_metodo_pago")
    private String metodoPago;
    @Column (name = "pag_estado")
    private String estado;
    @Column(name = "pag_numero")
    private String numero;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public BigDecimal getMonto() {
        return monto;
    }
    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
    public LocalDateTime getFechaPago() {
        return fechaPago;
    }
    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }
    public String getMetodoPago() {
        return metodoPago;
    }
    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    @Override
    public String toString() {
        return "Pago [id=" + id + ", monto=" + monto + ", fechaPago=" + fechaPago + ", metodoPago=" + metodoPago
                + ", estado=" + estado + ", numero=" + numero + "]";
    }
    
    
    
}
