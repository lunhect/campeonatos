package es.fplumara.dam1.campeonato.service;

import es.fplumara.dam1.campeonato.exception.DuplicadoException;
import es.fplumara.dam1.campeonato.exception.NoEncontradoException;
import es.fplumara.dam1.campeonato.exception.OperacionNoPermitidaException;
import es.fplumara.dam1.campeonato.model.Deportista;
import es.fplumara.dam1.campeonato.model.LineaRanking;
import es.fplumara.dam1.campeonato.model.Resultado;
import es.fplumara.dam1.campeonato.model.TipoPrueba;
import es.fplumara.dam1.campeonato.repository.DeportistaRepository;
import es.fplumara.dam1.campeonato.repository.ResultadoRepository;

import java.util.List;

public class CampeonatoService {

private DeportistaRepository deportistaRepository;

private ResultadoRepository resultadoRepository;
//Inyección de dependencias
    public CampeonatoService(DeportistaRepository deportistaRepository, ResultadoRepository resultadoRepository) {
        this.deportistaRepository = deportistaRepository;
        this.resultadoRepository = resultadoRepository;
    }

   public void registrarDeportista(Deportista deportista){

        if (deportista == null || deportista.getId() ==  null ||  deportista.getPais() == null || deportista.getNombre().isBlank()   || deportista.getPais().isBlank()  ) {

        throw new IllegalArgumentException();

        }

        // deportista con el mismo id, present: igual
            if (deportistaRepository.findById(deportista.getId()).isPresent()) {
                throw new DuplicadoException();


            }

            deportistaRepository.save(deportista);

    }

     public void registrarResultado(Resultado r) {

        if (r == null || r.getId() == null || r.getIdPrueba() == null || r.getIdDeportista() == null || r.getId().isBlank() ||r.getIdPrueba().isBlank() || r.getIdDeportista().isBlank()){
            throw new IllegalArgumentException();
        }

        if (r.getTipoPrueba() ==  null){
            throw new IllegalArgumentException();
        }

        if (r.getPosicion() <= 0 ){
            throw new IllegalArgumentException();
        }

        if (resultadoRepository.findById(r.getId()).isPresent()){
      throw new DuplicadoException();
        }

         if (!deportistaRepository.findById(r.getIdDeportista()).isPresent()){
             throw new NoEncontradoException();
         }

         if (resultadoRepository.existsByPruebaYDeportista(r.getIdPrueba(), r.getIdDeportista())){
             throw new OperacionNoPermitidaException();
         }


resultadoRepository.save(r);
}


public List<LineaRanking> ranking(){





}



}
