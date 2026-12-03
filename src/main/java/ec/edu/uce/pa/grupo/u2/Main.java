package ec.edu.uce.pa.grupo.u2;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.application.ClienteService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.EnvioService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.PagoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.ProductoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.VentaService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Envio;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Venta;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
    

@QuarkusMain 
public class Main implements QuarkusApplication {

    @Inject 
    private PedidoService pedidoService;

    @Inject 
    private ClienteService clienteService;

    @Inject
    private EnvioService envioService;

    @Inject
    private PagoService pagoService;

    @Inject
    private ProductoService productoService;

    @Inject
    private VentaService ventaService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {


        Optional<Cliente> clienteByNamed = this.clienteService.buscarPorNombreNamed("Juanki");
        if(clienteByNamed.isPresent()){
            System.out.println("Cliente encontrado Named: " + clienteByNamed.get());
        } else {
            System.out.println("Cliente no encontrado Named");
        } 
        
        Optional<Envio> envioByNamed = this.envioService.buscarPorTransportistaNamed("Ismael");
        if(envioByNamed.isPresent()){
            System.out.println("Envío encontrado Named: " +envioByNamed.get());
        } else {
            System.out.println("Envío no encontrado Named");
        }

        Optional<Pago> pagoByNative = this.pagoService.buscarPorNumeroNative("PAG_001");
        if(pagoByNative.isPresent()){
            System.out.println("Pago encontrado: " +pagoByNative.get());
        } else {
            System.out.println("Pago no encontrado");
        }

        
        Optional<Producto> productoByNamed = this.productoService.buscarPorNombreNamed("Laptop");
        if(productoByNamed.isPresent()){
            System.out.println("Producto encontrado Named: " + productoByNamed.get());
        } else {
            System.out.println("Producto no encontrado Named");
        }
        
        Optional<Venta> ventaByNamed = this.ventaService.buscarPorNumeroNamed("VT_01");
        if(ventaByNamed.isPresent()){
            System.out.println("Venta encontrada Named: " +ventaByNamed.get());
        } else {
            System.out.println("Vneta no encontrada Named");
        }


        return 0;
    }


}
