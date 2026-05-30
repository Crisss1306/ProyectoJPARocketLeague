package util;

import controladores.*;
import entidades.*;
import java.io.*;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class BackupManager {

    private static final String BACKUP_DIR = System.getProperty("user.home") + "/Desktop/backups_BD_RL";

    private BackupManager() {}

    public static void crearBackup() {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            Path backupPath = Paths.get(BACKUP_DIR, timestamp);
            Files.createDirectories(backupPath);

            exportarCSV(backupPath, "equipo", new EquipoController().findAll(), Equipo.class);
            exportarCSV(backupPath, "jugador", new JugadorController().findAll(), Jugador.class);
            exportarCSV(backupPath, "perfiljugador", new PerfiljugadorController().findAll(), Perfiljugador.class);
            exportarCSV(backupPath, "torneo", new TorneoController().findAll(), Torneo.class);
            exportarCSV(backupPath, "participaciontorneo", new ParticipaciontorneoController().findAll(), Participaciontorneo.class);
            exportarCSV(backupPath, "vehiculo", new VehiculoController().findAll(), Vehiculo.class);
            exportarCSV(backupPath, "partida", new PartidaController().findAll(), Partida.class);
            exportarCSV(backupPath, "inventario", new InventarioController().findAll(), Inventario.class);
            exportarCSV(backupPath, "estadistica", new EstadisticaController().findAll(), Estadistica.class);

            System.out.println("Backup creado en: " + backupPath);
        } catch (IOException e) {
            throw new RuntimeException("Error al crear backup", e);
        }
    }

    private static void exportarCSV(Path dir, String nombreTabla, List<?> entities, Class<?> entityClass) {
        File file = new File(dir.toFile(), nombreTabla + ".csv");
        try (PrintWriter pw = new PrintWriter(file)) {
            for (Object e : entities) {
                pw.println(entityToCSV(e));
            }
        } catch (IOException ex) {
            throw new RuntimeException("Error exportando " + nombreTabla, ex);
        }
    }

    private static String entityToCSV(Object entity) {
        List<String> values = new ArrayList<>();
        if (entity instanceof Equipo e) {
            values.add(val(e.getEquipoId()));
            values.add(val(e.getNombreEquipo()));
            values.add(val(e.getPais()));
            values.add(val(e.getFechaCreacion()));
        } else if (entity instanceof Jugador e) {
            values.add(val(e.getJugadorId()));
            values.add(val(e.getEquipo() != null ? e.getEquipo().getEquipoId() : null));
            values.add(val(e.getNickname()));
            values.add(val(e.getEmail()));
            values.add(val(e.getPlataforma()));
            values.add(val(e.getFechaRegistro()));
        } else if (entity instanceof Perfiljugador e) {
            values.add(val(e.getPerfilId()));
            values.add(val(e.getJugador() != null ? e.getJugador().getJugadorId() : null));
            values.add(val(e.getRango()));
            values.add(val(e.getRegion()));
            values.add(val(e.getIdioma()));
            values.add(val(e.getRolPreferido()));
        } else if (entity instanceof Torneo e) {
            values.add(val(e.getTorneoId()));
            values.add(val(e.getNombre()));
            values.add(val(e.getFechaInicio()));
            values.add(val(e.getFechaFin()));
            values.add(val(e.getOrganizador()));
            values.add(val(e.getFormato()));
        } else if (entity instanceof Participaciontorneo e) {
            values.add(val(e.getParticipacionId()));
            values.add(val(e.getEquipo() != null ? e.getEquipo().getEquipoId() : null));
            values.add(val(e.getTorneo() != null ? e.getTorneo().getTorneoId() : null));
            values.add(val(e.getEstado()));
            values.add(val(e.getPosicionFinal()));
        } else if (entity instanceof Vehiculo e) {
            values.add(val(e.getVehiculoId()));
            values.add(val(e.getNombre()));
            values.add(val(e.getTipoVehiculo()));
            values.add(val(e.getHitbox()));
        } else if (entity instanceof Partida e) {
            values.add(val(e.getPartidaId()));
            values.add(val(e.getTorneo() != null ? e.getTorneo().getTorneoId() : null));
            values.add(val(e.getEquipoLocal() != null ? e.getEquipoLocal().getEquipoId() : null));
            values.add(val(e.getEquipoVisitante() != null ? e.getEquipoVisitante().getEquipoId() : null));
            values.add(val(e.getFechaPartida()));
            values.add(val(e.getResultado()));
            values.add(val(e.getMapa()));
        } else if (entity instanceof Inventario e) {
            values.add(val(e.getInventarioId()));
            values.add(val(e.getJugador() != null ? e.getJugador().getJugadorId() : null));
            values.add(val(e.getNombreItem()));
            values.add(val(e.getFechaObtencion()));
            values.add(val(e.getEquipado()));
            values.add(val(e.getTipoItem()));
            values.add(val(e.getRareza()));
        } else if (entity instanceof Estadistica e) {
            values.add(val(e.getEstadisticaId()));
            values.add(val(e.getJugador() != null ? e.getJugador().getJugadorId() : null));
            values.add(val(e.getPartida() != null ? e.getPartida().getPartidaId() : null));
            values.add(val(e.getVehiculo() != null ? e.getVehiculo().getVehiculoId() : null));
            values.add(val(e.getGoles()));
            values.add(val(e.getAsistencias()));
            values.add(val(e.getParadas()));
            values.add(val(e.getPuntos()));
        }
        return String.join(",", values);
    }

    private static String val(Object o) {
        if (o == null) return "";
        if (o instanceof Date d) {
            return new java.text.SimpleDateFormat("yyyy-MM-dd").format(d);
        }
        return o.toString();
    }

    public static void restaurarUltimoBackup() {
        File dir = new File(BACKUP_DIR);
        if (!dir.exists() || dir.listFiles() == null || dir.listFiles().length == 0) {
            throw new RuntimeException("No hay backups disponibles");
        }

        File[] backups = dir.listFiles(File::isDirectory);
        if (backups == null || backups.length == 0) {
            throw new RuntimeException("No hay backups disponibles");
        }
        Arrays.sort(backups, (a, b) -> b.getName().compareTo(a.getName()));
        File latest = backups[0];
        restaurarBackup(latest);
        System.out.println("Backup restaurado desde: " + latest.getName());
    }

    private static void restaurarBackup(File backupDir) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BD_RL");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.createNativeQuery("DELETE FROM estadistica").executeUpdate();
            em.createNativeQuery("DELETE FROM inventario").executeUpdate();
            em.createNativeQuery("DELETE FROM perfiljugador").executeUpdate();
            em.createNativeQuery("DELETE FROM partida").executeUpdate();
            em.createNativeQuery("DELETE FROM participaciontorneo").executeUpdate();
            em.createNativeQuery("DELETE FROM jugador").executeUpdate();
            em.createNativeQuery("DELETE FROM vehiculo").executeUpdate();
            em.createNativeQuery("DELETE FROM torneo").executeUpdate();
            em.createNativeQuery("DELETE FROM equipo").executeUpdate();
            tx.commit();

            importarCSV(backupDir, "equipo");
            importarCSV(backupDir, "torneo");
            importarCSV(backupDir, "vehiculo");
            importarCSV(backupDir, "jugador");
            importarCSV(backupDir, "perfiljugador");
            importarCSV(backupDir, "participaciontorneo");
            importarCSV(backupDir, "partida");
            importarCSV(backupDir, "inventario");
            importarCSV(backupDir, "estadistica");

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al restaurar backup", e);
        } finally {
            em.close();
            emf.close();
        }
    }

    private static void importarCSV(File dir, String nombreTabla) {
        File file = new File(dir, nombreTabla + ".csv");
        if (!file.exists()) return;

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BD_RL");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            List<String> lines = Files.readAllLines(file.toPath());
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",", -1);
                Object entity = csvToEntity(nombreTabla, parts);
                if (entity != null) em.persist(entity);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            System.err.println("Error importando " + nombreTabla + ": " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }

    private static Object csvToEntity(String tabla, String[] p) {
        try {
            switch (tabla) {
                case "equipo" -> {
                    Equipo eq = new Equipo();
                    if (!p[0].isEmpty()) eq.setEquipoId(Integer.valueOf(p[0]));
                    eq.setNombreEquipo(valor(p, 1));
                    eq.setPais(valor(p, 2));
                    eq.setFechaCreacion(parseDate(valor(p, 3)));
                    return eq;
                }
                case "torneo" -> {
                    Torneo t = new Torneo();
                    if (!p[0].isEmpty()) t.setTorneoId(Integer.valueOf(p[0]));
                    t.setNombre(valor(p, 1));
                    t.setFechaInicio(parseDate(valor(p, 2)));
                    t.setFechaFin(parseDate(valor(p, 3)));
                    t.setOrganizador(valor(p, 4));
                    t.setFormato(valor(p, 5));
                    return t;
                }
                case "vehiculo" -> {
                    Vehiculo v = new Vehiculo();
                    if (!p[0].isEmpty()) v.setVehiculoId(Integer.valueOf(p[0]));
                    v.setNombre(valor(p, 1));
                    v.setTipoVehiculo(valor(p, 2));
                    v.setHitbox(valor(p, 3));
                    return v;
                }
                case "jugador" -> {
                    Jugador j = new Jugador();
                    if (!p[0].isEmpty()) j.setJugadorId(Integer.valueOf(p[0]));
                    if (!p[1].isEmpty()) j.setEquipo(new Equipo(Integer.valueOf(p[1])));
                    j.setNickname(valor(p, 2));
                    j.setEmail(valor(p, 3));
                    j.setPlataforma(valor(p, 4));
                    j.setFechaRegistro(parseDate(valor(p, 5)));
                    return j;
                }
                case "perfiljugador" -> {
                    Perfiljugador pf = new Perfiljugador();
                    if (!p[0].isEmpty()) pf.setPerfilId(Integer.valueOf(p[0]));
                    if (!p[1].isEmpty()) pf.setJugador(new Jugador(Integer.valueOf(p[1])));
                    pf.setRango(valor(p, 2));
                    pf.setRegion(valor(p, 3));
                    pf.setIdioma(valor(p, 4));
                    pf.setRolPreferido(valor(p, 5));
                    return pf;
                }
                case "participaciontorneo" -> {
                    Participaciontorneo pt = new Participaciontorneo();
                    if (!p[0].isEmpty()) pt.setParticipacionId(Integer.valueOf(p[0]));
                    if (!p[1].isEmpty()) pt.setEquipo(new Equipo(Integer.valueOf(p[1])));
                    if (!p[2].isEmpty()) pt.setTorneo(new Torneo(Integer.valueOf(p[2])));
                    pt.setEstado(valor(p, 3));
                    if (!p[4].isEmpty()) pt.setPosicionFinal(Integer.valueOf(p[4]));
                    return pt;
                }
                case "partida" -> {
                    Partida pa = new Partida();
                    if (!p[0].isEmpty()) pa.setPartidaId(Integer.valueOf(p[0]));
                    if (!p[1].isEmpty()) pa.setTorneo(new Torneo(Integer.valueOf(p[1])));
                    if (!p[2].isEmpty()) pa.setEquipoLocal(new Equipo(Integer.valueOf(p[2])));
                    if (!p[3].isEmpty()) pa.setEquipoVisitante(new Equipo(Integer.valueOf(p[3])));
                    pa.setFechaPartida(parseDate(valor(p, 4)));
                    pa.setResultado(valor(p, 5));
                    pa.setMapa(valor(p, 6));
                    return pa;
                }
                case "inventario" -> {
                    Inventario inv = new Inventario();
                    if (!p[0].isEmpty()) inv.setInventarioId(Integer.valueOf(p[0]));
                    if (!p[1].isEmpty()) inv.setJugador(new Jugador(Integer.valueOf(p[1])));
                    inv.setNombreItem(valor(p, 2));
                    inv.setFechaObtencion(parseDate(valor(p, 3)));
                    inv.setEquipado(!p[4].isEmpty() ? Boolean.valueOf(p[4]) : null);
                    inv.setTipoItem(valor(p, 5));
                    inv.setRareza(valor(p, 6));
                    return inv;
                }
                case "estadistica" -> {
                    Estadistica es = new Estadistica();
                    if (!p[0].isEmpty()) es.setEstadisticaId(Integer.valueOf(p[0]));
                    if (!p[1].isEmpty()) es.setJugador(new Jugador(Integer.valueOf(p[1])));
                    if (!p[2].isEmpty()) es.setPartida(new Partida(Integer.valueOf(p[2])));
                    if (!p[3].isEmpty()) es.setVehiculo(new Vehiculo(Integer.valueOf(p[3])));
                    if (!p[4].isEmpty()) es.setGoles(Integer.valueOf(p[4]));
                    if (!p[5].isEmpty()) es.setAsistencias(Integer.valueOf(p[5]));
                    if (!p[6].isEmpty()) es.setParadas(Integer.valueOf(p[6]));
                    if (!p[7].isEmpty()) es.setPuntos(Integer.valueOf(p[7]));
                    return es;
                }
            }
        } catch (Exception e) {
            System.err.println("Error en csvToEntity para " + tabla + ": " + e.getMessage());
        }
        return null;
    }

    private static String valor(String[] arr, int idx) {
        return (idx < arr.length) ? arr[idx] : "";
    }

    private static Date parseDate(String s) {
        if (s == null || s.isEmpty()) return null;
        try {
            return new java.text.SimpleDateFormat("yyyy-MM-dd").parse(s);
        } catch (Exception e) {
            return null;
        }
    }
}
