package entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "participaciontorneo")
@NamedQueries({
    @NamedQuery(name = "Participaciontorneo.findAll", query = "SELECT p FROM Participaciontorneo p"),
    @NamedQuery(name = "Participaciontorneo.findById", query = "SELECT p FROM Participaciontorneo p WHERE p.participacionId = :id")})
public class Participaciontorneo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "participacion_id")
    private Integer participacionId;
    @Column(name = "estado")
    private String estado;
    @Column(name = "posicion_final")
    private Integer posicionFinal;

    @JoinColumn(name = "equipo_id", referencedColumnName = "equipo_id")
    @ManyToOne
    private Equipo equipo;

    @JoinColumn(name = "torneo_id", referencedColumnName = "torneo_id")
    @ManyToOne
    private Torneo torneo;

    public Participaciontorneo() {
    }

    public Participaciontorneo(Integer participacionId) {
        this.participacionId = participacionId;
    }

    public Participaciontorneo(String estado, Integer posicionFinal, Equipo equipo, Torneo torneo) {
        this.estado = estado;
        this.posicionFinal = posicionFinal;
        this.equipo = equipo;
        this.torneo = torneo;
    }

    public Integer getParticipacionId() {
        return participacionId;
    }

    public void setParticipacionId(Integer participacionId) {
        this.participacionId = participacionId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getPosicionFinal() {
        return posicionFinal;
    }

    public void setPosicionFinal(Integer posicionFinal) {
        this.posicionFinal = posicionFinal;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public Torneo getTorneo() {
        return torneo;
    }

    public void setTorneo(Torneo torneo) {
        this.torneo = torneo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (participacionId != null ? participacionId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Participaciontorneo)) {
            return false;
        }
        Participaciontorneo other = (Participaciontorneo) object;
        return !((this.participacionId == null && other.participacionId != null) || (this.participacionId != null && !this.participacionId.equals(other.participacionId)));
    }

    @Override
    public String toString() {
        return "Participaciontorneo{" + "participacionId=" + participacionId + ", estado=" + estado + ", posicionFinal=" + posicionFinal + '}';
    }
}
