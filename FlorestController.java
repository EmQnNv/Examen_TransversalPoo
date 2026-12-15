package com.duoc.floristeriayvivero.Controller;

import com.duoc.floristeriayvivero.Dao.PlantaDaoException;
import com.duoc.floristeriayvivero.Model.Arbusto;
import com.duoc.floristeriayvivero.Model.Flor;
import com.duoc.floristeriayvivero.Model.Planta;
import com.duoc.floristeriayvivero.Model.PlantaFrutal;
import com.duoc.floristeriayvivero.Repository.Repository;
import com.duoc.floristeriayvivero.Repository.RepositoryImpl;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;
import java.util.Optional;

import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import java.text.NumberFormat;
import java.util.Locale;

public class FlorestController {

    private static final String ESTILO_ERROR =
            "-fx-border-color: #d32f2f; -fx-border-width: 1.5; -fx-border-radius: 4; -fx-background-color: #fff5f5;";

    private Planta plantaSeleccionada = null;
    private final Repository repo;

    public FlorestController() {
        this.repo = new RepositoryImpl();
    }

    @FXML private ComboBox<String> cmbCategoria;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtAlturaCm;
    @FXML private TextField txtPrecio;
    @FXML private CheckBox chkTieneMaceta;

    @FXML private ComboBox<String> cmbTipoFlor;
    @FXML private CheckBox chkEsPerfumada;

    @FXML private ComboBox<String> cmbTipoArbusto;
    @FXML private CheckBox chkTieneEspinas;

    // Controles de PlantaFrutal
    @FXML private ComboBox<String> cmbTipoFruta;
    @FXML private TextField txtMesesCosecha;
    @FXML private TextField txtDiametroTronco;
    @FXML private CheckBox chkEnProduccion;

    @FXML private Label lblModo;
    @FXML private Label lblMensajeError;
    @FXML private Button btnCrear;
    @FXML private Button btnActualizar;
    @FXML private Button btnEliminar;
    @FXML private Button btnLimpiar;
    @FXML private Button btnBuscarPorId;

    @FXML private TableView<Planta> tablePlantas;
    @FXML private TableColumn<Planta, Long> colId;
    @FXML private TableColumn<Planta, String> colCategoria;
    @FXML private TableColumn<Planta, String> colDescripcion;
    @FXML private TableColumn<Planta, Double> colAlturaCm;
    @FXML private TableColumn<Planta, String> colPorte;
    @FXML private TableColumn<Planta, Double> colPrecio;
    @FXML private TableColumn<Planta, String> colTieneMaceta;
    @FXML private TableColumn<Planta, String> colDetalle;

    private final ObservableList<Planta> listaMaestraPlantas = FXCollections.observableArrayList();
    private FilteredList<Planta> listaFiltrada;

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbFiltroCategoria;
    @FXML private Label lblResumenInventario;


    @FXML
    public void initialize() {
        configurarFormulario();
        configurarColumnas();
        configurarFiltros();
        cargarPlantas();

        tablePlantas.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionada) -> {
            if (seleccionada != null) {
                cargarPlantaEnFormulario(seleccionada);
            }
        });
    }



    private void configurarFormulario() {
        cmbCategoria.setItems(FXCollections.observableArrayList("Flor", "Arbusto", "Planta Frutal"));
        cmbTipoFlor.setItems(FXCollections.observableArrayList(Flor.TIPOS_FLOR_VALIDOS));
        cmbTipoArbusto.setItems(FXCollections.observableArrayList(Arbusto.TIPOS_ARBUSTO_VALIDOS));
        cmbTipoFruta.setItems(FXCollections.observableArrayList(PlantaFrutal.TIPOS_FRUTA_VALIDOS));

        cmbCategoria.valueProperty().addListener((obs, anterior, actual) -> {
            limpiarEstilosError();
            boolean esFlor = "Flor".equals(actual);
            boolean esArbusto = "Arbusto".equals(actual);
            boolean esFrutal = "Planta Frutal".equals(actual);

            cmbTipoFlor.setDisable(!esFlor);
            chkEsPerfumada.setDisable(!esFlor);
            if (!esFlor) {
                cmbTipoFlor.getSelectionModel().clearSelection();
                chkEsPerfumada.setSelected(false);
            }

            cmbTipoArbusto.setDisable(!esArbusto);
            chkTieneEspinas.setDisable(!esArbusto);
            if (!esArbusto) {
                cmbTipoArbusto.getSelectionModel().clearSelection();
                chkTieneEspinas.setSelected(false);
            }

            cmbTipoFruta.setDisable(!esFrutal);
            txtMesesCosecha.setDisable(!esFrutal);
            txtDiametroTronco.setDisable(!esFrutal);
            chkEnProduccion.setDisable(!esFrutal);
            if (!esFrutal) {
                cmbTipoFruta.getSelectionModel().clearSelection();
                txtMesesCosecha.clear();
                txtDiametroTronco.clear();
                chkEnProduccion.setSelected(false);
            }
        });

        cmbCategoria.getSelectionModel().selectFirst();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colAlturaCm.setCellValueFactory(new PropertyValueFactory<>("alturaCm"));
        colPorte.setCellValueFactory(new PropertyValueFactory<>("porte"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        colCategoria.setCellValueFactory(cellData -> {
            Planta p = cellData.getValue();
            if (p instanceof Flor) return new SimpleStringProperty("Flor");
            if (p instanceof Arbusto) return new SimpleStringProperty("Arbusto");
            if (p instanceof PlantaFrutal) return new SimpleStringProperty("Planta Frutal");
            return new SimpleStringProperty("");
        });

        colTieneMaceta.setCellValueFactory(cellData ->
                new SimpleStringProperty(Boolean.TRUE.equals(cellData.getValue().getTieneMaceta()) ? "Sí" : "No"));

        colDetalle.setCellValueFactory(cellData -> {
            Planta p = cellData.getValue();
            if (p instanceof Flor f) {
                return new SimpleStringProperty(f.getTipoFlor() + (f.getEsPerfumada() ? " (Perfumada)" : " (Sin aroma)"));
            } else if (p instanceof Arbusto a) {
                return new SimpleStringProperty(a.getTipoArbusto() + (a.getTieneEspinas() ? " (Con espinas)" : " (Sin espinas)"));
            } else if (p instanceof PlantaFrutal pf) {
                return new SimpleStringProperty(pf.getTipoFruta()
                        + " · Cosecha: " + pf.getMesesParaCosecha() + "m"
                        + " · Tronco: " + pf.getDiametroTroncoCm() + "cm"
                        + (pf.getEstaEnProduccion() ? " · En producción" : " · Juvenil"));
            }
            return new SimpleStringProperty("");
        });
    }

    private void cargarPlantaEnFormulario(Planta planta) {
        limpiarEstilosError();
        this.plantaSeleccionada = planta;
        txtDescripcion.setText(planta.getDescripcion());
        txtAlturaCm.setText(String.valueOf(planta.getAlturaCm()));
        txtPrecio.setText(String.valueOf(planta.getPrecio()));
        chkTieneMaceta.setSelected(Boolean.TRUE.equals(planta.getTieneMaceta()));

        if (planta instanceof Flor f) {
            cmbCategoria.setValue("Flor");
            cmbTipoFlor.setValue(f.getTipoFlor());
            chkEsPerfumada.setSelected(Boolean.TRUE.equals(f.getEsPerfumada()));
        } else if (planta instanceof Arbusto a) {
            cmbCategoria.setValue("Arbusto");
            cmbTipoArbusto.setValue(a.getTipoArbusto());
            chkTieneEspinas.setSelected(Boolean.TRUE.equals(a.getTieneEspinas()));
        } else if (planta instanceof PlantaFrutal pf) {
            cmbCategoria.setValue("Planta Frutal");
            cmbTipoFruta.setValue(pf.getTipoFruta());
            txtMesesCosecha.setText(String.valueOf(pf.getMesesParaCosecha()));
            txtDiametroTronco.setText(String.valueOf(pf.getDiametroTroncoCm()));
            chkEnProduccion.setSelected(Boolean.TRUE.equals(pf.getEstaEnProduccion()));
        }

        cmbCategoria.setDisable(true);
        lblModo.setText("Modo: Editando ID #" + planta.getId());
        btnCrear.setDisable(true);
        btnActualizar.setDisable(false);
        btnBuscarPorId.setDisable(false);
        btnEliminar.setDisable(false);
    }

    @FXML
    public void crearPlanta(ActionEvent event) {
        String errores = validarFormulario();
        if (!errores.isEmpty()) {
            mostrarErrorValidacion(errores);
            return;
        }

        try {
            Planta nueva = construirPlanta(null);
            repo.crearPlanta(nueva);
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Planta registrada correctamente.");
            limpiarFormulario();
            cargarPlantas();
        } catch (IllegalArgumentException | PlantaDaoException e) {
            mostrarErrorValidacion(e.getMessage());
        }
    }

    @FXML
    public void actualizarPlanta(ActionEvent event) {
        if (plantaSeleccionada == null) return;

        String errores = validarFormulario();
        if (!errores.isEmpty()) {
            mostrarErrorValidacion(errores);
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar actualización");
        confirm.setHeaderText("¿Actualizar la planta ID #" + plantaSeleccionada.getId() + "?");
        confirm.setContentText("Se sobrescribirán los datos en Oracle.");

        Optional<ButtonType> resp = confirm.showAndWait();
        if (resp.isPresent() && resp.get() == ButtonType.OK) {
            try {
                Long id = plantaSeleccionada.getId();
                Planta actualizada = construirPlanta(id);
                repo.actualizarPlanta(id, actualizada);
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Planta actualizada correctamente.");
                limpiarFormulario();
                cargarPlantas();
            } catch (IllegalArgumentException | PlantaDaoException e) {
                mostrarErrorValidacion(e.getMessage());
            }
        }
    }

    @FXML
    public void eliminarPlanta(ActionEvent event) {
        if (plantaSeleccionada == null) return;

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText("¿Eliminar '" + plantaSeleccionada.getDescripcion() + "'?");
        confirm.setContentText("Esta acción no se puede deshacer.");

        Optional<ButtonType> resp = confirm.showAndWait();
        if (resp.isPresent() && resp.get() == ButtonType.OK) {
            try {
                repo.eliminarPlantaPorId(plantaSeleccionada.getId());
                limpiarFormulario();
                cargarPlantas();
            } catch (PlantaDaoException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    @FXML
    public void limpiarFormulario() {
        limpiarEstilosError();
        plantaSeleccionada = null;
        txtDescripcion.clear();
        txtAlturaCm.clear();
        txtPrecio.clear();
        chkTieneMaceta.setSelected(false);

        cmbCategoria.setDisable(false);
        cmbCategoria.getSelectionModel().selectFirst();
        cmbTipoFlor.getSelectionModel().clearSelection();
        chkEsPerfumada.setSelected(false);
        cmbTipoArbusto.getSelectionModel().clearSelection();
        chkTieneEspinas.setSelected(false);
        cmbTipoFruta.getSelectionModel().clearSelection();
        txtMesesCosecha.clear();
        txtDiametroTronco.clear();
        chkEnProduccion.setSelected(false);

        tablePlantas.getSelectionModel().clearSelection();
        lblModo.setText("Modo: Nueva Planta");
        btnCrear.setDisable(false);
        btnActualizar.setDisable(true);
        btnBuscarPorId.setDisable(true);
        btnEliminar.setDisable(true);
    }

    private Planta construirPlanta(Long id) {
        String categoria = cmbCategoria.getValue();
        String descripcion = txtDescripcion.getText().trim();
        double altura = Double.parseDouble(txtAlturaCm.getText().trim());
        double precio = Double.parseDouble(txtPrecio.getText().trim());
        boolean maceta = chkTieneMaceta.isSelected();

        if ("Flor".equals(categoria)) {
            return new Flor(id, maceta, descripcion, altura, precio,
                    chkEsPerfumada.isSelected(), cmbTipoFlor.getValue());
        } else if ("Arbusto".equals(categoria)) {
            return new Arbusto(id, maceta, descripcion, altura, precio,
                    chkTieneEspinas.isSelected(), cmbTipoArbusto.getValue());
        } else {
            int meses = Integer.parseInt(txtMesesCosecha.getText().trim());
            double diametroTronco = Double.parseDouble(txtDiametroTronco.getText().trim());
            return new PlantaFrutal(id, maceta, descripcion, altura, precio,
                    cmbTipoFruta.getValue(), chkEnProduccion.isSelected(), meses, diametroTronco);
        }
    }

    private void cargarPlantas() {
        try {
            List<Planta> lista = repo.obtenerPlantas();
            listaMaestraPlantas.setAll(lista);
            actualizarResumenInventario();
        } catch (PlantaDaoException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Base de datos",
                    "No se pudieron cargar las plantas aún:\n" + e.getMessage());
        }
    }

    private String validarFormulario() {
        limpiarEstilosError();
        StringBuilder sb = new StringBuilder();
        String categoria = cmbCategoria.getValue();

        if (categoria == null) {
            marcarError(cmbCategoria);
            sb.append("- Seleccione una categoría.\n");
        }
        if (txtDescripcion.getText().trim().isEmpty()) {
            marcarError(txtDescripcion);
            sb.append("- La descripción es obligatoria.\n");
        }
        try {
            if (Double.parseDouble(txtAlturaCm.getText().trim()) <= 0) {
                marcarError(txtAlturaCm);
                sb.append("- La altura debe ser mayor a 0.\n");
            }
        } catch (NumberFormatException e) {
            marcarError(txtAlturaCm);
            sb.append("- La altura debe ser un número válido.\n");
        }
        try {
            if (Double.parseDouble(txtPrecio.getText().trim()) <= 0) {
                marcarError(txtPrecio);
                sb.append("- El precio debe ser mayor a 0.\n");
            }
        } catch (NumberFormatException e) {
            marcarError(txtPrecio);
            sb.append("- El precio debe ser un número válido.\n");
        }

        if ("Flor".equals(categoria) &&
                (cmbTipoFlor.getValue() == null || !Flor.TIPOS_FLOR_VALIDOS.contains(cmbTipoFlor.getValue()))) {
            marcarError(cmbTipoFlor);
            sb.append("- Seleccione un tipo de flor válido.\n");
        } else if ("Arbusto".equals(categoria) &&
                (cmbTipoArbusto.getValue() == null || !Arbusto.TIPOS_ARBUSTO_VALIDOS.contains(cmbTipoArbusto.getValue()))) {
            marcarError(cmbTipoArbusto);
            sb.append("- Seleccione un tipo de arbusto válido.\n");
        } else if ("Planta Frutal".equals(categoria)) {
            if (cmbTipoFruta.getValue() == null || !PlantaFrutal.TIPOS_FRUTA_VALIDOS.contains(cmbTipoFruta.getValue())) {
                marcarError(cmbTipoFruta);
                sb.append("- Seleccione un tipo de fruta válido.\n");
            }
            try {
                int meses = Integer.parseInt(txtMesesCosecha.getText().trim());
                if (meses < 1 || meses > 60) {
                    marcarError(txtMesesCosecha);
                    sb.append("- Los meses para cosecha deben ser un entero entre 1 y 60.\n");
                }
            } catch (NumberFormatException e) {
                marcarError(txtMesesCosecha);
                sb.append("- Los meses para cosecha deben ser un número entero.\n");
            }
            try {
                double diametro = Double.parseDouble(txtDiametroTronco.getText().trim());
                if (diametro <= 0 || diametro > 150.0) {
                    marcarError(txtDiametroTronco);
                    sb.append("- El diámetro del tronco debe ser mayor a 0 y hasta 150 cm.\n");
                }
            } catch (NumberFormatException e) {
                marcarError(txtDiametroTronco);
                sb.append("- El diámetro del tronco debe ser un número decimal válido.\n");
            }
        }
        return sb.toString();
    }

    private void marcarError(Control control) {
        control.setStyle(ESTILO_ERROR);
    }

    private void limpiarEstilosError() {
        List<Control> controles = List.of(
                cmbCategoria, txtDescripcion, txtAlturaCm, txtPrecio,
                cmbTipoFlor, cmbTipoArbusto, cmbTipoFruta, txtMesesCosecha, txtDiametroTronco
        );
        for (Control c : controles) {
            c.setStyle("");
        }
        lblMensajeError.setText("");
        lblMensajeError.setVisible(false);
        lblMensajeError.setManaged(false);
    }

    private void mostrarErrorValidacion(String mensaje) {
        lblMensajeError.setText("Corrija los siguientes campos:\n" + mensaje.trim());
        lblMensajeError.setVisible(true);
        lblMensajeError.setManaged(true);
        mostrarAlerta(Alert.AlertType.WARNING, "Validación", mensaje);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    @FXML
    public void consultarPlantaPorId(ActionEvent event) {
        if (plantaSeleccionada == null || plantaSeleccionada.getId() == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección",
                    "Seleccione una fila de la tabla para consultar su ID en Oracle.");
            return;
        }

        try {
            Long idBuscado = plantaSeleccionada.getId();
            // Flujo completo: Controller -> Repository -> DAO -> Oracle DB
            Planta p = repo.obtenerPlantaPorId(idBuscado);

            if (p == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Registro no encontrado",
                        "La planta con ID #" + idBuscado + " ya no existe en Oracle DB.");
                cargarPlantas();
                limpiarFormulario();
                return;
            }

            StringBuilder ficha = new StringBuilder();
            ficha.append("ID en Oracle: #").append(p.getId()).append("\n");
            ficha.append("Descripción: ").append(p.getDescripcion()).append("\n");
            ficha.append("Altura: ").append(p.getAlturaCm()).append(" cm (Porte: ").append(p.getPorte()).append(")\n");
            ficha.append("Precio: $").append(p.getPrecio()).append("\n");
            ficha.append("Incluye Maceta: ").append(Boolean.TRUE.equals(p.getTieneMaceta()) ? "Sí" : "No").append("\n\n");

            if (p instanceof Flor f) {
                ficha.append("Categoría: Flor\n");
                ficha.append("Tipo de Flor: ").append(f.getTipoFlor()).append("\n");
                ficha.append("Es Perfumada: ").append(Boolean.TRUE.equals(f.getEsPerfumada()) ? "Sí" : "No");
            } else if (p instanceof Arbusto a) {
                ficha.append("Categoría: Arbusto\n");
                ficha.append("Tipo de Arbusto: ").append(a.getTipoArbusto()).append("\n");
                ficha.append("Tiene Espinas: ").append(Boolean.TRUE.equals(a.getTieneEspinas()) ? "Sí" : "No");
            } else if (p instanceof PlantaFrutal pf) {
                ficha.append("Categoría: Planta Frutal\n");
                ficha.append("Tipo de Fruta: ").append(pf.getTipoFruta()).append("\n");
                ficha.append("Meses para Cosecha: ").append(pf.getMesesParaCosecha()).append(" meses\n");
                ficha.append("Diámetro del Tronco: ").append(pf.getDiametroTroncoCm()).append(" cm\n");
                ficha.append("Está en Producción: ").append(Boolean.TRUE.equals(pf.getEstaEnProduccion()) ? "Sí" : "No");
            }

            Alert info = new Alert(Alert.AlertType.INFORMATION);
            info.setTitle("Consulta por ID — Oracle DB");
            info.setHeaderText("Ficha recuperada desde Oracle (ID #" + p.getId() + ")");
            info.setContentText(ficha.toString());
            info.showAndWait();

        } catch (PlantaDaoException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de consulta en Oracle", e.getMessage());
        }
    }
    private void configurarFiltros() {
        cmbFiltroCategoria.setItems(FXCollections.observableArrayList(
                "Todas", "Flor", "Arbusto", "Planta Frutal"
        ));
        cmbFiltroCategoria.getSelectionModel().selectFirst();

        listaFiltrada = new FilteredList<>(listaMaestraPlantas, p -> true);

        SortedList<Planta> listaOrdenada = new SortedList<>(listaFiltrada);
        listaOrdenada.comparatorProperty().bind(tablePlantas.comparatorProperty());
        tablePlantas.setItems(listaOrdenada);

        txtBuscar.textProperty().addListener((obs, anterior, nuevoTexto) -> aplicarFiltros());
        cmbFiltroCategoria.valueProperty().addListener((obs, anterior, nuevaCat) -> aplicarFiltros());
    }

    private void aplicarFiltros() {
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();
        String categoriaFiltro = cmbFiltroCategoria.getValue();

        listaFiltrada.setPredicate(planta -> {
            boolean coincideCategoria = true;
            if (categoriaFiltro != null && !"Todas".equals(categoriaFiltro)) {
                if ("Flor".equals(categoriaFiltro)) {
                    coincideCategoria = planta instanceof Flor;
                } else if ("Arbusto".equals(categoriaFiltro)) {
                    coincideCategoria = planta instanceof Arbusto;
                } else if ("Planta Frutal".equals(categoriaFiltro)) {
                    coincideCategoria = planta instanceof PlantaFrutal;
                }
            }

            if (!coincideCategoria) {
                return false;
            }

            if (texto.isEmpty()) {
                return true;
            }

            String idStr = planta.getId() != null ? String.valueOf(planta.getId()) : "";
            String desc = planta.getDescripcion() != null ? planta.getDescripcion().toLowerCase() : "";
            String porte = planta.getPorte() != null ? planta.getPorte().toLowerCase() : "";
            String extra = "";

            if (planta instanceof Flor f) {
                extra = f.getTipoFlor().toLowerCase();
            } else if (planta instanceof Arbusto a) {
                extra = a.getTipoArbusto().toLowerCase();
            } else if (planta instanceof PlantaFrutal pf) {
                extra = pf.getTipoFruta().toLowerCase();
            }

            return idStr.contains(texto)
                    || desc.contains(texto)
                    || porte.contains(texto)
                    || extra.contains(texto);
        });

        actualizarResumenInventario();
    }

    @FXML
    public void limpiarFiltros(ActionEvent event) {
        txtBuscar.clear();
        cmbFiltroCategoria.getSelectionModel().selectFirst();
    }

    private void actualizarResumenInventario() {
        int cantidad = listaFiltrada != null ? listaFiltrada.size() : 0;
        double total = 0.0;
        if (listaFiltrada != null) {
            for (Planta p : listaFiltrada) {
                if (p.getPrecio() != null) {
                    total += p.getPrecio();
                }
            }
        }
        NumberFormat formatoClp = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"));
        lblResumenInventario.setText("Mostrando " + cantidad + " planta(s) · Valor total filtrado: " + formatoClp.format(total));
    }
}