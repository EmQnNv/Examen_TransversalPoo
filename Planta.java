package com.duoc.floristeriayvivero.Model;

public abstract class Planta {

    private Long id;
    private Boolean tieneMaceta;
    private String descripcion;
    private Double alturaCm;
    private Double precio;

    public Planta() {
    }

    public Planta(Boolean tieneMaceta, String descripcion, Double alturaCm, Double precio) {
        this(null, tieneMaceta, descripcion, alturaCm, precio);
    }

    public Planta(Long id, Boolean tieneMaceta, String descripcion, Double alturaCm, Double precio) {
        setId(id);
        setTieneMaceta(tieneMaceta);
        setDescripcion(descripcion);
        setAlturaCm(alturaCm);
        setPrecio(precio);
    }

    // Campo calculado para la TableView (no se guarda en Oracle)
    public String getPorte() {
        if (alturaCm == null) {
            return "";
        }
        if (alturaCm < 30.0) {
            return "Pequeña";
        } else if (alturaCm < 100.0) {
            return "Mediana";
        } else {
            return "Grande";
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        if (id != null && id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor a 0.");
        }
        this.id = id;
    }

    public Boolean getTieneMaceta() {
        return tieneMaceta;
    }

    public void setTieneMaceta(Boolean tieneMaceta) {
        if (tieneMaceta == null) {
            throw new IllegalArgumentException("Debe indicar si tiene maceta.");
        }
        this.tieneMaceta = tieneMaceta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        this.descripcion = descripcion.trim();
    }

    public Double getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(Double alturaCm) {
        if (alturaCm == null || alturaCm <= 0) {
            throw new IllegalArgumentException("La altura debe ser mayor a 0 cm.");
        }
        this.alturaCm = alturaCm;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        if (precio == null || precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        this.precio = precio;
    }
}