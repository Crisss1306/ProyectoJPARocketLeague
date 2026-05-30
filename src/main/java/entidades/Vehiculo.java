package entidades;

import java.io.Serializable;
import java.util.Collection;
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

@Entity
@Table(name = "vehiculo")
@NamedQueries({
    @NamedQuery(name = "Vehiculo.findAll", query = "SELECT v FROM Vehiculo v"),
    @NamedQuery(name = "Vehiculo.findById", query = "SELECT v FROM Vehiculo v WHERE v.vehiculoId = :id")})
public class Vehiculo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "vehiculo_id")
    private Integer vehiculoId;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "tipo_vehiculo")
    private String tipoVehiculo;
    @Column(name = "hitbox")
    private String hitbox;

    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.PERSIST)
    private Collection<Estadistica> estadisticaCollection;

    public Vehiculo() {
    }

    public Vehiculo(Integer vehiculoId) {
        this.vehiculoId = vehiculoId;
    }

    public Vehiculo(String nombre, String tipoVehiculo, String hitbox) {
        this.nombre = nombre;
        this.tipoVehiculo = tipoVehiculo;
        this.hitbox = hitbox;
    }

    public Integer getVehiculoId() {
        return vehiculoId;
    }

    public void setVehiculoId(Integer vehiculoId) {
        this.vehiculoId = vehiculoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public String getHitbox() {
        return hitbox;
    }

    public void setHitbox(String hitbox) {
        this.hitbox = hitbox;
    }

    public Collection<Estadistica> getEstadisticaCollection() {
        return estadisticaCollection;
    }

    public void setEstadisticaCollection(Collection<Estadistica> estadisticaCollection) {
        this.estadisticaCollection = estadisticaCollection;
        for (Estadistica e : estadisticaCollection) {
            e.setVehiculo(this);
        }
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (vehiculoId != null ? vehiculoId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Vehiculo)) {
            return false;
        }
        Vehiculo other = (Vehiculo) object;
        return !((this.vehiculoId == null && other.vehiculoId != null) || (this.vehiculoId != null && !this.vehiculoId.equals(other.vehiculoId)));
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "vehiculoId=" + vehiculoId + ", nombre=" + nombre + ", tipoVehiculo=" + tipoVehiculo + ", hitbox=" + hitbox + '}';
    }
}
