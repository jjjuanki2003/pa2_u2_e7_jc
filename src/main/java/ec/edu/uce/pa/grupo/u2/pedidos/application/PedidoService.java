package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.Optional;
import java.util.List;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import ec.edu.uce.pa.grupo.u2.pedidos.infraestructure.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional
public class PedidoService {

    @Inject 
    private PedidoRepository pedidoRepository;

    public void guardar(Pedido pedido) {
        this.pedidoRepository.create(pedido);
    }

    public Optional<Pedido> buscarPorId(Integer id) {
        return this.pedidoRepository.read(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return this.pedidoRepository.readByNumber(numero);
    }

    public Optional<Pedido> buscarPorNumeroNative(String numero) {
        return this.pedidoRepository.readByNumberNative(numero);
    }
    
    public List<Pedido> buscarTodos() {
        return this.pedidoRepository.readAll();
    }

    public List<Pedido> buscarTodosNative() {
        return this.pedidoRepository.readAllNative();
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepository.update(pedido);
    }

    public void eliminar(Integer id) {
        this.pedidoRepository.delete(id);
    }

    public Optional<Pedido> buscarPorProductoNamed(String producto) {
        return this.pedidoRepository.readByProductNamed(producto);
    }

    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pedidoRepository.readByNumber(numero);
    }

    @MedirTiempo 
    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.pedidoRepository.readByProductNamedNative(producto);
    }

    @MedirTiempo 
    public Optional<Pedido> buscarPorNumeroNamedNative(String numero){
        return this.pedidoRepository.readByNumberNamedNative(numero);
    }

    @MedirTiempo 
    public Optional<Pedido> buscarPorNumeroCriterial(String numeroParametro){ 
        return this.pedidoRepository.readByNumberCriterial(numeroParametro);
    }

     public List<Pedido> buscarAllFiltros(String numero, String producto, Double precioMinimo) {
        return this.pedidoRepository.readAllFiltros(numero, producto, precioMinimo);
    }

}
