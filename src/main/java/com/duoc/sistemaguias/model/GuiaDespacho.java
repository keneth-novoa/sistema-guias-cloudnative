package com.duoc.sistemaguias.model;

import java.time.LocalDate;

public class GuiaDespacho {
    private Long id;
    private String transportista;
    private String destino;
    private String descripcionPedido;
    private LocalDate fecha;
    private String archivoS3;

    public GuiaDespacho() {}

    public GuiaDespacho(Long id, String transportista, String destino, String descripcionPedido, LocalDate fecha, String archivoS3) {
        this.id = id;
        this.transportista = transportista;
        this.destino = destino;
        this.descripcionPedido = descripcionPedido;
        this.fecha = fecha;
        this.archivoS3 = archivoS3;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTransportista() { return transportista; }
    public void setTransportista(String transportista) { this.transportista = transportista; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public String getDescripcionPedido() { return descripcionPedido; }
    public void setDescripcionPedido(String descripcionPedido) { this.descripcionPedido = descripcionPedido; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getArchivoS3() { return archivoS3; }
    public void setArchivoS3(String archivoS3) { this.archivoS3 = archivoS3; }
}
