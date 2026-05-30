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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "partida")
@NamedQueries({
    @NamedQuery(name = "Partida.findAll", query = "SELECT p FROM Partida p"),
    @NamedQuery(name = "Partida.findById", query = "SELECT p FROM Partida p WHERE p.partidaId = :id")})
public class Partida implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "partida_id")
    private Integer partidaId;
    @Column(name = "fecha_partida")
    @Temporal(TemporalType.DATE)
    private Date fechaPartida;
    @Column(name = "resultado")
    private String resultado;
    @Column(name = "mapa")
    private String mapa;

    @JoinColumn(name = "torneo_id", referencedColumnName = "torneo_id")
    @ManyToOne
    private Torneo torneo;

    @JoinColumn(name = "equipo_local_id", referencedColumnName = "equipo_id")
    @ManyToOne
    private Equipo equipoLocal;

    @JoinColumn(name = "equipo_visitante_id", referencedColumnName = "equipo_id")
    @ManyToOne
    private Equipo equipoVisitante;

    @OneToMany(mappedBy = "partida", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Estadistica> estadisticaCollection;

    public Partida() {
    }

    public Partida(Integer partidaId) {
        this.partidaId = partidaId;
    }

    public Partida(Date fechaPartida, String resultado, String mapa, Torneo torneo, Equipo equipoLocal, Equipo equipoVisitante) {
        this.fechaPartida = fechaPartida;
        this.resultado = resultado;
        this.mapa = mapa;
        this.torneo = torneo;
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.estadisticaCollection = new ArrayList<>();
    }

    public Integer getPartidaId() {
        return partidaId;
    }

    public void setPartidaId(Integer partidaId) {
        this.partidaId = partidaId;
    }

    public Date getFechaPartida() {
        return fechaPartida;
    }

    public void setFechaPartida(Date fechaPartida) {
        this.fechaPartida = fechaPartida;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getMapa() {
        return mapa;
    }

    public void setMapa(String mapa) {
        this.mapa = mapa;
    }

    public Torneo getTorneo() {
        return torneo;
    }

    public void setTorneo(Torneo torneo) {
        this.torneo = torneo;
    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public void setEquipoLocal(Equipo equipoLocal) {
        this.equipoLocal = equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public void setEquipoVisitante(Equipo equipoVisitante) {
        this.equipoVisitante = equipoVisitante;
    }

    public Collection<Estadistica> getEstadisticaCollection() {
        return estadisticaCollection;
    }

    public void setEstadisticaCollection(Collection<Estadistica> estadisticaCollection) {
        this.estadisticaCollection = estadisticaCollection;
        for (Estadistica e : estadisticaCollection) {
            e.setPartida(this);
        }
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (partidaId != null ? partidaId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Partida)) {
            return false;
        }
        Partida other = (Partida) object;
        return !((this.partidaId == null && other.partidaId != null) || (this.partidaId != null && !this.partidaId.equals(other.partidaId)));
    }

    @Override
    public String toString() {
        return "Partida{" + "partidaId=" + partidaId + ", fechaPartida=" + fechaPartida + ", resultado=" + resultado + ", mapa=" + mapa + '}';
    }
}
