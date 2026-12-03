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
        pedido.setProducto("Producto 3");
        pedido.setPrecio(10.0);
        pedido.setNumero("PDD-003");

        this.pedidoService.guardar(pedido);

        Optional<Pedido> pedidoBuscado = this.pedidoService.buscarPorNumeroNamed("PDD-002");
        
        if(pedidoBuscado.isPresent()) {
            System.out.println("Pedido encontrado por número: " + pedidoBuscado.get());
        } else {
            System.out.println("Pedido no encontrado");
        }


        Optional<Pedido> pedidoBuscadoPorProducto = this.pedidoService.buscarPorProductoNamed("Producto 2");
        
        if(pedidoBuscadoPorProducto.isPresent()) {
            System.out.println("Pedido encontrado por producto: " + pedidoBuscadoPorProducto.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        Optional<Pedido> pedidoBuscadoPorProductoNative = this.pedidoService.buscarPorProductoNamedNative("Producto 3");
        if(pedidoBuscadoPorProductoNative.isPresent()) {
            System.out.println("Pedido encontrado por producto NamedNative: " + pedidoBuscadoPorProductoNative.get());
        } else {
            System.out.println("Pedido no encontrado NamedNative");
        }

        Optional<Pedido> pedidoBuscadoPorNumeroNative = this.pedidoService.buscarPorNumeroNamedNative("PDD-003");
        if(pedidoBuscadoPorNumeroNative.isPresent()) {
            System.out.println("Pedido encontrado por número NamedNative: " + pedidoBuscadoPorNumeroNative.get());
        } else {
            System.out.println("Pedido no encontrado NamedNative");
        }

        Optional<Pedido> pedidoBuscadoPorNumeroCriterial = this.pedidoService.buscarPorNumeroCriterial("PDD-003");
        if(pedidoBuscadoPorNumeroCriterial.isPresent()) {
            System.out.println("Pedido encontrado por número Criterial: " + pedidoBuscadoPorNumeroCriterial.get());
        } else {
            System.out.println("Pedido no encontrado Criterial");
        }

        List<Pedido> pedidosFiltrados = this.pedidoService.buscarAllFiltros("PDD-003", "Producto 3", 5.0);
        pedidosFiltrados.forEach(System.out::println);

        List<Pedido> pedidosFiltrados2 = this.pedidoService.buscarAllFiltros(null, "Producto 3", null);
        pedidosFiltrados2.forEach(System.out::println);

        List<Pedido> pedidosFiltrados3 = this.pedidoService.buscarAllFiltros(null, null, 5.0);
        pedidosFiltrados3.forEach(System.out::println);

        List<Pedido> pedidosFiltrados4 = this.pedidoService.buscarAllFiltros("PDD-003", null, null);


        return 0;

    }


}
