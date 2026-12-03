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


        Optional<Cliente> clienteByNamed = this.clienteService.buscarPorNombreNamedNative("Juanki");
        if(clienteByNamed.isPresent()){
            System.out.println("Cliente encontrado Named Native: " + clienteByNamed.get());
        } else {
            System.out.println("Cliente no encontrado Named Native");
        } 
        
        Optional<Envio> envioByNamed = this.envioService.buscarPorTransportistaNamedNative("Ismael");
        if(envioByNamed.isPresent()){
            System.out.println("Envío encontrado Named Nativ: " +envioByNamed.get());
        } else {
            System.out.println("Envío no encontrado Named Native");
        }

        Optional<Pago> pagoByNative = this.pagoService.buscarPorNumeroNamedNative("PAG_001");
        if(pagoByNative.isPresent()){
            System.out.println("Pago encontrado Named Native: " +pagoByNative.get());
        } else {
            System.out.println("Pago no encontrado Named Native");
        }

        
        Optional<Producto> productoByNamed = this.productoService.buscarPorNombreNamedNative("Laptop");
        if(productoByNamed.isPresent()){
            System.out.println("Producto encontrado Named Native: " + productoByNamed.get());
        } else {
            System.out.println("Producto no encontrado Named Native");
        }
        
        Optional<Venta> ventaByNamed = this.ventaService.bscarPorNumeroNamedNative("VT_01");
        if(ventaByNamed.isPresent()){
            System.out.println("Venta encontrada Named Native: " +ventaByNamed.get());
        } else {
            System.out.println("Venta no encontrada Named Native");
        }


        return 0;
    }


}
