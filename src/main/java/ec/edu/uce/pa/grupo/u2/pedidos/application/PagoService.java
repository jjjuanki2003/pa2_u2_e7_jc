package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class PagoService {

    @Inject 
    private PagoRepository pagoRepository;

    public void guardar(Pago pago) {
        this.pagoRepository.create(pago);
    }

    public Optional<Pago> findById(Long id) {
        return this.pagoRepository.read(id);
    }

    public Optional<Pago> findByNumero(String numero) {
        return this.pagoRepository.readByNumber(numero);
    }

    public void actualizar(Pago pago) {
        this.pagoRepository.update(pago);
    }

    public void eliminar(Long id) {
        this.pagoRepository.delete(id);
    }

    public Optional<Pago> buscarPorNumeroNative(String numero) {
        return this.pagoRepository.readByNumberNative(numero);
    }

    public Optional<Pago> buscarPorNumeroNamed(String numero){ 
        return this.pagoRepository.readByNumberNamed(numero);
    }

    public Optional<Pago> buscarPorNumeroNamedNative(String numero){ 
        return this.pagoRepository.readByNumberNamedNative(numero);
    }
}
