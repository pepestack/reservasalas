package cl.duoc.reservasalas.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import cl.duoc.reservasalas.model.Reserva;
import cl.duoc.reservasalas.repository.ReservaRepository;

@Service
public class ReservaService {
    @Autowired
    private ReservaRepository reservaRepository;

    public List<Reserva> getAllReservas(){
        return reservaRepository.obtenerReservas();
    }

    public Reserva getById(int id){
        return reservaRepository.buscarPorId(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Reserva no encontrada"));
    }

    public Reserva addReserva(Reserva reserva){
        for(Reserva res:reservaRepository.obtenerReservas()){
            if(res.getFecha().equals(reserva.getFecha()) && res.getHora().equals(reserva.getHora()) && res.getSala().equalsIgnoreCase(reserva.getSala())){
                throw new ResponseStatusException(HttpStatus.CONFLICT,"Ya esta reservada la sala en esa fecha y hora");
            }
            
        }
        if(reserva.getFecha().isBefore(LocalDate.now())){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"La fecha de la reserva no puede ser anterior a hoy");
        }
        reservaRepository.agregarReserva(reserva);
        return reserva;
    }

    public Reserva updateReserva(int id, Reserva reserva){
        for(Reserva res:reservaRepository.obtenerReservas()){
            if(res.getFecha().equals(reserva.getFecha()) && res.getHora().equals(reserva.getHora()) && res.getSala().equalsIgnoreCase(reserva.getSala())){
                throw new ResponseStatusException(HttpStatus.CONFLICT,"Esa sala con fecha y hora ya esta reservada");
            }
        }
        return reservaRepository.actualizarReserva(id, reserva).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"La reserva no existe"));
    }

    public String deleteReserva(String nombre){
        reservaRepository.eliminarReserva(nombre);
        return "Reserva eliminada";
    }

    
}
