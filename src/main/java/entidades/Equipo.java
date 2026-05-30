package entidades;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "equipo")
@NamedQueries({
    @NamedQuery(name = "Equipo.findAll", query = "SELECT e FROM Equipo e"),
    @NamedQuery(name = "Equipo.findById", query = "SELECT e FROM Equipo e WHERE e.equipoId = :id"),
    @NamedQuery(name = "Equipo.findByNombre", query = "SELECT e FROM Equipo e WHERE e.nombreEquipo = :nombre")})
public class Equipo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "equipo_id")
    private Integer equipoId;
    @Column(name = "nombre_equipo")
    private String nombreEquipo;
    @Column(name = "pais")
    private String pais;
    @Column(name = "fecha_creacion")
    @Temporal(TemporalType.DATE)
    private Date fechaCreacion;

    @OneToMany(mappedBy = "equipo", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Jugador> jugadorCollection;

    @OneToMany(mappedBy = "equipo", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Participaciontorneo> participacionCollection;

    @OneToMany(mappedBy = "equipoLocal", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Partida> partidasLocalCollection;

    @OneToMany(mappedBy = "equipoVisitante", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Partida> partidasVisitanteCollection;

    public Equipo() {
    }

    public Equipo(Integer equipoId) {
        this.equipoId = equipoId;
    }

    public Equipo(String nombreEquipo, String pais, Date fechaCreacion) {
        this.nombreEquipo = nombreEquipo;
        this.pais = pais;
        this.fechaCreacion = fechaCreacion;
        this.jugadorCollection = new ArrayList<>();
        this.participacionCollection = new ArrayList<>();
        this.partidasLocalCollection = new ArrayList<>();
        this.partidasVisitanteCollection = new ArrayList<>();
    }

    public Integer getEquipoId() {
        return equipoId;
    }

    public void setEquipoId(Integer equipoId) {
        this.equipoId = equipoId;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Collection<Jugador> getJugadorCollection() {
        return jugadorCollection;
    }

    public void setJugadorCollection(Collection<Jugador> jugadorCollection) {
        this.jugadorCollection = jugadorCollection;
        for (Jugador j : jugadorCollection) {
            j.setEquipo(this);
        }
    }

    public void addJugador(Jugador jugador) {
        this.jugadorCollection.add(jugador);
        jugador.setEquipo(this);
    }

    public void removeJugador(Jugador jugador) {
        this.jugadorCollection.remove(jugador);
        jugador.setEquipo(null);
    }

    public Collection<Participaciontorneo> getParticipacionCollection() {
        return participacionCollection;
    }

    public void setParticipacionCollection(Collection<Participaciontorneo> participacionCollection) {
        this.participacionCollection = participacionCollection;
        for (Participaciontorneo p : participacionCollection) {
            p.setEquipo(this);
        }
    }

    public void addParticipacion(Participaciontorneo participacion) {
        this.participacionCollection.add(participacion);
        participacion.setEquipo(this);
    }

    public void removeParticipacion(Participaciontorneo participacion) {
        this.participacionCollection.remove(participacion);
        participacion.setEquipo(null);
    }

    public Collection<Partida> getPartidasLocalCollection() {
        return partidasLocalCollection;
    }

    public void setPartidasLocalCollection(Collection<Partida> partidasLocalCollection) {
        this.partidasLocalCollection = partidasLocalCollection;
        for (Partida p : partidasLocalCollection) {
            p.setEquipoLocal(this);
        }
    }

    public Collection<Partida> getPartidasVisitanteCollection() {
        return partidasVisitanteCollection;
    }

    public void setPartidasVisitanteCollection(Collection<Partida> partidasVisitanteCollection) {
        this.partidasVisitanteCollection = partidasVisitanteCollection;
        for (Partida p : partidasVisitanteCollection) {
            p.setEquipoVisitante(this);
        }
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (equipoId != null ? equipoId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Equipo)) {
            return false;
        }
        Equipo other = (Equipo) object;
        return !((this.equipoId == null && other.equipoId != null) || (this.equipoId != null && !this.equipoId.equals(other.equipoId)));
    }

    @Override
    public String toString() {
        return "Equipo{" + "equipoId=" + equipoId + ", nombreEquipo=" + nombreEquipo + ", pais=" + pais + ", fechaCreacion=" + fechaCreacion + '}';
    }
}
