package cl.duoc.reservasalas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import cl.duoc.reservasalas.model.Reserva;
import cl.duoc.reservasalas.service.ReservaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/reservas")
public class ReservaController {
    @Autowired
    private ReservaService reservaService;

    @GetMapping
    public List<Reserva> listarReservas(){
        return reservaService.getAllReservas();
    }

    @GetMapping("{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id){
        try {
            Reserva found = reservaService.getById(id);
            return ResponseEntity.status(HttpStatus.OK).body(found);

        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }

    @PostMapping
    public ResponseEntity<?> agregarReserva(@RequestBody @Valid Reserva reserva){
        try{
            reservaService.addReserva(reserva);
            return ResponseEntity.status(HttpStatus.CREATED).body(reserva);
        } catch (ResponseStatusException e){
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }

    }

    @PutMapping("{id}")
    public ResponseEntity<?> actualizarReserva(@PathVariable @Valid int id, @RequestBody Reserva res){
        try{
            reservaService.updateReserva(id, res);
            return ResponseEntity.status(HttpStatus.OK).body(res);
        }catch(ResponseStatusException e){
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }

    @DeleteMapping("{nombre}")
    public String eliminarReserva(@PathVariable String nombre){
        return reservaService.deleteReserva(nombre);
    }

    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException e){

        String error = e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
