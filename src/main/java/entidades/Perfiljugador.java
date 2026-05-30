package entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "perfiljugador")
@NamedQueries({
    @NamedQuery(name = "Perfiljugador.findAll", query = "SELECT p FROM Perfiljugador p"),
    @NamedQuery(name = "Perfiljugador.findById", query = "SELECT p FROM Perfiljugador p WHERE p.perfilId = :id")})
public class Perfiljugador implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "perfil_id")
    private Integer perfilId;
    @Column(name = "rango")
    private String rango;
    @Column(name = "region")
    private String region;
    @Column(name = "idioma")
    private String idioma;
    @Column(name = "rol_preferido")
    private String rolPreferido;

    @JoinColumn(name = "jugador_id", referencedColumnName = "jugador_id")
    @OneToOne
    private Jugador jugador;

    public Perfiljugador() {
    }

    public Perfiljugador(Integer perfilId) {
        this.perfilId = perfilId;
    }

    public Perfiljugador(String rango, String region, String idioma, String rolPreferido, Jugador jugador) {
        this.rango = rango;
        this.region = region;
        this.idioma = idioma;
        this.rolPreferido = rolPreferido;
        this.jugador = jugador;
    }

    public Integer getPerfilId() {
        return perfilId;
    }

    public void setPerfilId(Integer perfilId) {
        this.perfilId = perfilId;
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getRolPreferido() {
        return rolPreferido;
    }

    public void setRolPreferido(String rolPreferido) {
        this.rolPreferido = rolPreferido;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (perfilId != null ? perfilId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Perfiljugador)) {
            return false;
        }
        Perfiljugador other = (Perfiljugador) object;
        return !((this.perfilId == null && other.perfilId != null) || (this.perfilId != null && !this.perfilId.equals(other.perfilId)));
    }

    @Override
    public String toString() {
        return "Perfiljugador{" + "perfilId=" + perfilId + ", rango=" + rango + ", region=" + region + ", idioma=" + idioma + ", rolPreferido=" + rolPreferido + '}';
    }
}
