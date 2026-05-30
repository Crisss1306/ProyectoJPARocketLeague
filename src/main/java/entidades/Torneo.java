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
@Table(name = "torneo")
@NamedQueries({
    @NamedQuery(name = "Torneo.findAll", query = "SELECT t FROM Torneo t"),
    @NamedQuery(name = "Torneo.findById", query = "SELECT t FROM Torneo t WHERE t.torneoId = :id")})
public class Torneo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "torneo_id")
    private Integer torneoId;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
    @Column(name = "organizador")
    private String organizador;
    @Column(name = "formato")
    private String formato;

    @OneToMany(mappedBy = "torneo", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Participaciontorneo> participacionCollection;

    @OneToMany(mappedBy = "torneo", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Partida> partidaCollection;

    public Torneo() {
    }

    public Torneo(Integer torneoId) {
        this.torneoId = torneoId;
    }

    public Torneo(String nombre, Date fechaInicio, Date fechaFin, String organizador, String formato) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.organizador = organizador;
        this.formato = formato;
        this.participacionCollection = new ArrayList<>();
        this.partidaCollection = new ArrayList<>();
    }

    public Integer getTorneoId() {
        return torneoId;
    }

    public void setTorneoId(Integer torneoId) {
        this.torneoId = torneoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getOrganizador() {
        return organizador;
    }

    public void setOrganizador(String organizador) {
        this.organizador = organizador;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public Collection<Participaciontorneo> getParticipacionCollection() {
        return participacionCollection;
    }

    public void setParticipacionCollection(Collection<Participaciontorneo> participacionCollection) {
        this.participacionCollection = participacionCollection;
        for (Participaciontorneo p : participacionCollection) {
            p.setTorneo(this);
        }
    }

    public Collection<Partida> getPartidaCollection() {
        return partidaCollection;
    }

    public void setPartidaCollection(Collection<Partida> partidaCollection) {
        this.partidaCollection = partidaCollection;
        for (Partida p : partidaCollection) {
            p.setTorneo(this);
        }
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (torneoId != null ? torneoId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Torneo)) {
            return false;
        }
        Torneo other = (Torneo) object;
        return !((this.torneoId == null && other.torneoId != null) || (this.torneoId != null && !this.torneoId.equals(other.torneoId)));
    }

    @Override
    public String toString() {
        return "Torneo{" + "torneoId=" + torneoId + ", nombre=" + nombre + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", organizador=" + organizador + ", formato=" + formato + '}';
    }
}
