package examen.vidaLaboralreal.model;

import java.time.LocalDateTime;


import examen.vidaLaboralreal.model.enums.Tipo_contrato;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vida_laboral")
public class Vida_Laboral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "persona_id")
    private Persona persona;


    @ManyToOne
    @JoinColumn(name = "trabajo_id")
    private Trabajo trabajo;

    
    @Column(name = "anho_fiscal", nullable = false)
    private LocalDateTime anho_fiscal;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_contrato", nullable = false)
    private Tipo_contrato tipoContrato;
    @Column(name = "salario_bruto_anual", nullable = false)
    private Double salarioBrutoAnual;


    
    public Vida_Laboral() {
    }


    public Vida_Laboral(Long id, Persona persona, Trabajo trabajo, LocalDateTime anho_fiscal,
            Tipo_contrato tipoContrato, Double salarioBrutoAnual) {
        this.id = id;
        this.persona = persona;
        this.trabajo = trabajo;
        this.anho_fiscal = anho_fiscal;
        this.tipoContrato = tipoContrato;
        this.salarioBrutoAnual = salarioBrutoAnual;
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public Persona getPersona() {
        return persona;
    }


    public void setPersona(Persona persona) {
        this.persona = persona;
    }


    public Trabajo getTrabajo() {
        return trabajo;
    }


    public void setTrabajo(Trabajo trabajo) {
        this.trabajo = trabajo;
    }


    public LocalDateTime getAnho_fiscal() {
        return anho_fiscal;
    }



    public void setAnho_fiscal(LocalDateTime anho_fiscal) {
        this.anho_fiscal = anho_fiscal;
    }



    public Tipo_contrato getTipoContrato() {
        return tipoContrato;
    }



    public void setTipoContrato(Tipo_contrato tipoContrato) {
        this.tipoContrato = tipoContrato;
    }



    public Double getSalarioBrutoAnual() {
        return salarioBrutoAnual;
    }



    public void setSalarioBrutoAnual(Double salarioBrutoAnual) {
        this.salarioBrutoAnual = salarioBrutoAnual;
    }


    @Override
    public String toString() {
        return "Vida_Laboral [id=" + id + ", persona=" + persona + ", trabajo=" + trabajo + ", anho_fiscal="
                + anho_fiscal + ", tipoContrato=" + tipoContrato + ", salarioBrutoAnual=" + salarioBrutoAnual + "]";
    }
}