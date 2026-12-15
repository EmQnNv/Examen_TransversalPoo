package com.duoc.floristeriayvivero.Model;

import java.util.List;

public class Flor extends Planta {

    public static final List<String> TIPOS_FLOR_VALIDOS = List.of("Rosa", "Lirio", "Tulipán");

    private Boolean esPerfumada;
    private String tipoFlor;

    public Flor() {
        super();
    }

    public Flor(Boolean tieneMaceta, String descripcion, Double alturaCm, Double precio,
                Boolean esPerfumada, String tipoFlor) {
        super(tieneMaceta, descripcion, alturaCm, precio);
        setEsPerfumada(esPerfumada);
        setTipoFlor(tipoFlor);
    }

    public Flor(Long id, Boolean tieneMaceta, String descripcion, Double alturaCm, Double precio,
                Boolean esPerfumada, String tipoFlor) {
        super(id, tieneMaceta, descripcion, alturaCm, precio);
        setEsPerfumada(esPerfumada);
        setTipoFlor(tipoFlor);
    }

    public Boolean getEsPerfumada() {
        return esPerfumada;
    }

    public void setEsPerfumada(Boolean esPerfumada) {
        if (esPerfumada == null) {
            throw new IllegalArgumentException("Debe indicar si la flor es perfumada.");
        }
        this.esPerfumada = esPerfumada;
    }

    public String getTipoFlor() {
        return tipoFlor;
    }

    public void setTipoFlor(String tipoFlor) {
        if (tipoFlor == null || !TIPOS_FLOR_VALIDOS.contains(tipoFlor.trim())) {
            throw new IllegalArgumentException("Tipo de flor inválido. Opciones: " + TIPOS_FLOR_VALIDOS);
        }
        this.tipoFlor = tipoFlor.trim();
    }
}