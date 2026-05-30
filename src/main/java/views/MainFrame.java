package views;

import controladores.*;
import entidades.*;
import util.BackupManager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class MainFrame extends JFrame {

    private JComboBox<String> tablaCombo;
    private JTable dataTable;
    private DefaultTableModel tableModel;
    private JButton insertBtn, updateBtn, deleteBtn, refreshBtn, backupBtn, restoreBtn, exitBtn;

    private final EquipoController equipoController = new EquipoController();
    private final JugadorController jugadorController = new JugadorController();
    private final PerfiljugadorController perfilController = new PerfiljugadorController();
    private final TorneoController torneoController = new TorneoController();
    private final ParticipaciontorneoController participacionController = new ParticipaciontorneoController();
    private final VehiculoController vehiculoController = new VehiculoController();
    private final PartidaController partidaController = new PartidaController();
    private final InventarioController inventarioController = new InventarioController();
    private final EstadisticaController estadisticaController = new EstadisticaController();

    private static final String[] TABLAS = {
        "Equipo", "Jugador", "PerfilJugador", "Torneo",
        "ParticipacionTorneo", "Vehiculo", "Partida", "Inventario", "Estadistica"
    };

    public MainFrame() {
        setTitle("Tarea Final - Cristian García Baena - Gestión BD_RL");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initComponents();
        loadTable("Equipo");
    }

    private void initComponents() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.add(new JLabel("Seleccionar tabla:"));
        tablaCombo = new JComboBox<>(TABLAS);
        tablaCombo.addActionListener(e -> loadTable((String) tablaCombo.getSelectedItem()));
        topPanel.add(tablaCombo);
        add(topPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel() {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        dataTable = new JTable(tableModel);
        dataTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(dataTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Datos"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        insertBtn = new JButton("Insertar");
        insertBtn.addActionListener(e -> insertar());
        bottomPanel.add(insertBtn);

        updateBtn = new JButton("Actualizar");
        updateBtn.addActionListener(e -> actualizar());
        bottomPanel.add(updateBtn);

        deleteBtn = new JButton("Eliminar");
        deleteBtn.addActionListener(e -> eliminar());
        bottomPanel.add(deleteBtn);

        refreshBtn = new JButton("Refrescar");
        refreshBtn.addActionListener(e -> loadTable((String) tablaCombo.getSelectedItem()));
        bottomPanel.add(refreshBtn);

        bottomPanel.add(new JSeparator(SwingConstants.VERTICAL));

        backupBtn = new JButton("Crear Backup");
        backupBtn.addActionListener(e -> crearBackup());
        bottomPanel.add(backupBtn);

        restoreBtn = new JButton("Restaurar Backup");
        restoreBtn.addActionListener(e -> restaurarBackup());
        bottomPanel.add(restoreBtn);

        bottomPanel.add(new JSeparator(SwingConstants.VERTICAL));

        exitBtn = new JButton("Salir");
        exitBtn.addActionListener(e -> System.exit(0));
        bottomPanel.add(exitBtn);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadTable(String tabla) {
        switch (tabla) {
            case "Equipo" -> loadData(new String[]{"ID", "Nombre Equipo", "País", "Fecha Creación"}, equipoController.findAll());
            case "Jugador" -> loadData(new String[]{"ID", "Equipo ID", "Nickname", "Email", "Plataforma", "Fecha Registro"}, jugadorController.findAll());
            case "PerfilJugador" -> loadData(new String[]{"ID", "Jugador ID", "Rango", "Región", "Idioma", "Rol Preferido"}, perfilController.findAll());
            case "Torneo" -> loadData(new String[]{"ID", "Nombre", "Fecha Inicio", "Fecha Fin", "Organizador", "Formato"}, torneoController.findAll());
            case "ParticipacionTorneo" -> loadData(new String[]{"ID", "Equipo ID", "Torneo ID", "Estado", "Posición Final"}, participacionController.findAll());
            case "Vehiculo" -> loadData(new String[]{"ID", "Nombre", "Tipo", "Hitbox"}, vehiculoController.findAll());
            case "Partida" -> loadData(new String[]{"ID", "Torneo ID", "Eq. Local ID", "Eq. Visitante ID", "Fecha", "Resultado", "Mapa"}, partidaController.findAll());
            case "Inventario" -> loadData(new String[]{"ID", "Jugador ID", "Item", "Fecha Obtención", "Equipado", "Tipo", "Rareza"}, inventarioController.findAll());
            case "Estadistica" -> loadData(new String[]{"ID", "Jugador ID", "Partida ID", "Vehículo ID", "Goles", "Asistencias", "Paradas", "Puntos"}, estadisticaController.findAll());
        }
    }

    private void loadData(String[] columns, List<?> data) {
        tableModel.setColumnIdentifiers(columns);
        tableModel.setRowCount(0);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (Object obj : data) {
            if (obj instanceof Equipo e) {
                tableModel.addRow(new Object[]{e.getEquipoId(), e.getNombreEquipo(), e.getPais(), fmtDate(e.getFechaCreacion(), sdf)});
            } else if (obj instanceof Jugador e) {
                tableModel.addRow(new Object[]{e.getJugadorId(), e.getEquipo() != null ? e.getEquipo().getEquipoId() : "", e.getNickname(), e.getEmail(), e.getPlataforma(), fmtDate(e.getFechaRegistro(), sdf)});
            } else if (obj instanceof Perfiljugador e) {
                tableModel.addRow(new Object[]{e.getPerfilId(), e.getJugador() != null ? e.getJugador().getJugadorId() : "", e.getRango(), e.getRegion(), e.getIdioma(), e.getRolPreferido()});
            } else if (obj instanceof Torneo e) {
                tableModel.addRow(new Object[]{e.getTorneoId(), e.getNombre(), fmtDate(e.getFechaInicio(), sdf), fmtDate(e.getFechaFin(), sdf), e.getOrganizador(), e.getFormato()});
            } else if (obj instanceof Participaciontorneo e) {
                tableModel.addRow(new Object[]{e.getParticipacionId(), e.getEquipo() != null ? e.getEquipo().getEquipoId() : "", e.getTorneo() != null ? e.getTorneo().getTorneoId() : "", e.getEstado(), e.getPosicionFinal()});
            } else if (obj instanceof Vehiculo e) {
                tableModel.addRow(new Object[]{e.getVehiculoId(), e.getNombre(), e.getTipoVehiculo(), e.getHitbox()});
            } else if (obj instanceof Partida e) {
                tableModel.addRow(new Object[]{e.getPartidaId(), e.getTorneo() != null ? e.getTorneo().getTorneoId() : "", e.getEquipoLocal() != null ? e.getEquipoLocal().getEquipoId() : "", e.getEquipoVisitante() != null ? e.getEquipoVisitante().getEquipoId() : "", fmtDate(e.getFechaPartida(), sdf), e.getResultado(), e.getMapa()});
            } else if (obj instanceof Inventario e) {
                tableModel.addRow(new Object[]{e.getInventarioId(), e.getJugador() != null ? e.getJugador().getJugadorId() : "", e.getNombreItem(), fmtDate(e.getFechaObtencion(), sdf), e.getEquipado() != null && e.getEquipado() ? "Sí" : "No", e.getTipoItem(), e.getRareza()});
            } else if (obj instanceof Estadistica e) {
                tableModel.addRow(new Object[]{e.getEstadisticaId(), e.getJugador() != null ? e.getJugador().getJugadorId() : "", e.getPartida() != null ? e.getPartida().getPartidaId() : "", e.getVehiculo() != null ? e.getVehiculo().getVehiculoId() : "", e.getGoles(), e.getAsistencias(), e.getParadas(), e.getPuntos()});
            }
        }
    }

    private String fmtDate(Date d, SimpleDateFormat sdf) {
        return d != null ? sdf.format(d) : "";
    }

    private void insertar() {
        String tabla = (String) tablaCombo.getSelectedItem();
        InsertDialog dialog = new InsertDialog(this, tabla, tabla);
        dialog.setVisible(true);
        if (dialog.isAceptado()) {
            loadTable(tabla);
        }
    }

    private void actualizar() {
        int row = dataTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila primero");
            return;
        }
        String tabla = (String) tablaCombo.getSelectedItem();
        Object id = tableModel.getValueAt(row, 0);
        UpdateDialog dialog = new UpdateDialog(this, "Actualizar " + tabla, tabla, id);
        dialog.setVisible(true);
        if (dialog.isAceptado()) {
            loadTable(tabla);
        }
    }

    private void eliminar() {
        int row = dataTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila primero");
            return;
        }
        String tabla = (String) tablaCombo.getSelectedItem();
        Object idObj = tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar " + tabla + " con ID " + idObj + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            Integer id = Integer.valueOf(idObj.toString());
            switch (tabla) {
                case "Equipo" -> equipoController.delete(id);
                case "Jugador" -> jugadorController.delete(id);
                case "PerfilJugador" -> perfilController.delete(id);
                case "Torneo" -> torneoController.delete(id);
                case "ParticipacionTorneo" -> participacionController.delete(id);
                case "Vehiculo" -> vehiculoController.delete(id);
                case "Partida" -> partidaController.delete(id);
                case "Inventario" -> inventarioController.delete(id);
                case "Estadistica" -> estadisticaController.delete(id);
            }
            JOptionPane.showMessageDialog(this, "Eliminado correctamente");
            loadTable(tabla);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void crearBackup() {
        try {
            BackupManager.crearBackup();
            JOptionPane.showMessageDialog(this, "Backup creado correctamente en el escritorio");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al crear backup: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void restaurarBackup() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Se borrarán TODOS los datos actuales y se restaurará el último backup.\n¿Continuar?",
            "Restaurar Backup", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            BackupManager.restaurarUltimoBackup();
            JOptionPane.showMessageDialog(this, "Backup restaurado correctamente");
            loadTable((String) tablaCombo.getSelectedItem());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al restaurar backup: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
