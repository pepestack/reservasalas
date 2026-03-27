package cl.duoc.reservasalas.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import cl.duoc.reservasalas.model.Reserva;


@Repository
public class ReservaRepository{

    private List<Reserva> listaReservas = new ArrayList<>();

    public List<Reserva> obtenerReservas(){
        return listaReservas;
    }

    public Optional<Reserva> buscarPorId(int id){
        for(Reserva res:listaReservas){
            if(res.getId()==id){
                return Optional.of(res);
            }
        }
        return Optional.empty();
    }

    public Reserva agregarReserva(Reserva res){
        listaReservas.add(res);
        return res;
    }

    public Optional<Reserva> actualizarReserva(int id, Reserva res){

        for(int i =0;i < listaReservas.size();i++){
            if(listaReservas.get(i).getId()==id){
                Reserva res1 = new Reserva();
                res1.setNombreSolicitante(res.getNombreSolicitante());
                res1.setSala(res.getSala());
                res1.setFecha(res.getFecha());
                res1.setHora(res.getHora());

                listaReservas.set(i,res1);
                
                return Optional.of(res1);
            }
        }
        return Optional.empty();
    }

    public void eliminarReserva(String nombre){
        for(int i = 0; i < listaReservas.size();i++){
            if(listaReservas.get(i).getNombreSolicitante().equalsIgnoreCase(nombre)){
                listaReservas.remove(i);
                return;
            }
        }
    }
}
