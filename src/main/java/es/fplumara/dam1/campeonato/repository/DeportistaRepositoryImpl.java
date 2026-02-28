package es.fplumara.dam1.campeonato.repository;

import es.fplumara.dam1.campeonato.model.Deportista;

import java.util.*;

public class DeportistaRepositoryImpl implements DeportistaRepository {
    //creo el mapa
    Map<String, Deportista> datos = new HashMap<>();


    @Override
    public void save(Deportista deportista) {
        datos.put(deportista.getId(), deportista);
    }

    @Override
    public Optional<Deportista> findById(String id) {
        return Optional.ofNullable(datos.get(id));

    }

    @Override
    public List<Deportista> listAll() {
        return  datos.values().stream().toList();
    }

    public List<Deportista> findByPais(String pais) {

        return datos.values()
                .stream()
                .filter(deportista -> deportista.getPais().equals(pais))
                .toList();

    }


}
