package com.duoc.floristeriayvivero.Model;

import java.util.List;

public class PlantaFrutal extends Planta {

    public static final List<String> TIPOS_FRUTA_VALIDOS = List.of("Limón", "Naranja", "Manzana", "Palta");

    private String tipoFruta;             // Texto (String)
    private Boolean estaEnProduccion;     // Booleano (Boolean)
    private Integer mesesParaCosecha;     // Entero (Integer)
    private Double diametroTroncoCm;      // Decimal (Double)

    public PlantaFrutal() {
        super();
    }

    public PlantaFrutal(Boolean tieneMaceta, String descripcion, Double alturaCm, Double precio,
                        String tipoFruta, Boolean estaEnProduccion,
                        Integer mesesParaCosecha, Double diametroTroncoCm) {
        super(tieneMaceta, descripcion, alturaCm, precio);
        setTipoFruta(tipoFruta);
        setEstaEnProduccion(estaEnProduccion);
        setMesesParaCosecha(mesesParaCosecha);
        setDiametroTroncoCm(diametroTroncoCm);
    }

    public PlantaFrutal(Long id, Boolean tieneMaceta, String descripcion, Double alturaCm, Double precio,
                        String tipoFruta, Boolean estaEnProduccion,
                        Integer mesesParaCosecha, Double diametroTroncoCm) {
        super(id, tieneMaceta, descripcion, alturaCm, precio);
        setTipoFruta(tipoFruta);
        setEstaEnProduccion(estaEnProduccion);
        setMesesParaCosecha(mesesParaCosecha);
        setDiametroTroncoCm(diametroTroncoCm);
    }

    public String getTipoFruta() {
        return tipoFruta;
    }

    public void setTipoFruta(String tipoFruta) {
        if (tipoFruta == null || !TIPOS_FRUTA_VALIDOS.contains(tipoFruta.trim())) {
            throw new IllegalArgumentException("Tipo de fruta inválido. Opciones: " + TIPOS_FRUTA_VALIDOS);
        }
        this.tipoFruta = tipoFruta.trim();
    }

    public Boolean getEstaEnProduccion() {
        return estaEnProduccion;
    }

    public void setEstaEnProduccion(Boolean estaEnProduccion) {
        if (estaEnProduccion == null) {
            throw new IllegalArgumentException("Debe indicar si la planta frutal está en producción.");
        }
        this.estaEnProduccion = estaEnProduccion;
    }

    public Integer getMesesParaCosecha() {
        return mesesParaCosecha;
    }

    public void setMesesParaCosecha(Integer mesesParaCosecha) {
        if (mesesParaCosecha == null || mesesParaCosecha < 1 || mesesParaCosecha > 60) {
            throw new IllegalArgumentException("Los meses para cosecha deben ser un entero entre 1 y 60.");
        }
        this.mesesParaCosecha = mesesParaCosecha;
    }

    public Double getDiametroTroncoCm() {
        return diametroTroncoCm;
    }

    public void setDiametroTroncoCm(Double diametroTroncoCm) {
        if (diametroTroncoCm == null || diametroTroncoCm <= 0 || diametroTroncoCm > 150.0) {
            throw new IllegalArgumentException("El diámetro del tronco debe ser mayor a 0 y hasta 150 cm.");
        }
        this.diametroTroncoCm = diametroTroncoCm;
    }
}