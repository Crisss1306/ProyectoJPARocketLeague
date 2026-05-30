package views;

import controladores.*;
import entidades.*;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class InsertDialog extends JDialog {

    private boolean aceptado = false;
    private JPanel fieldsPanel;
    private final String tabla;

    private final EquipoController equipoController = new EquipoController();
    private final JugadorController jugadorController = new JugadorController();
    private final PerfiljugadorController perfilController = new PerfiljugadorController();
    private final TorneoController torneoController = new TorneoController();
    private final ParticipaciontorneoController participacionController = new ParticipaciontorneoController();
    private final VehiculoController vehiculoController = new VehiculoController();
    private final PartidaController partidaController = new PartidaController();
    private final InventarioController inventarioController = new InventarioController();
    private final EstadisticaController estadisticaController = new EstadisticaController();

    public InsertDialog(JFrame parent, String title, String tabla) {
        super(parent, "Insertar " + title, true);
        this.tabla = tabla;
        setSize(500, 400);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        fieldsPanel = new JPanel(new GridBagLayout());
        initFields();
        JScrollPane scroll = new JScrollPane(fieldsPanel);
        add(scroll, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton saveBtn = new JButton("Guardar");
        saveBtn.addActionListener(e -> guardar());
        JButton cancelBtn = new JButton("Cancelar");
        cancelBtn.addActionListener(e -> dispose());
        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);
        add(btnPanel, BorderLayout.SOUTH);
    }

    public boolean isAceptado() { return aceptado; }

    private Map<String, JComponent> campos = new LinkedHashMap<>();

    private void addField(String label, JComponent comp) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = campos.size();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 10, 5, 5);
        fieldsPanel.add(new JLabel(label + ":"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        fieldsPanel.add(comp, gbc);
        campos.put(label, comp);
    }

    private void initFields() {
        switch (tabla) {
            case "Equipo" -> {
                addField("Nombre Equipo", new JTextField(20));
                addField("País", new JTextField(20));
                addField("Fecha Creación (yyyy-MM-dd)", new JTextField(20));
            }
            case "Jugador" -> {
                addField("Equipo ID", new JTextField(20));
                addField("Nickname", new JTextField(20));
                addField("Email", new JTextField(20));
                addField("Plataforma", new JTextField(20));
                addField("Fecha Registro (yyyy-MM-dd)", new JTextField(20));
            }
            case "PerfilJugador" -> {
                addField("Jugador ID", new JTextField(20));
                addField("Rango", new JTextField(20));
                addField("Región", new JTextField(20));
                addField("Idioma", new JTextField(20));
                addField("Rol Preferido", new JTextField(20));
            }
            case "Torneo" -> {
                addField("Nombre", new JTextField(20));
                addField("Fecha Inicio (yyyy-MM-dd)", new JTextField(20));
                addField("Fecha Fin (yyyy-MM-dd)", new JTextField(20));
                addField("Organizador", new JTextField(20));
                addField("Formato", new JTextField(20));
            }
            case "ParticipacionTorneo" -> {
                addField("Equipo ID", new JTextField(20));
                addField("Torneo ID", new JTextField(20));
                addField("Estado", new JTextField(20));
                addField("Posición Final", new JTextField(20));
            }
            case "Vehiculo" -> {
                addField("Nombre", new JTextField(20));
                addField("Tipo Vehículo", new JTextField(20));
                addField("Hitbox", new JTextField(20));
            }
            case "Partida" -> {
                addField("Torneo ID", new JTextField(20));
                addField("Equipo Local ID", new JTextField(20));
                addField("Equipo Visitante ID", new JTextField(20));
                addField("Fecha Partida (yyyy-MM-dd)", new JTextField(20));
                addField("Resultado", new JTextField(20));
                addField("Mapa", new JTextField(20));
            }
            case "Inventario" -> {
                addField("Jugador ID", new JTextField(20));
                addField("Nombre Item", new JTextField(20));
                addField("Fecha Obtención (yyyy-MM-dd)", new JTextField(20));
                JComboBox<String> equipado = new JComboBox<>(new String[]{"No", "Sí"});
                addField("Equipado", equipado);
                addField("Tipo Item", new JTextField(20));
                addField("Rareza", new JTextField(20));
            }
            case "Estadistica" -> {
                addField("Jugador ID", new JTextField(20));
                addField("Partida ID", new JTextField(20));
                addField("Vehículo ID", new JTextField(20));
                addField("Goles", new JTextField(20));
                addField("Asistencias", new JTextField(20));
                addField("Paradas", new JTextField(20));
                addField("Puntos", new JTextField(20));
            }
        }
    }

    private String getVal(String key) {
        JComponent c = campos.get(key);
        if (c instanceof JTextField tf) return tf.getText().trim();
        if (c instanceof JComboBox cb) return cb.getSelectedItem().toString();
        return "";
    }

    private Integer getInt(String key) {
        String v = getVal(key);
        return v.isEmpty() ? null : Integer.valueOf(v);
    }

    private Date getDate(String key) {
        String v = getVal(key);
        if (v.isEmpty()) return null;
        try { return new SimpleDateFormat("yyyy-MM-dd").parse(v); }
        catch (Exception e) { return null; }
    }

    private void guardar() {
        try {
            switch (tabla) {
                case "Equipo" -> {
                    Equipo e = new Equipo(getVal("Nombre Equipo"), getVal("País"), getDate("Fecha Creación (yyyy-MM-dd)"));
                    equipoController.create(e);
                }
                case "Jugador" -> {
                    Integer eqId = getInt("Equipo ID");
                    Equipo eq = eqId != null ? equipoController.findById(eqId) : null;
                    Jugador j = new Jugador(getVal("Nickname"), getVal("Email"), getVal("Plataforma"), getDate("Fecha Registro (yyyy-MM-dd)"), eq);
                    jugadorController.create(j);
                }
                case "PerfilJugador" -> {
                    Integer jugId = getInt("Jugador ID");
                    Jugador jug = jugId != null ? jugadorController.findById(jugId) : null;
                    Perfiljugador pf = new Perfiljugador(getVal("Rango"), getVal("Región"), getVal("Idioma"), getVal("Rol Preferido"), jug);
                    perfilController.create(pf);
                }
                case "Torneo" -> {
                    Torneo t = new Torneo(getVal("Nombre"), getDate("Fecha Inicio (yyyy-MM-dd)"), getDate("Fecha Fin (yyyy-MM-dd)"), getVal("Organizador"), getVal("Formato"));
                    torneoController.create(t);
                }
                case "ParticipacionTorneo" -> {
                    Integer eqId = getInt("Equipo ID");
                    Integer torId = getInt("Torneo ID");
                    Equipo eq = eqId != null ? equipoController.findById(eqId) : null;
                    Torneo tor = torId != null ? torneoController.findById(torId) : null;
                    Participaciontorneo pt = new Participaciontorneo(getVal("Estado"), getInt("Posición Final"), eq, tor);
                    participacionController.create(pt);
                }
                case "Vehiculo" -> {
                    Vehiculo v = new Vehiculo(getVal("Nombre"), getVal("Tipo Vehículo"), getVal("Hitbox"));
                    vehiculoController.create(v);
                }
                case "Partida" -> {
                    Integer torId = getInt("Torneo ID");
                    Integer localId = getInt("Equipo Local ID");
                    Integer visitId = getInt("Equipo Visitante ID");
                    Torneo tor = torId != null ? torneoController.findById(torId) : null;
                    Equipo local = localId != null ? equipoController.findById(localId) : null;
                    Equipo visit = visitId != null ? equipoController.findById(visitId) : null;
                    Partida p = new Partida(getDate("Fecha Partida (yyyy-MM-dd)"), getVal("Resultado"), getVal("Mapa"), tor, local, visit);
                    partidaController.create(p);
                }
                case "Inventario" -> {
                    Integer jugId = getInt("Jugador ID");
                    Jugador jug = jugId != null ? jugadorController.findById(jugId) : null;
                    boolean equipado = getVal("Equipado").equals("Sí");
                    Inventario inv = new Inventario(getVal("Nombre Item"), getDate("Fecha Obtención (yyyy-MM-dd)"), equipado, getVal("Tipo Item"), getVal("Rareza"), jug);
                    inventarioController.create(inv);
                }
                case "Estadistica" -> {
                    Integer jugId = getInt("Jugador ID");
                    Integer parId = getInt("Partida ID");
                    Integer vehId = getInt("Vehículo ID");
                    Jugador jug = jugId != null ? jugadorController.findById(jugId) : null;
                    Partida par = parId != null ? partidaController.findById(parId) : null;
                    Vehiculo veh = vehId != null ? vehiculoController.findById(vehId) : null;
                    Estadistica es = new Estadistica(getInt("Goles"), getInt("Asistencias"), getInt("Paradas"), getInt("Puntos"), jug, par, veh);
                    estadisticaController.create(es);
                }
            }
            aceptado = true;
            JOptionPane.showMessageDialog(this, "Insertado correctamente");
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al insertar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
