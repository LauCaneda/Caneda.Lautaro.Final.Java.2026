package com.utn.caneda.lautaro.finaljava.interfaz;

import com.utn.caneda.lautaro.finaljava.Config.Rutas;
import com.utn.caneda.lautaro.finaljava.Excepciones.CombustibleIncorrectoException;
import com.utn.caneda.lautaro.finaljava.Excepciones.PatenteDuplicadaException;
import com.utn.caneda.lautaro.finaljava.Excepciones.VehiculoNoEncontradoException;
import com.utn.caneda.lautaro.finaljava.Gestion.Criterios;
import com.utn.caneda.lautaro.finaljava.Gestion.Gestor;
import com.utn.caneda.lautaro.finaljava.Modelo.Auto;
import com.utn.caneda.lautaro.finaljava.Modelo.Camion;
import com.utn.caneda.lautaro.finaljava.Modelo.Moto;
import com.utn.caneda.lautaro.finaljava.Modelo.TipoCombustible;
import com.utn.caneda.lautaro.finaljava.Modelo.Vehiculo;
import com.utn.caneda.lautaro.finaljava.Persistencia.ExportadorTxt;
import com.utn.caneda.lautaro.finaljava.Persistencia.PersistenciaCsv;
import com.utn.caneda.lautaro.finaljava.Persistencia.PersistenciaDat;
import com.utn.caneda.lautaro.finaljava.Persistencia.PersistenciaJson;
import java.io.IOException;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


// Pantalla principal. No tiene lógica propia: lee lo que escribe el usuario,
// llama al Gestor y muestra el resultado en la tabla.

public class VentanaPrincipal {

    private final Gestor<Vehiculo> gestor;
    private TableView<Vehiculo> tabla;
    private String patenteSeleccionada;

    // Barra superior
    private TextField txtBuscar;
    private ComboBox<String> cmbOrdenar;
    private ComboBox<String> cmbFiltro;

    // Formulario: datos que tienen todos los vehículos
    private ComboBox<String> cmbTipo;
    private TextField txtPatente;
    private Label lblCombustible;
    private Label lblRuedas;
    private ComboBox<TipoCombustible> cmbTipoCombustible;

    // Formulario: datos propios de cada tipo
    private GridPane panelAuto;
    private TextField txtPuertas;
    private CheckBox chkAire;
    private GridPane panelMoto;
    private TextField txtCilindrada;
    private CheckBox chkSidecar;
    private GridPane panelCamion;
    private TextField txtCapacidad;
    private CheckBox chkAcoplado;

    // Botones del CRUD
    private Button btnAgregar;
    private Button btnActualizar;
    private Button btnEliminar;
    private Button btnCancelar;

    // Barra de acciones (abajo)
    private HBox filaSeleccionado;
    private ComboBox<TipoCombustible> cmbCargarCombustible;
    private ComboBox<String> cmbFormato;

    public VentanaPrincipal(Gestor<Vehiculo> gestor) {
        this.gestor = gestor;
    }

    // Arma todo el layout de la ventana y lo devuelve para ponerlo en la escena
    public BorderPane crearRaiz() {
        tabla = crearTabla();
        VBox formulario = crearFormulario();
        HBox barraSuperior = crearBarraSuperior();
        VBox barraAcciones = crearBarraAcciones();
        configurarSeleccion();
        refrescarTabla();

        Label titulo = new Label("Gestión de vehículos");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        VBox parteSuperior = new VBox(10, titulo, barraSuperior);

        BorderPane raiz = new BorderPane();
        raiz.setTop(parteSuperior);
        raiz.setCenter(tabla);
        raiz.setRight(formulario);
        raiz.setBottom(barraAcciones);
        raiz.setPadding(new Insets(10));
        BorderPane.setMargin(parteSuperior, new Insets(0, 0, 8, 0));
        BorderPane.setMargin(formulario, new Insets(0, 0, 0, 10));
        BorderPane.setMargin(barraAcciones, new Insets(8, 0, 0, 0));
        return raiz;
    }

    // ------------------------------------------------------------------
    // Armado de los componentes
    // ------------------------------------------------------------------

    // Formulario de la derecha: datos del vehículo y botones del CRUD
    private VBox crearFormulario() {
        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("Auto", "Moto", "Camion");
        cmbTipo.setValue("Auto");
        cmbTipo.setOnAction(e -> mostrarCamposDe(cmbTipo.getValue()));

        txtPatente = new TextField();
        txtPatente.setPromptText("Ej: AA123BB");

        // El combustible y las ruedas solo se muestran: cambian con los botones de acción
        lblCombustible = new Label("100 %");
        lblRuedas = new Label("100 %");

        cmbTipoCombustible = new ComboBox<>();
        cmbTipoCombustible.getItems().addAll(TipoCombustible.values());
        cmbTipoCombustible.setValue(TipoCombustible.NAFTA);

        // Datos que tienen TODOS los vehículos
        GridPane comunes = new GridPane();
        comunes.setHgap(8);
        comunes.setVgap(8);
        comunes.addRow(0, new Label("Tipo:"), cmbTipo);
        comunes.addRow(1, new Label("Patente:"), txtPatente);
        comunes.addRow(2, new Label("Combustible:"), lblCombustible);
        comunes.addRow(3, new Label("Ruedas:"), lblRuedas);
        comunes.addRow(4, new Label("Tipo de combustible:"), cmbTipoCombustible);

        // Datos propios de cada tipo: tres paneles, se muestra uno solo
        txtPuertas = new TextField("4");
        chkAire = new CheckBox("Aire acondicionado");
        chkAire.setSelected(true);
        panelAuto = new GridPane();
        panelAuto.setHgap(8);
        panelAuto.setVgap(8);
        panelAuto.addRow(0, new Label("Puertas:"), txtPuertas);
        panelAuto.add(chkAire, 0, 1, 2, 1);

        txtCilindrada = new TextField("150");
        chkSidecar = new CheckBox("Con sidecar");
        panelMoto = new GridPane();
        panelMoto.setHgap(8);
        panelMoto.setVgap(8);
        panelMoto.addRow(0, new Label("Cilindrada:"), txtCilindrada);
        panelMoto.add(chkSidecar, 0, 1, 2, 1);

        txtCapacidad = new TextField("10000");
        chkAcoplado = new CheckBox("Con acoplado");
        panelCamion = new GridPane();
        panelCamion.setHgap(8);
        panelCamion.setVgap(8);
        panelCamion.addRow(0, new Label("Capacidad de carga:"), txtCapacidad);
        panelCamion.add(chkAcoplado, 0, 1, 2, 1);

        // Botones del CRUD
        btnAgregar = new Button("Agregar");
        btnAgregar.setOnAction(e -> agregarVehiculo());
        btnActualizar = new Button("Actualizar");
        btnActualizar.setOnAction(e -> actualizarVehiculo());
        btnEliminar = new Button("Eliminar");
        btnEliminar.setOnAction(e -> eliminarVehiculo());
        btnCancelar = new Button("Cancelar selección");
        btnCancelar.setOnAction(e -> {
            tabla.getSelectionModel().clearSelection();
            limpiarFormulario();
        });
        mostrar(btnActualizar, false);
        mostrar(btnEliminar, false);
        mostrar(btnCancelar, false);

        Label tituloForm = new Label("Modificar Tabla");
        tituloForm.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");

        VBox form = new VBox(12);
        form.setPrefWidth(300);
        form.getChildren().addAll(tituloForm, comunes, panelAuto, panelMoto,
                panelCamion, btnAgregar, btnActualizar, btnEliminar, btnCancelar);

        mostrarCamposDe("Auto");
        return form;
    }

    // Barra de arriba: buscar por patente, ordenar y filtrar
    private HBox crearBarraSuperior() {
        txtBuscar = new TextField();
        txtBuscar.setPromptText("Ingresar patente");
        Button btnBuscar = new Button("Buscar");
        btnBuscar.setOnAction(e -> buscarVehiculo());

        cmbOrdenar = new ComboBox<>();
        cmbOrdenar.getItems().addAll("Patente", "Combustible", "Estado de ruedas", "Tipo de combustible");
        cmbOrdenar.setPromptText("Ordenar por");
        cmbOrdenar.setOnAction(e -> ordenarVehiculos());

        cmbFiltro = new ComboBox<>();
        cmbFiltro.getItems().add("Todos");
        cmbFiltro.setPromptText("Filtrar");
        for (TipoCombustible t : TipoCombustible.values()) {
            cmbFiltro.getItems().add(t.name());
        }
        cmbFiltro.setOnAction(e -> aplicarFiltro());

        HBox barra = new HBox(10);
        barra.getChildren().addAll(txtBuscar, btnBuscar, cmbOrdenar, cmbFiltro);
        return barra;
    }

    // Barra de abajo: tres filas, el vehículo seleccionado, toda la lista y los archivos
    private VBox crearBarraAcciones() {
        // Fila 1: el vehículo seleccionado (usa sus métodos directamente)
        Label lblSeleccionado = new Label("Vehículo seleccionado:");
        lblSeleccionado.setMinWidth(150);

        Button btnConducir = new Button("Conducir");
        btnConducir.setOnAction(e -> conducirSeleccionado());

        Button btnCambiarRuedas = new Button("Cambiar ruedas");
        btnCambiarRuedas.setOnAction(e -> cambiarRuedasSeleccionado());

        cmbCargarCombustible = new ComboBox<>();
        cmbCargarCombustible.getItems().addAll(TipoCombustible.values());
        cmbCargarCombustible.setPromptText("Combustible a cargar");

        Button btnCargarCombustible = new Button("Cargar combustible");
        btnCargarCombustible.setOnAction(e -> cargarCombustibleSeleccionado());

        filaSeleccionado = new HBox(10);
        filaSeleccionado.setAlignment(Pos.CENTER_LEFT);
        filaSeleccionado.getChildren().addAll(lblSeleccionado, btnConducir,
                btnCambiarRuedas, cmbCargarCombustible, btnCargarCombustible);
        filaSeleccionado.setDisable(true);

        // Fila 2: toda la lista (usa gestor.aplicar con interfaces funcionales)
        Label lblTodos = new Label("Toda la lista:");
        lblTodos.setMinWidth(150);

        Button btnConducirTodos = new Button("Conducir a todos");
        btnConducirTodos.setOnAction(e -> conducirTodos());

        Button btnRuedasTodos = new Button("Cambiar ruedas a todos");
        btnRuedasTodos.setOnAction(e -> cambiarRuedasTodos());

        ComboBox<TipoCombustible> cmbCargarTodos = new ComboBox<>();
        cmbCargarTodos.getItems().addAll(TipoCombustible.values());
        cmbCargarTodos.setPromptText("Tipo de combustible");

        Button btnCargarTodos = new Button("Cargar a todos");
        btnCargarTodos.setOnAction(e -> {
            TipoCombustible tipo = cmbCargarTodos.getValue();
            if (tipo == null) {
                mostrarError("Combustible", "Elegí qué tipo de combustible cargar.");
                return;
            }
            cargarCombustibleTodos(tipo);
        });

        HBox filaTodos = new HBox(10);
        filaTodos.setAlignment(Pos.CENTER_LEFT);
        filaTodos.getChildren().addAll(lblTodos, btnConducirTodos,
                btnRuedasTodos, cmbCargarTodos, btnCargarTodos);

        // Fila 3: archivos. Guardar y Cargar usan el formato elegido; Exportar siempre genera el .txt
        Label lblArchivos = new Label("Archivos:");
        lblArchivos.setMinWidth(150);

        cmbFormato = new ComboBox<>();
        cmbFormato.getItems().addAll("DAT", "CSV", "JSON");
        cmbFormato.setValue("DAT");

        Button btnGuardar = new Button("Guardar");
        btnGuardar.setOnAction(e -> guardarArchivo());

        Button btnCargar = new Button("Cargar");
        btnCargar.setOnAction(e -> cargarArchivo());

        Button btnExportar = new Button("Exportar listado (.txt)");
        btnExportar.setOnAction(e -> exportarListado());

        HBox filaArchivos = new HBox(10);
        filaArchivos.setAlignment(Pos.CENTER_LEFT);
        filaArchivos.getChildren().addAll(lblArchivos, cmbFormato, btnGuardar, btnCargar,
                new Separator(Orientation.VERTICAL), btnExportar);

        return new VBox(8, filaSeleccionado, filaTodos, filaArchivos);
    }

    // Tabla del centro: una columna por dato, cada celda lee el dato del vehículo de su fila
    private TableView<Vehiculo> crearTabla() {
        TableView<Vehiculo> t = new TableView<>();

        TableColumn<Vehiculo, String> colTipo = new TableColumn<>("Vehículo");
        colTipo.setCellValueFactory(
                c -> new SimpleStringProperty(c.getValue().getClass().getSimpleName()));

        TableColumn<Vehiculo, String> colPatente = new TableColumn<>("Patente");
        colPatente.setCellValueFactory(
                c -> new SimpleStringProperty(c.getValue().getPatente()));

        TableColumn<Vehiculo, String> colCombustible = new TableColumn<>("Combustible (%)");
        colCombustible.setCellValueFactory(
                c -> new SimpleStringProperty(String.valueOf(c.getValue().getNivelCombustible())));

        TableColumn<Vehiculo, String> colRuedas = new TableColumn<>("Ruedas (%)");
        colRuedas.setCellValueFactory(
                c -> new SimpleStringProperty(String.valueOf(c.getValue().getEstadoRuedas())));

        TableColumn<Vehiculo, String> colTipoComb = new TableColumn<>("Tipo de combustible");
        colTipoComb.setCellValueFactory(
                c -> new SimpleStringProperty(c.getValue().getTipoCombustible().toString()));

        t.getColumns().addAll(colTipo, colPatente, colCombustible, colRuedas, colTipoComb);
        t.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // El orden se elige con el combo "Ordenar por", no haciendo clic en los encabezados
        for (TableColumn<Vehiculo, ?> columna : t.getColumns()) {
            columna.setSortable(false);
        }

        return t;
    }

    // Cuando cambia la fila seleccionada: carga el formulario y cambia los botones
    private void configurarSeleccion() {
        tabla.getSelectionModel().selectedItemProperty().addListener((observable, anterior, seleccionado) -> {
            if (seleccionado != null) {
                patenteSeleccionada = seleccionado.getPatente();
                cargarVehiculoEnFormulario(seleccionado);

                mostrar(btnAgregar, false);
                mostrar(btnActualizar, true);
                mostrar(btnEliminar, true);
                mostrar(btnCancelar, true);
                filaSeleccionado.setDisable(false);
            } else {
                patenteSeleccionada = null;

                mostrar(btnAgregar, true);
                mostrar(btnActualizar, false);
                mostrar(btnEliminar, false);
                mostrar(btnCancelar, false);
                filaSeleccionado.setDisable(true);
            }
        });
    }

    // ------------------------------------------------------------------
    // CRUD
    // ------------------------------------------------------------------

    // Lee el formulario, crea el vehículo según el tipo elegido y lo agrega al gestor
    private void agregarVehiculo() {
        try {
            // Un vehículo nuevo arranca con el tanque lleno y las ruedas nuevas
            Vehiculo nuevo = leerVehiculoDelFormulario(100, 100);
            gestor.agregar(nuevo);
            refrescarTabla();
            limpiarFormulario();
        } catch (PatenteDuplicadaException e) {
            mostrarError("Patente repetida", e.getMessage());
        } catch (NumberFormatException e) {
            mostrarError("Dato inválido",
                    "Revisá que las puertas, la cilindrada o la capacidad sean números.");
        } catch (IllegalArgumentException e) {
            mostrarError("Dato inválido", e.getMessage());
        }
    }

    // Reemplaza el vehículo seleccionado por uno con los datos del formulario
    private void actualizarVehiculo() {
        try {
            // El combustible y las ruedas no se editan: se conservan los que ya tenía
            Vehiculo actual = gestor.buscar(patenteSeleccionada);
            Vehiculo actualizado = leerVehiculoDelFormulario(
                    actual.getNivelCombustible(), actual.getEstadoRuedas());
            gestor.actualizar(patenteSeleccionada, actualizado);
            refrescarTabla();
            tabla.getSelectionModel().clearSelection();
            limpiarFormulario();
        } catch (PatenteDuplicadaException e) {
            mostrarError("Patente repetida", e.getMessage());
        } catch (VehiculoNoEncontradoException e) {
            mostrarError("Vehículo no encontrado", e.getMessage());
        } catch (NumberFormatException e) {
            mostrarError("Dato inválido",
                    "Revisá que las puertas, la cilindrada o la capacidad sean números.");
        } catch (IllegalArgumentException e) {
            mostrarError("Dato inválido", e.getMessage());
        }
    }

    // Pide confirmación y elimina el vehículo seleccionado
    private void eliminarVehiculo() {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Estás seguro de eliminar este vehículo?");
        confirmacion.setContentText("Patente: " + patenteSeleccionada);

        confirmacion.showAndWait().ifPresent(respuesta -> {
            if (respuesta == ButtonType.OK) {
                try {
                    gestor.eliminar(patenteSeleccionada);
                    refrescarTabla();
                    tabla.getSelectionModel().clearSelection();
                    limpiarFormulario();
                } catch (VehiculoNoEncontradoException e) {
                    mostrarError("Error", e.getMessage());
                }
            }
        });
    }

    // Busca por patente y deja el vehículo seleccionado en la tabla
    private void buscarVehiculo() {
        String patente = txtBuscar.getText().trim();

        if (patente.isEmpty()) {
            mostrarError("Búsqueda", "Ingresá una patente.");
            return;
        }

        try {
            Vehiculo encontrado = gestor.buscar(patente);
            cmbFiltro.setValue("Todos");
            refrescarTabla();
            tabla.getSelectionModel().select(encontrado);
            tabla.scrollTo(encontrado);
        } catch (VehiculoNoEncontradoException e) {
            mostrarError("Vehículo no encontrado", e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Acciones sobre el vehículo seleccionado
    // ------------------------------------------------------------------

    // Gasta combustible y ruedas del vehículo seleccionado
    private void conducirSeleccionado() {
        Vehiculo seleccionado = tabla.getSelectionModel().getSelectedItem();
        seleccionado.conducir();
        actualizarVista();
    }

    // Deja las ruedas del vehículo seleccionado en 100
    private void cambiarRuedasSeleccionado() {
        Vehiculo seleccionado = tabla.getSelectionModel().getSelectedItem();
        seleccionado.cambiarRuedas();
        actualizarVista();
    }

    // Carga el combustible elegido; si no corresponde al vehículo, avisa con el error
    private void cargarCombustibleSeleccionado() {
        TipoCombustible tipo = cmbCargarCombustible.getValue();
        if (tipo == null) {
            mostrarError("Combustible", "Elegí qué combustible cargar.");
            return;
        }

        Vehiculo seleccionado = tabla.getSelectionModel().getSelectedItem();
        try {
            seleccionado.cargarCombustible(tipo);
            actualizarVista();
        } catch (CombustibleIncorrectoException e) {
            mostrarError("Combustible incorrecto", e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Acciones sobre toda la lista (interfaces funcionales)
    // ------------------------------------------------------------------

    // Consumer: conduce todos los vehículos
    private void conducirTodos() {
        gestor.aplicar(vehiculo -> vehiculo.conducir());
        actualizarVista();
    }

    // Consumer: cambia las ruedas de todos los vehículos
    private void cambiarRuedasTodos() {
        gestor.aplicar(vehiculo -> vehiculo.cambiarRuedas());
        actualizarVista();
    }

    // Consumer: carga combustible a los vehículos que usan ese tipo
    private void cargarCombustibleTodos(TipoCombustible tipo) {
        gestor.aplicar(vehiculo -> {
            if (vehiculo.getTipoCombustible() == tipo) {
                try {
                    vehiculo.cargarCombustible(tipo);
                } catch (CombustibleIncorrectoException e) {
                    mostrarError("Error al cargar combustible", e.getMessage());
                }
            }
        });
        actualizarVista();
    }

    // ------------------------------------------------------------------
    // Archivos
    // ------------------------------------------------------------------

    // Guarda TODOS los vehículos del gestor en el formato elegido
    private void guardarArchivo() {
        String formato = cmbFormato.getValue();
        String ruta = rutaDelFormato(formato);
        List<Vehiculo> todos = gestor.listar();

        try {
            if (formato.equals("DAT")) {
                PersistenciaDat.guardar(todos, ruta);
            } else if (formato.equals("CSV")) {
                PersistenciaCsv.guardar(todos, ruta);
            } else {
                PersistenciaJson.guardar(todos, ruta);
            }
            mostrarInformacion("Guardado", "Se guardaron " + todos.size() + " vehículos en " + ruta);
        } catch (IOException e) {
            mostrarError("No se pudo guardar", e.getMessage());
        }
    }

    // Pide confirmación, porque cargar reemplaza los vehículos que hay ahora
    private void cargarArchivo() {
        String formato = cmbFormato.getValue();
        String ruta = rutaDelFormato(formato);

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Cargar archivo");
        confirmacion.setHeaderText("Se van a reemplazar los vehículos actuales.");
        confirmacion.setContentText("Archivo: " + ruta);

        confirmacion.showAndWait().ifPresent(respuesta -> {
            if (respuesta == ButtonType.OK) {
                reemplazarConArchivo(formato, ruta);
            }
        });
    }

    // Lee el archivo y, si está bien, reemplaza el contenido del gestor
    private void reemplazarConArchivo(String formato, String ruta) {
        try {
            List<Vehiculo> cargados = leerArchivo(formato, ruta);
            
            gestor.limpiar();
            gestor.agregarTodos(cargados);
            aplicarFiltro();
            mostrarInformacion("Cargado", "Se cargaron " + cargados.size() + " vehículos desde " + ruta);
        } catch (IOException | ClassNotFoundException e) {
            mostrarError("No se pudo leer el archivo",
                    "No se pudo leer " + ruta + ". ¿Ya lo guardaste antes?\nDetalle: " + e.getMessage());
        } catch (PatenteDuplicadaException e) {
            mostrarError("Archivo con patentes repetidas", e.getMessage());
        } catch (RuntimeException e) {
            // Datos mal escritos: número inválido, tipo desconocido, JSON roto, etc.
            mostrarError("Archivo inválido", "El archivo no tiene el formato esperado.");
        }
    }

    // Lee el archivo con la clase de persistencia que corresponde al formato
    private List<Vehiculo> leerArchivo(String formato, String ruta)
            throws IOException, ClassNotFoundException {
        if (formato.equals("DAT")) {
            return PersistenciaDat.cargar(ruta);
        }
        if (formato.equals("CSV")) {
            return PersistenciaCsv.cargar(ruta);
        }
        return PersistenciaJson.cargar(ruta);
    }

    // Devuelve la ruta del archivo según el formato elegido
    private String rutaDelFormato(String formato) {
        if (formato.equals("DAT")) {
            return Rutas.ARCHIVO_DAT;
        }
        if (formato.equals("CSV")) {
            return Rutas.ARCHIVO_CSV;
        }
        return Rutas.ARCHIVO_JSON;
    }

    // Exporta a .txt lo que se está viendo en la tabla (con el filtro aplicado)
    private void exportarListado() {
        String filtro = cmbFiltro.getValue();
        String descripcion;
        if (filtro == null || filtro.equals("Todos")) {
            descripcion = "Todos los vehículos";
        } else {
            descripcion = "Solo combustible " + filtro;
        }

        try {
            ExportadorTxt.exportar(tabla.getItems(), descripcion, Rutas.ARCHIVO_TXT);
            mostrarInformacion("Exportado", "Se exportaron " + tabla.getItems().size()
                    + " vehículos a " + Rutas.ARCHIVO_TXT);
        } catch (IOException e) {
            mostrarError("No se pudo exportar", e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Ordenar, filtrar y refrescar
    // ------------------------------------------------------------------

    // Ordena la lista del gestor con el criterio elegido y mantiene la selección
    private void ordenarVehiculos() {
        String criterio = cmbOrdenar.getValue();
        Vehiculo seleccionado = tabla.getSelectionModel().getSelectedItem();

        switch (criterio) {
            case "Patente":
                gestor.ordenar();
                break;
            case "Combustible":
                gestor.ordenar(Criterios.POR_COMBUSTIBLE);
                break;
            case "Estado de ruedas":
                gestor.ordenar(Criterios.POR_ESTADO_RUEDAS);
                break;
            case "Tipo de combustible":
                gestor.ordenar(Criterios.POR_TIPO_COMBUSTIBLE);
                break;
        }

        refrescarTabla();
        if (seleccionado != null) {
            tabla.getSelectionModel().select(seleccionado);
        }
    }

    // Cambia el filtro: limpia la selección y vuelve a llenar la tabla
    private void aplicarFiltro() {
        tabla.getSelectionModel().clearSelection();
        limpiarFormulario();
        refrescarTabla();
    }

    // Vuelve a llenar la tabla con lo que hay en el gestor, pasado por el filtro
    private void refrescarTabla() {
        List<Vehiculo> vehiculos;
        String filtro = cmbFiltro.getValue();
        if (filtro == null || filtro.equals("Todos")) {
            vehiculos = gestor.listar();
        } else {
            vehiculos = gestor.filtrarPorTipo(TipoCombustible.valueOf(filtro));
        }
        tabla.setItems(FXCollections.observableArrayList(vehiculos));
    }

    // Redibuja la tabla y el formulario después de cambiar un vehículo, sin perder la selección
    private void actualizarVista() {
        tabla.refresh();
        Vehiculo seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            cargarVehiculoEnFormulario(seleccionado);
        }
    }

    // ------------------------------------------------------------------
    // Formulario
    // ------------------------------------------------------------------

    // Lee los campos del formulario y crea el Auto, Moto o Camion según el tipo elegido
    private Vehiculo leerVehiculoDelFormulario(int combustible, int ruedas) {
        String patente = txtPatente.getText().trim();
        if (patente.isEmpty()) {
            throw new IllegalArgumentException("La patente no puede estar vacía.");
        }
        TipoCombustible tipoComb = cmbTipoCombustible.getValue();

        switch (cmbTipo.getValue()) {
            case "Auto":
                return new Auto(patente, combustible, ruedas, tipoComb,
                        Integer.parseInt(txtPuertas.getText().trim()), chkAire.isSelected());
            case "Moto":
                return new Moto(patente, combustible, ruedas, tipoComb,
                        Integer.parseInt(txtCilindrada.getText().trim()), chkSidecar.isSelected());
            case "Camion":
                return new Camion(patente, combustible, ruedas, tipoComb,
                        Double.parseDouble(txtCapacidad.getText().trim()), chkAcoplado.isSelected());
            default:
                throw new IllegalArgumentException("Seleccioná un tipo de vehículo válido.");
        }
    }

    // Muestra en el formulario los datos del vehículo seleccionado
    private void cargarVehiculoEnFormulario(Vehiculo vehiculo) {
        // Datos comunes
        txtPatente.setText(vehiculo.getPatente());
        lblCombustible.setText(vehiculo.getNivelCombustible() + " %");
        lblRuedas.setText(vehiculo.getEstadoRuedas() + " %");
        cmbTipoCombustible.setValue(vehiculo.getTipoCombustible());

        // Datos propios, según el tipo de vehículo seleccionado
        if (vehiculo instanceof Auto) {
            Auto auto = (Auto) vehiculo;
            cmbTipo.setValue("Auto");
            mostrarCamposDe("Auto");
            txtPuertas.setText(String.valueOf(auto.getCantidadPuertas()));
            chkAire.setSelected(auto.isAireAcondicionado());

        } else if (vehiculo instanceof Moto) {
            Moto moto = (Moto) vehiculo;
            cmbTipo.setValue("Moto");
            mostrarCamposDe("Moto");
            txtCilindrada.setText(String.valueOf(moto.getCilindrada()));
            chkSidecar.setSelected(moto.isTieneSidecar());

        } else if (vehiculo instanceof Camion) {
            Camion camion = (Camion) vehiculo;
            cmbTipo.setValue("Camion");
            mostrarCamposDe("Camion");
            txtCapacidad.setText(String.valueOf(camion.getCapacidadDeCarga()));
            chkAcoplado.setSelected(camion.estaAcoplado());
        }
    }

    // Deja el formulario con sus valores iniciales
    private void limpiarFormulario() {
        txtPatente.clear();
        lblCombustible.setText("100 %");
        lblRuedas.setText("100 %");
        cmbTipo.setValue("Auto");
        cmbTipoCombustible.setValue(TipoCombustible.NAFTA);

        txtPuertas.setText("4");
        chkAire.setSelected(true);

        txtCilindrada.setText("150");
        chkSidecar.setSelected(false);

        txtCapacidad.setText("10000");
        chkAcoplado.setSelected(false);

        mostrarCamposDe("Auto");
        txtPatente.requestFocus();
    }

    // Muestra el panel del tipo elegido y oculta los otros dos
    private void mostrarCamposDe(String tipo) {
        mostrar(panelAuto, tipo.equals("Auto"));
        mostrar(panelMoto, tipo.equals("Moto"));
        mostrar(panelCamion, tipo.equals("Camion"));
    }

    // Muestra u oculta un componente sin dejar hueco en el layout
    private void mostrar(Node nodo, boolean visible) {
        nodo.setVisible(visible);
        nodo.setManaged(visible);
    }

    // Ventana de aviso informativo
    private void mostrarInformacion(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    // Ventana de aviso de error
    private void mostrarError(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}