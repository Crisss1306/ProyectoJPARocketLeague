package views;

import controladores.*;
import entidades.*;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class UpdateDialog extends JDialog {

    private boolean aceptado = false;
    private JPanel fieldsPanel;
    private final String tabla;
    private final Object id;

    private final EquipoController equipoController = new EquipoController();
    private final JugadorController jugadorController = new JugadorController();
    private final PerfiljugadorController perfilController = new PerfiljugadorController();
    private final TorneoController torneoController = new TorneoController();
    private final ParticipaciontorneoController participacionController = new ParticipaciontorneoController();
    private final VehiculoController vehiculoController = new VehiculoController();
    private final PartidaController partidaController = new PartidaController();
    private final InventarioController inventarioController = new InventarioController();
    private final EstadisticaController estadisticaController = new EstadisticaController();

    public UpdateDialog(JFrame parent, String title, String tabla, Object id) {
        super(parent, title, true);
        this.tabla = tabla;
        this.id = id;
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
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Integer intId = Integer.valueOf(id.toString());

        switch (tabla) {
            case "Equipo" -> {
                Equipo e = equipoController.findById(intId);
                if (e == null) return;
                JTextField nombre = new JTextField(e.getNombreEquipo(), 20);
                JTextField pais = new JTextField(e.getPais(), 20);
                JTextField fecha = new JTextField(e.getFechaCreacion() != null ? sdf.format(e.getFechaCreacion()) : "", 20);
                addField("Nombre Equipo", nombre);
                addField("País", pais);
                addField("Fecha Creación (yyyy-MM-dd)", fecha);
            }
            case "Jugador" -> {
                Jugador j = jugadorController.findById(intId);
                if (j == null) return;
                addField("Equipo ID", new JTextField(j.getEquipo() != null ? j.getEquipo().getEquipoId().toString() : "", 20));
                addField("Nickname", new JTextField(j.getNickname(), 20));
                addField("Email", new JTextField(j.getEmail(), 20));
                addField("Plataforma", new JTextField(j.getPlataforma(), 20));
                addField("Fecha Registro (yyyy-MM-dd)", new JTextField(j.getFechaRegistro() != null ? sdf.format(j.getFechaRegistro()) : "", 20));
            }
            case "PerfilJugador" -> {
                Perfiljugador p = perfilController.findById(intId);
                if (p == null) return;
                addField("Jugador ID", new JTextField(p.getJugador() != null ? p.getJugador().getJugadorId().toString() : "", 20));
                addField("Rango", new JTextField(p.getRango(), 20));
                addField("Región", new JTextField(p.getRegion(), 20));
                addField("Idioma", new JTextField(p.getIdioma(), 20));
                addField("Rol Preferido", new JTextField(p.getRolPreferido(), 20));
            }
            case "Torneo" -> {
                Torneo t = torneoController.findById(intId);
                if (t == null) return;
                addField("Nombre", new JTextField(t.getNombre(), 20));
                addField("Fecha Inicio (yyyy-MM-dd)", new JTextField(t.getFechaInicio() != null ? sdf.format(t.getFechaInicio()) : "", 20));
                addField("Fecha Fin (yyyy-MM-dd)", new JTextField(t.getFechaFin() != null ? sdf.format(t.getFechaFin()) : "", 20));
                addField("Organizador", new JTextField(t.getOrganizador(), 20));
                addField("Formato", new JTextField(t.getFormato(), 20));
            }
            case "ParticipacionTorneo" -> {
                Participaciontorneo pt = participacionController.findById(intId);
                if (pt == null) return;
                addField("Equipo ID", new JTextField(pt.getEquipo() != null ? pt.getEquipo().getEquipoId().toString() : "", 20));
                addField("Torneo ID", new JTextField(pt.getTorneo() != null ? pt.getTorneo().getTorneoId().toString() : "", 20));
                addField("Estado", new JTextField(pt.getEstado(), 20));
                addField("Posición Final", new JTextField(pt.getPosicionFinal() != null ? pt.getPosicionFinal().toString() : "", 20));
            }
            case "Vehiculo" -> {
                Vehiculo v = vehiculoController.findById(intId);
                if (v == null) return;
                addField("Nombre", new JTextField(v.getNombre(), 20));
                addField("Tipo Vehículo", new JTextField(v.getTipoVehiculo(), 20));
                addField("Hitbox", new JTextField(v.getHitbox(), 20));
            }
            case "Partida" -> {
                Partida pa = partidaController.findById(intId);
                if (pa == null) return;
                addField("Torneo ID", new JTextField(pa.getTorneo() != null ? pa.getTorneo().getTorneoId().toString() : "", 20));
                addField("Equipo Local ID", new JTextField(pa.getEquipoLocal() != null ? pa.getEquipoLocal().getEquipoId().toString() : "", 20));
                addField("Equipo Visitante ID", new JTextField(pa.getEquipoVisitante() != null ? pa.getEquipoVisitante().getEquipoId().toString() : "", 20));
                addField("Fecha Partida (yyyy-MM-dd)", new JTextField(pa.getFechaPartida() != null ? sdf.format(pa.getFechaPartida()) : "", 20));
                addField("Resultado", new JTextField(pa.getResultado(), 20));
                addField("Mapa", new JTextField(pa.getMapa(), 20));
            }
            case "Inventario" -> {
                Inventario inv = inventarioController.findById(intId);
                if (inv == null) return;
                addField("Jugador ID", new JTextField(inv.getJugador() != null ? inv.getJugador().getJugadorId().toString() : "", 20));
                addField("Nombre Item", new JTextField(inv.getNombreItem(), 20));
                addField("Fecha Obtención (yyyy-MM-dd)", new JTextField(inv.getFechaObtencion() != null ? sdf.format(inv.getFechaObtencion()) : "", 20));
                JComboBox<String> equipado = new JComboBox<>(new String[]{"No", "Sí"});
                equipado.setSelectedItem(inv.getEquipado() != null && inv.getEquipado() ? "Sí" : "No");
                addField("Equipado", equipado);
                addField("Tipo Item", new JTextField(inv.getTipoItem(), 20));
                addField("Rareza", new JTextField(inv.getRareza(), 20));
            }
            case "Estadistica" -> {
                Estadistica es = estadisticaController.findById(intId);
                if (es == null) return;
                addField("Jugador ID", new JTextField(es.getJugador() != null ? es.getJugador().getJugadorId().toString() : "", 20));
                addField("Partida ID", new JTextField(es.getPartida() != null ? es.getPartida().getPartidaId().toString() : "", 20));
                addField("Vehículo ID", new JTextField(es.getVehiculo() != null ? es.getVehiculo().getVehiculoId().toString() : "", 20));
                addField("Goles", new JTextField(es.getGoles() != null ? es.getGoles().toString() : "", 20));
                addField("Asistencias", new JTextField(es.getAsistencias() != null ? es.getAsistencias().toString() : "", 20));
                addField("Paradas", new JTextField(es.getParadas() != null ? es.getParadas().toString() : "", 20));
                addField("Puntos", new JTextField(es.getPuntos() != null ? es.getPuntos().toString() : "", 20));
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
            Integer intId = Integer.valueOf(id.toString());
            switch (tabla) {
                case "Equipo" -> {
                    Equipo e = equipoController.findById(intId);
                    if (e == null) return;
                    e.setNombreEquipo(getVal("Nombre Equipo"));
                    e.setPais(getVal("País"));
                    e.setFechaCreacion(getDate("Fecha Creación (yyyy-MM-dd)"));
                    equipoController.update(e);
                }
                case "Jugador" -> {
                    Jugador j = jugadorController.findById(intId);
                    if (j == null) return;
                    String eqId = getVal("Equipo ID");
                    j.setEquipo(eqId.isEmpty() ? null : equipoController.findById(Integer.valueOf(eqId)));
                    j.setNickname(getVal("Nickname"));
                    j.setEmail(getVal("Email"));
                    j.setPlataforma(getVal("Plataforma"));
                    j.setFechaRegistro(getDate("Fecha Registro (yyyy-MM-dd)"));
                    jugadorController.update(j);
                }
                case "PerfilJugador" -> {
                    Perfiljugador p = perfilController.findById(intId);
                    if (p == null) return;
                    String jugId = getVal("Jugador ID");
                    p.setJugador(jugId.isEmpty() ? null : jugadorController.findById(Integer.valueOf(jugId)));
                    p.setRango(getVal("Rango"));
                    p.setRegion(getVal("Región"));
                    p.setIdioma(getVal("Idioma"));
                    p.setRolPreferido(getVal("Rol Preferido"));
                    perfilController.update(p);
                }
                case "Torneo" -> {
                    Torneo t = torneoController.findById(intId);
                    if (t == null) return;
                    t.setNombre(getVal("Nombre"));
                    t.setFechaInicio(getDate("Fecha Inicio (yyyy-MM-dd)"));
                    t.setFechaFin(getDate("Fecha Fin (yyyy-MM-dd)"));
                    t.setOrganizador(getVal("Organizador"));
                    t.setFormato(getVal("Formato"));
                    torneoController.update(t);
                }
                case "ParticipacionTorneo" -> {
                    Participaciontorneo pt = participacionController.findById(intId);
                    if (pt == null) return;
                    String eqId = getVal("Equipo ID");
                    String torId = getVal("Torneo ID");
                    pt.setEquipo(eqId.isEmpty() ? null : equipoController.findById(Integer.valueOf(eqId)));
                    pt.setTorneo(torId.isEmpty() ? null : torneoController.findById(Integer.valueOf(torId)));
                    pt.setEstado(getVal("Estado"));
                    pt.setPosicionFinal(getInt("Posición Final"));
                    participacionController.update(pt);
                }
                case "Vehiculo" -> {
                    Vehiculo v = vehiculoController.findById(intId);
                    if (v == null) return;
                    v.setNombre(getVal("Nombre"));
                    v.setTipoVehiculo(getVal("Tipo Vehículo"));
                    v.setHitbox(getVal("Hitbox"));
                    vehiculoController.update(v);
                }
                case "Partida" -> {
                    Partida pa = partidaController.findById(intId);
                    if (pa == null) return;
                    String torId = getVal("Torneo ID");
                    String localId = getVal("Equipo Local ID");
                    String visitId = getVal("Equipo Visitante ID");
                    pa.setTorneo(torId.isEmpty() ? null : torneoController.findById(Integer.valueOf(torId)));
                    pa.setEquipoLocal(localId.isEmpty() ? null : equipoController.findById(Integer.valueOf(localId)));
                    pa.setEquipoVisitante(visitId.isEmpty() ? null : equipoController.findById(Integer.valueOf(visitId)));
                    pa.setFechaPartida(getDate("Fecha Partida (yyyy-MM-dd)"));
                    pa.setResultado(getVal("Resultado"));
                    pa.setMapa(getVal("Mapa"));
                    partidaController.update(pa);
                }
                case "Inventario" -> {
                    Inventario inv = inventarioController.findById(intId);
                    if (inv == null) return;
                    String jugId = getVal("Jugador ID");
                    inv.setJugador(jugId.isEmpty() ? null : jugadorController.findById(Integer.valueOf(jugId)));
                    inv.setNombreItem(getVal("Nombre Item"));
                    inv.setFechaObtencion(getDate("Fecha Obtención (yyyy-MM-dd)"));
                    inv.setEquipado(getVal("Equipado").equals("Sí"));
                    inv.setTipoItem(getVal("Tipo Item"));
                    inv.setRareza(getVal("Rareza"));
                    inventarioController.update(inv);
                }
                case "Estadistica" -> {
                    Estadistica es = estadisticaController.findById(intId);
                    if (es == null) return;
                    String jugId = getVal("Jugador ID");
                    String parId = getVal("Partida ID");
                    String vehId = getVal("Vehículo ID");
                    es.setJugador(jugId.isEmpty() ? null : jugadorController.findById(Integer.valueOf(jugId)));
                    es.setPartida(parId.isEmpty() ? null : partidaController.findById(Integer.valueOf(parId)));
                    es.setVehiculo(vehId.isEmpty() ? null : vehiculoController.findById(Integer.valueOf(vehId)));
                    es.setGoles(getInt("Goles"));
                    es.setAsistencias(getInt("Asistencias"));
                    es.setParadas(getInt("Paradas"));
                    es.setPuntos(getInt("Puntos"));
                    estadisticaController.update(es);
                }
            }
            aceptado = true;
            JOptionPane.showMessageDialog(this, "Actualizado correctamente");
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
