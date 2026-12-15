package com.duoc.floristeriayvivero.Model;

import java.util.List;

public class Arbusto extends Planta {

    public static final List<String> TIPOS_ARBUSTO_VALIDOS = List.of("Lavanda", "Romero", "Hortensia");

    private Boolean tieneEspinas;
    private String tipoArbusto;

    public Arbusto() {
        super();
    }

    public Arbusto(Boolean tieneMaceta, String descripcion, Double alturaCm, Double precio,
                   Boolean tieneEspinas, String tipoArbusto) {
        super(tieneMaceta, descripcion, alturaCm, precio);
        setTieneEspinas(tieneEspinas);
        setTipoArbusto(tipoArbusto);
    }

    public Arbusto(Long id, Boolean tieneMaceta, String descripcion, Double alturaCm, Double precio,
                   Boolean tieneEspinas, String tipoArbusto) {
        super(id, tieneMaceta, descripcion, alturaCm, precio);
        setTieneEspinas(tieneEspinas);
        setTipoArbusto(tipoArbusto);
    }

    public Boolean getTieneEspinas() {
        return tieneEspinas;
    }

    public void setTieneEspinas(Boolean tieneEspinas) {
        if (tieneEspinas == null) {
            throw new IllegalArgumentException("Debe indicar si el arbusto tiene espinas.");
        }
        this.tieneEspinas = tieneEspinas;
    }

    public String getTipoArbusto() {
        return tipoArbusto;
    }

    public void setTipoArbusto(String tipoArbusto) {
        if (tipoArbusto == null || !TIPOS_ARBUSTO_VALIDOS.contains(tipoArbusto.trim())) {
            throw new IllegalArgumentException("Tipo de arbusto inválido. Opciones: " + TIPOS_ARBUSTO_VALIDOS);
        }
        this.tipoArbusto = tipoArbusto.trim();
    }
}