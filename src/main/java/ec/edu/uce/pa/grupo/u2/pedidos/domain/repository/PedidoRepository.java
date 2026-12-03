package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    //Create
    public void create(Pedido pedido);
    //Read
    public Optional<Pedido> read(Integer id);

    public Optional<Pedido> readByNumber(String numero);

    public List<Pedido> readAll();

    public Optional<Pedido> readByNumberNative(String numero);

    public Optional<Pedido> readByNumberNamed(String numero);

    public List<Pedido> readAllNative();
    
    public Optional<Pedido> readByProductNamed(String producto);
    
    public Optional<Pedido> readByProductNamedNative(String producto);
    
    public Optional<Pedido> readByNumberNamedNative(String numero);
    
    public Optional<Pedido> readByNumberCriterial(String numeroParametro);
  
    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo);
    //Update
    public void update(Pedido pedido);
    //Delete
    public void delete(Integer id);


    


}
