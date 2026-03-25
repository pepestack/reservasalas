package cl.duoc.reservasalas.repository;

import cl.duoc.reservasalas.model.Reserva;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class ReservaRepository{

    private List<Reserva> listaReservas = new ArrayList<>();

    public List<Reserva> obtenerReservas(){
        return listaReservas;
    }

    public Reserva buscarPorNombre(String nombre){
        for(Reserva res:listaReservas){
            if(res.get)
        }
    }
}
