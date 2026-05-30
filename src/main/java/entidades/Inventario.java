package entidades;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "inventario")
@NamedQueries({
    @NamedQuery(name = "Inventario.findAll", query = "SELECT i FROM Inventario i"),
    @NamedQuery(name = "Inventario.findById", query = "SELECT i FROM Inventario i WHERE i.inventarioId = :id")})
public class Inventario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "inventario_id")
    private Integer inventarioId;
    @Column(name = "nombre_item")
    private String nombreItem;
    @Column(name = "fecha_obtencion")
    @Temporal(TemporalType.DATE)
    private Date fechaObtencion;
    @Column(name = "equipado")
    private Boolean equipado;
    @Column(name = "tipo_item")
    private String tipoItem;
    @Column(name = "rareza")
    private String rareza;

    @JoinColumn(name = "jugador_id", referencedColumnName = "jugador_id")
    @ManyToOne
    private Jugador jugador;

    public Inventario() {
    }

    public Inventario(Integer inventarioId) {
        this.inventarioId = inventarioId;
    }

    public Inventario(String nombreItem, Date fechaObtencion, Boolean equipado, String tipoItem, String rareza, Jugador jugador) {
        this.nombreItem = nombreItem;
        this.fechaObtencion = fechaObtencion;
        this.equipado = equipado;
        this.tipoItem = tipoItem;
        this.rareza = rareza;
        this.jugador = jugador;
    }

    public Integer getInventarioId() {
        return inventarioId;
    }

    public void setInventarioId(Integer inventarioId) {
        this.inventarioId = inventarioId;
    }

    public String getNombreItem() {
        return nombreItem;
    }

    public void setNombreItem(String nombreItem) {
        this.nombreItem = nombreItem;
    }

    public Date getFechaObtencion() {
        return fechaObtencion;
    }

    public void setFechaObtencion(Date fechaObtencion) {
        this.fechaObtencion = fechaObtencion;
    }

    public Boolean getEquipado() {
        return equipado;
    }

    public void setEquipado(Boolean equipado) {
        this.equipado = equipado;
    }

    public String getTipoItem() {
        return tipoItem;
    }

    public void setTipoItem(String tipoItem) {
        this.tipoItem = tipoItem;
    }

    public String getRareza() {
        return rareza;
    }

    public void setRareza(String rareza) {
        this.rareza = rareza;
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
        hash += (inventarioId != null ? inventarioId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Inventario)) {
            return false;
        }
        Inventario other = (Inventario) object;
        return !((this.inventarioId == null && other.inventarioId != null) || (this.inventarioId != null && !this.inventarioId.equals(other.inventarioId)));
    }

    @Override
    public String toString() {
        return "Inventario{" + "inventarioId=" + inventarioId + ", nombreItem=" + nombreItem + ", fechaObtencion=" + fechaObtencion + ", equipado=" + equipado + ", tipoItem=" + tipoItem + ", rareza=" + rareza + '}';
    }
}
