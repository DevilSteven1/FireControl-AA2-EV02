package com.firecontrol.model;

public class Apartamento {
    private int id;
    private String torre;
    private String numero;
    private String residente;
    private String telefono;
    private String codigoDispositivo;
    private String tipoDispositivo;
    private String estado;
    private String estadoDispositivo;

    public Apartamento() { }

    public Apartamento(String torre, String numero, String residente, String telefono,
                       String codigoDispositivo, String tipoDispositivo, String estado) {
        this.torre = torre;
        this.numero = numero;
        this.residente = residente;
        this.telefono = telefono;
        this.codigoDispositivo = codigoDispositivo;
        this.tipoDispositivo = tipoDispositivo;
        this.estado = estado;
        this.estadoDispositivo = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTorre() { return torre; }
    public void setTorre(String torre) { this.torre = torre; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getResidente() { return residente; }
    public void setResidente(String residente) { this.residente = residente; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCodigoDispositivo() { return codigoDispositivo; }
    public void setCodigoDispositivo(String codigoDispositivo) { this.codigoDispositivo = codigoDispositivo; }
    public String getTipoDispositivo() { return tipoDispositivo; }
    public void setTipoDispositivo(String tipoDispositivo) { this.tipoDispositivo = tipoDispositivo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getEstadoDispositivo() { return estadoDispositivo; }
    public void setEstadoDispositivo(String estadoDispositivo) { this.estadoDispositivo = estadoDispositivo; }
    public String getUbicacion() { return "Torre " + torre + " - " + numero; }
}
