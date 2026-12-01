package ec.edu.uce.pa.grupo.u2;

import java.util.Optional;
import java.util.List;

import ec.edu.uce.pa.grupo.u2.pedidos.application.ClienteService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.EnvioService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.PagoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.ProductoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.VentaService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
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

        Pedido pedido = new Pedido();
        pedido.setProducto("Producto 1");
        pedido.setPrecio(10.0);
        pedido.setNumero("PDD-001");

        this.pedidoService.guardar(pedido);

        Optional<Pedido> pedidoBuscado = this.pedidoService.buscarPorNumeroNamed("PDD-001");
        
        if(pedidoBuscado.isPresent()) {
            System.out.println("Pedido encontrado por número: " + pedidoBuscado.get());
        } else {
            System.out.println("Pedido no encontrado");
        }


        Optional<Pedido> pedidoBuscadoPorProducto = this.pedidoService.buscarPorProductoNamed("Producto 1");
        
        if(pedidoBuscadoPorProducto.isPresent()) {
            System.out.println("Pedido encontrado por producto: " + pedidoBuscadoPorProducto.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        return 0;

    }


}
