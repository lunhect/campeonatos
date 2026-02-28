package es.fplumara.dam1.campeonato.repository;

import es.fplumara.dam1.campeonato.model.Deportista;
import es.fplumara.dam1.campeonato.model.Resultado;

import java.util.*;

public class ResultadoRepositoryImpl implements ResultadoRepository {

    Map<String, Resultado> datos = new HashMap<>();


    @Override
    public void save(Resultado resultado) {
        datos.put(resultado.getId(), resultado); //clave valor
    }

    @Override
    public Optional<Resultado> findById(String id) {
        return Optional.ofNullable(datos.get(id));
    }

    @Override
    public List<Resultado> listAll() {

       return datos.values().stream().toList();

    }

    @Override
    public boolean existsByPruebaYDeportista(String idPrueba, String idDeportista) {

        return datos.values().stream()
                .anyMatch(resultado -> resultado.getIdPrueba().equals(idPrueba) && resultado.getIdDeportista().equals(idDeportista))
                ;


    }
}
