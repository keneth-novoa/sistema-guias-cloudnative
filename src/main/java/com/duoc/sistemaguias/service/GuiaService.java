package com.duoc.sistemaguias.service;

import com.duoc.sistemaguias.dto.GuiaRequest;
import com.duoc.sistemaguias.model.GuiaDespacho;
import com.duoc.sistemaguias.repository.GuiaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Service
public class GuiaService {
    private final GuiaRepository repository;
    private final S3Service s3Service;

    public GuiaService(GuiaRepository repository, S3Service s3Service) {
        this.repository = repository;
        this.s3Service = s3Service;
    }

    public GuiaDespacho crear(GuiaRequest request) {
        GuiaDespacho guia = new GuiaDespacho(null, request.getTransportista(), request.getDestino(), request.getDescripcionPedido(), request.getFecha(), null);
        return repository.save(guia);
    }

    public GuiaDespacho actualizar(Long id, GuiaRequest request) {
        GuiaDespacho guia = repository.findById(id).orElseThrow(() -> new RuntimeException("Guia no encontrada"));
        guia.setTransportista(request.getTransportista());
        guia.setDestino(request.getDestino());
        guia.setDescripcionPedido(request.getDescripcionPedido());
        guia.setFecha(request.getFecha());
        return repository.save(guia);
    }

    public void eliminar(Long id) {
        repository.findById(id).orElseThrow(() -> new RuntimeException("Guia no encontrada"));
        repository.deleteById(id);
    }

    public GuiaDespacho subirArchivo(Long id, MultipartFile file) throws IOException {
        GuiaDespacho guia = repository.findById(id).orElseThrow(() -> new RuntimeException("Guia no encontrada"));
        String key = s3Service.subirArchivo(id, file);
        guia.setArchivoS3(key);
        return repository.save(guia);
    }

    public byte[] descargarArchivo(Long id) {
        GuiaDespacho guia = repository.findById(id).orElseThrow(() -> new RuntimeException("Guia no encontrada"));
        if (guia.getArchivoS3() == null) {
            throw new RuntimeException("La guia no tiene archivo en S3");
        }
        return s3Service.descargarArchivo(guia.getArchivoS3());
    }

    public List<GuiaDespacho> consultar(String transportista, LocalDate fecha) {
        return repository.findByTransportistaAndFecha(transportista, fecha);
    }
}
