package cl.duoc.reservasalas.service;

import cl.duoc.reservasalas.model.Reserva;
import cl.duoc.reservasalas.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservaService {
    @Autowired
    private ReservaRepository reservaRepository;

    public List<Reserva> getAllReservas(){
        return (List<Reserva>) reservaRepository.findAll();
    }

    public Reserva getByNombreSol(String nombre){
        return reservaRepository.findByNombre(nombre).orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
    }

    public Reserva addReserva(Reserva reserva){
        boolean existe =
    }
}
