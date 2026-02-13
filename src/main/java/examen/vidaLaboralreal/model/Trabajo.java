package examen.vidaLaboralreal.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "trabajos")
public class Trabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_puesto", nullable = false)
    private String nombrePuesto;
    @Column(name = "sector", nullable = false)
    private String sector;


    @OneToMany(mappedBy = "trabajo_id", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vida_Laboral> vida_laboral;


    public Trabajo() {
    }


    public Trabajo(Long id, String nombrePuesto, String sector) {
        this.id = id;
        this.nombrePuesto = nombrePuesto;
        this.sector = sector;
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getNombrePuesto() {
        return nombrePuesto;
    }


    public void setNombrePuesto(String nombrePuesto) {
        this.nombrePuesto = nombrePuesto;
    }


    public String getSector() {
        return sector;
    }


    public void setSector(String sector) {
        this.sector = sector;
    }


    @Override
    public String toString() {
        return "Trabajo [id=" + id + ", nombrePuesto=" + nombrePuesto + ", sector=" + sector + "]";
    }   
}