package Controller;

import DAO.JardineriaDAO;
import DAO.jardineriaMySQLDAO;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import model.OrdenJardineria;
import model.Poda;
import model.Riego;
import model.Solicitante;

public class Controller {
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txfDescripcion;
    @FXML private ComboBox<String> cmbSistema;
    @FXML private TextField txfNombre;
    @FXML private TextField txfCorreo;
    @FXML private TextField txfCodigo;
    @FXML private TextField txfPlantas;
    @FXML private ComboBox<String> cmbAltura;
    @FXML private ComboBox<String> cmbSector;

    @FXML private Button btnAgregar;
    @FXML private Button btnEliminar;
    @FXML private Button btnLimpiar;

    @FXML private TableView<OrdenJardineria> idtabla;
    @FXML private TableColumn<OrdenJardineria, String> colCodigo;
    @FXML private TableColumn<OrdenJardineria, String> colTipo;
    @FXML private TableColumn<OrdenJardineria, String> colEntidad;
    @FXML private TableColumn<OrdenJardineria, String> colEstado;
    @FXML private TableColumn<OrdenJardineria, Double> colValor;

    @FXML private Label txtMensajes;

    private final JardineriaDAO dao = new jardineriaMySQLDAO();
    private ObservableList<OrdenJardineria> lista = FXCollections.observableArrayList();


    @FXML
    public void initialize() {

        cmbTipo.getItems().addAll("Poda", "Riego");
        cmbAltura.getItems().addAll("Baja", "Alta");
        cmbSistema.getItems().addAll("Aspersión", "Goteo");
        cmbSector.getItems().addAll("Exterior", "Interior");

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        colTipo.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue() instanceof Poda
                                ? "Poda"
                                : "Riego"
                )
        );

        colEntidad.setCellValueFactory(cellData -> {
            Solicitante solicitante = cellData.getValue().getSolicitante();
            if (solicitante != null) {
                return new SimpleStringProperty(solicitante.getNombre());
            }
            return new SimpleStringProperty("");
        });

        colValor.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().calcularValor())
        );

        idtabla.setItems(lista);
        cambiarTipo();
        cargarDatos();
    }

    private void cargarDatos() {
        try {
            lista.clear();
            lista.addAll(dao.listar());
            mostrar("Datos cargados correctamente.", false);
        } catch (Exception error) {
            mostrar("Error al cargar: " + error.getMessage(), true);
        }
    }

    private void mostrar(String mensaje, boolean error) {
        txtMensajes.setText(mensaje);
    }

    @FXML
    public void cambiarTipo() {
        boolean tipoPoda = "Poda".equals(cmbTipo.getValue());
        boolean tipoRiego = "Riego".equals(cmbTipo.getValue());

        txfPlantas.setDisable(!tipoPoda);
        cmbAltura.setDisable(!tipoPoda);
        cmbSistema.setDisable(!tipoRiego);
        cmbSector.setDisable(!tipoRiego);
    }

    private OrdenJardineria leerFormulario() {
        String tipo = cmbTipo.getValue();
        String descripcion = txfDescripcion.getText().trim();
        String codigoSolicitante = txfCodigo.getText().trim();
        String nombre = txfNombre.getText().trim();
        String correo = txfCorreo.getText().trim();
        if (tipo == null) {throw new IllegalArgumentException(
                    "Seleccione un tipo.");
        }
        if (descripcion.isEmpty()) {throw new IllegalArgumentException(
                    "Ingrese una descripción.");
        }
        if (codigoSolicitante.isEmpty()) {throw new IllegalArgumentException(
                    "Ingrese el código del solicitante.");
        }
        if (nombre.isEmpty()) {throw new IllegalArgumentException(
                    "Ingrese el nombre del solicitante.");
        }
        if (correo.isEmpty()) {throw new IllegalArgumentException(
                    "Ingrese el correo del solicitante.");
        }
        Solicitante solicitante = new Solicitante(codigoSolicitante, nombre, correo);
        String codigoOrden = generarCodigoOrden();
        int cantidadDeVisitas = 1;
        String estado = "Pendiente";
        if ("Poda".equals(tipo)) {
            String plantasTexto = txfPlantas.getText().trim();
            String altura = cmbAltura.getValue();
            if (plantasTexto.isEmpty()) {
                throw new IllegalArgumentException("Ingrese la cantidad de plantas.");
            }
            if (altura == null) {
                throw new IllegalArgumentException("Seleccione la altura.");
            }
            int plantas;
            try {plantas = Integer.parseInt(plantasTexto);
            } catch (NumberFormatException error) {throw new IllegalArgumentException
                    ("La cantidad de plantas debe ser un número entero.");
            }
            if (plantas <= 0) {throw new IllegalArgumentException
                    ("La cantidad de plantas debe ser mayor que 0.");
            }
            return new Poda(
                    codigoOrden,
                    descripcion,
                    cantidadDeVisitas,
                    estado,
                    plantas,
                    altura,
                    solicitante
            );
        }
        if ("Riego".equals(tipo)) {
            String sistema = cmbSistema.getValue();
            String sector = cmbSector.getValue();
            if (sistema == null) {throw new IllegalArgumentException
                    ("Seleccione el sistema de riego.");
            }
            if (sector == null) {throw new IllegalArgumentException
                    ("Seleccione el sector.");
            }
            return new Riego(
                    codigoOrden,
                    descripcion,
                    cantidadDeVisitas,
                    estado,
                    sistema,
                    sector,
                    solicitante
            );
        }
        throw new IllegalArgumentException("Tipo de orden no válido.");
    }

    private String generarCodigoOrden() {
        int mayor = 0;
        for (OrdenJardineria orden : dao.listar()) {
            int numero = Integer.parseInt(orden.getCodigo().substring(4));
            if (numero > mayor) {
                mayor = numero;
            }
        }
        if (mayor == 9999) {
            throw new IllegalStateException("Se agotaron los códigos de órdenes.");
        }
        return String.format("JAR-%04d", mayor + 1);
    }

    @FXML
    public void agregar() {
        try {OrdenJardineria nueva = leerFormulario();
            dao.guardar(nueva);
            lista.clear();
            lista.addAll(dao.listar());
            limpiar();
            mostrar("Registrado correctamente.",false);
        } catch (IllegalArgumentException error) {
            mostrar(error.getMessage(), true);
        } catch (Exception error) {
            mostrar("Error al guardar: " + error.getMessage(), true);
        }
    }

    private void actualizarTabla() {
        try {
            lista.clear();
            lista.addAll(dao.listar());
        } catch (Exception error) {
            mostrar("Error al actualizar: " + error.getMessage(), true
            );
        }
    }

    @FXML
    public void eliminar() {
        OrdenJardineria elegido = idtabla.getSelectionModel().getSelectedItem();
        if (elegido == null) {
            mostrar("Seleccione un elemento.", true);
            return;
        }
        try {
            dao.eliminar(elegido.getCodigo());
            actualizarTabla();
            mostrar("Eliminado correctamente.", false);
        } catch (IllegalArgumentException error) {
            mostrar(error.getMessage(), true);
        } catch (Exception error) {
            mostrar("Error al eliminar: " + error.getMessage(), true);
        }
    }

    public void limpiar() {
        txfCodigo.clear();
        txfNombre.clear();
        txfCorreo.clear();
        txfDescripcion.clear();
        txfPlantas.clear();
        cmbAltura.setValue(null);
        cmbSistema.setValue(null);
        cmbSector.setValue(null);
        cmbTipo.getSelectionModel().selectFirst();
        cambiarTipo();

    }
}