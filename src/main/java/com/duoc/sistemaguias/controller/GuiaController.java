package com.duoc.sistemaguias.controller;

import com.duoc.sistemaguias.dto.GuiaRequest;
import com.duoc.sistemaguias.model.GuiaDespacho;
import com.duoc.sistemaguias.service.GuiaService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/guias")
public class GuiaController {
    private final GuiaService service;

    public GuiaController(GuiaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<GuiaDespacho> crearGuia(@Valid @RequestBody GuiaRequest request) {
        return ResponseEntity.ok(service.crear(request));
    }

    @PostMapping(value = "/{id}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<GuiaDespacho> subirGuia(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(service.subirArchivo(id, file));
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> descargarGuia(@PathVariable Long id) {
        byte[] archivo = service.descargarArchivo(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=guia-" + id + ".pdf")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(archivo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GuiaDespacho> actualizarGuia(@PathVariable Long id, @Valid @RequestBody GuiaRequest request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarGuia(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.ok("Guia eliminada correctamente");
    }

    @GetMapping("/consulta")
    public ResponseEntity<List<GuiaDespacho>> consultarPorTransportistaYFecha(
            @RequestParam String transportista,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(service.consultar(transportista, fecha));
    }
}
