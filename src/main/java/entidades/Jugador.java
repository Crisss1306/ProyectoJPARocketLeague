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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "jugador")
@NamedQueries({
    @NamedQuery(name = "Jugador.findAll", query = "SELECT j FROM Jugador j"),
    @NamedQuery(name = "Jugador.findById", query = "SELECT j FROM Jugador j WHERE j.jugadorId = :id"),
    @NamedQuery(name = "Jugador.findByNickname", query = "SELECT j FROM Jugador j WHERE j.nickname = :nickname")})
public class Jugador implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "jugador_id")
    private Integer jugadorId;
    @Column(name = "nickname")
    private String nickname;
    @Column(name = "email")
    private String email;
    @Column(name = "plataforma")
    private String plataforma;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistro;

    @JoinColumn(name = "equipo_id", referencedColumnName = "equipo_id")
    @ManyToOne
    private Equipo equipo;

    @OneToOne(mappedBy = "jugador", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Perfiljugador perfil;

    @OneToMany(mappedBy = "jugador", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Inventario> inventarioCollection;

    @OneToMany(mappedBy = "jugador", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Estadistica> estadisticaCollection;

    public Jugador() {
    }

    public Jugador(Integer jugadorId) {
        this.jugadorId = jugadorId;
    }

    public Jugador(String nickname, String email, String plataforma, Date fechaRegistro, Equipo equipo) {
        this.nickname = nickname;
        this.email = email;
        this.plataforma = plataforma;
        this.fechaRegistro = fechaRegistro;
        this.equipo = equipo;
        this.inventarioCollection = new ArrayList<>();
        this.estadisticaCollection = new ArrayList<>();
    }

    public Integer getJugadorId() {
        return jugadorId;
    }

    public void setJugadorId(Integer jugadorId) {
        this.jugadorId = jugadorId;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public Perfiljugador getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfiljugador perfil) {
        this.perfil = perfil;
        if (perfil != null) {
            perfil.setJugador(this);
        }
    }

    public Collection<Inventario> getInventarioCollection() {
        return inventarioCollection;
    }

    public void setInventarioCollection(Collection<Inventario> inventarioCollection) {
        this.inventarioCollection = inventarioCollection;
        for (Inventario i : inventarioCollection) {
            i.setJugador(this);
        }
    }

    public void addInventario(Inventario inventario) {
        this.inventarioCollection.add(inventario);
        inventario.setJugador(this);
    }

    public void removeInventario(Inventario inventario) {
        this.inventarioCollection.remove(inventario);
        inventario.setJugador(null);
    }

    public Collection<Estadistica> getEstadisticaCollection() {
        return estadisticaCollection;
    }

    public void setEstadisticaCollection(Collection<Estadistica> estadisticaCollection) {
        this.estadisticaCollection = estadisticaCollection;
        for (Estadistica e : estadisticaCollection) {
            e.setJugador(this);
        }
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (jugadorId != null ? jugadorId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Jugador)) {
            return false;
        }
        Jugador other = (Jugador) object;
        return !((this.jugadorId == null && other.jugadorId != null) || (this.jugadorId != null && !this.jugadorId.equals(other.jugadorId)));
    }

    @Override
    public String toString() {
        return "Jugador{" + "jugadorId=" + jugadorId + ", nickname=" + nickname + ", email=" + email + ", plataforma=" + plataforma + ", fechaRegistro=" + fechaRegistro + '}';
    }
}
