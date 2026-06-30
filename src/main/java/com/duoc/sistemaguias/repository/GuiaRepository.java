package com.duoc.sistemaguias.repository;

import com.duoc.sistemaguias.model.GuiaDespacho;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class GuiaRepository {
    private final ConcurrentHashMap<Long, GuiaDespacho> data = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public GuiaDespacho save(GuiaDespacho guia) {
        if (guia.getId() == null) {
            guia.setId(sequence.getAndIncrement());
        }
        data.put(guia.getId(), guia);
        return guia;
    }

    public Optional<GuiaDespacho> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }

    public void deleteById(Long id) {
        data.remove(id);
    }

    public List<GuiaDespacho> findByTransportistaAndFecha(String transportista, LocalDate fecha) {
        List<GuiaDespacho> result = new ArrayList<>();
        for (GuiaDespacho guia : data.values()) {
            boolean sameTransportista = guia.getTransportista().equalsIgnoreCase(transportista);
            boolean sameFecha = guia.getFecha().equals(fecha);
            if (sameTransportista && sameFecha) {
                result.add(guia);
            }
        }
        return result;
    }
}
