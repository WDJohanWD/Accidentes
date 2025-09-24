package service;

import model.Accidente;
import repository.AccidenteRepository;
import java.util.*;
import java.util.stream.Collectors;

public class AccidenteService {
    private AccidenteRepository repository;

    public AccidenteService(AccidenteRepository repository) {
        this.repository = repository;
    }

    // Accidentes con alcohol o drogas
    public List<Accidente> obtenerAccidentesAlcoholODrogas() {
        return repository.cargarAccidentes().stream()
                .filter(a -> "S".equalsIgnoreCase(a.getPositivaAlcohol()) || "S".equalsIgnoreCase(a.getPositivaDroga()))
                .collect(Collectors.toList());
    }

    // Número de accidentes agrupados por sexo
    public Map<String, Long> contarPorSexoAlcoholODrogas() {
        return obtenerAccidentesAlcoholODrogas().stream()
                .collect(Collectors.groupingBy(Accidente::getSexo, Collectors.counting()));
    }

    // Número de accidentes agrupados por mes
    public Map<String, Long> contarPorMesAlcoholODrogas() {
        return obtenerAccidentesAlcoholODrogas().stream()
                .collect(Collectors.groupingBy(a -> a.getFecha().split("/")[1], Collectors.counting()));
    }

    // Accidentes con atropello a personas
    public List<Accidente> obtenerAtropellos() {
        return repository.cargarAccidentes().stream()
                .filter(a -> a.getTipoAccidente().toLowerCase().contains("atropello"))
                .collect(Collectors.toList());
    }
}
