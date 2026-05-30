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
@Table(name = "estadistica")
@NamedQueries({
    @NamedQuery(name = "Estadistica.findAll", query = "SELECT e FROM Estadistica e"),
    @NamedQuery(name = "Estadistica.findById", query = "SELECT e FROM Estadistica e WHERE e.estadisticaId = :id")})
public class Estadistica implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "estadistica_id")
    private Integer estadisticaId;
    @Column(name = "goles")
    private Integer goles;
    @Column(name = "asistencias")
    private Integer asistencias;
    @Column(name = "paradas")
    private Integer paradas;
    @Column(name = "puntos")
    private Integer puntos;

    @JoinColumn(name = "jugador_id", referencedColumnName = "jugador_id")
    @ManyToOne
    private Jugador jugador;

    @JoinColumn(name = "partida_id", referencedColumnName = "partida_id")
    @ManyToOne
    private Partida partida;

    @JoinColumn(name = "vehiculo_id", referencedColumnName = "vehiculo_id")
    @ManyToOne
    private Vehiculo vehiculo;

    public Estadistica() {
    }

    public Estadistica(Integer estadisticaId) {
        this.estadisticaId = estadisticaId;
    }

    public Estadistica(Integer goles, Integer asistencias, Integer paradas, Integer puntos, Jugador jugador, Partida partida, Vehiculo vehiculo) {
        this.goles = goles;
        this.asistencias = asistencias;
        this.paradas = paradas;
        this.puntos = puntos;
        this.jugador = jugador;
        this.partida = partida;
        this.vehiculo = vehiculo;
    }

    public Integer getEstadisticaId() {
        return estadisticaId;
    }

    public void setEstadisticaId(Integer estadisticaId) {
        this.estadisticaId = estadisticaId;
    }

    public Integer getGoles() {
        return goles;
    }

    public void setGoles(Integer goles) {
        this.goles = goles;
    }

    public Integer getAsistencias() {
        return asistencias;
    }

    public void setAsistencias(Integer asistencias) {
        this.asistencias = asistencias;
    }

    public Integer getParadas() {
        return paradas;
    }

    public void setParadas(Integer paradas) {
        this.paradas = paradas;
    }

    public Integer getPuntos() {
        return puntos;
    }

    public void setPuntos(Integer puntos) {
        this.puntos = puntos;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public Partida getPartida() {
        return partida;
    }

    public void setPartida(Partida partida) {
        this.partida = partida;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (estadisticaId != null ? estadisticaId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Estadistica)) {
            return false;
        }
        Estadistica other = (Estadistica) object;
        return !((this.estadisticaId == null && other.estadisticaId != null) || (this.estadisticaId != null && !this.estadisticaId.equals(other.estadisticaId)));
    }

    @Override
    public String toString() {
        return "Estadistica{" + "estadisticaId=" + estadisticaId + ", goles=" + goles + ", asistencias=" + asistencias + ", paradas=" + paradas + ", puntos=" + puntos + '}';
    }
}
