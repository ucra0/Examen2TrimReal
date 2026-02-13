package examen.vidaLaboralreal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import examen.vidaLaboralreal.model.Vida_Laboral;
import examen.vidaLaboralreal.model.enums.Tipo_contrato;


public interface Vida_LaboralRepository extends JpaRepository <Vida_Laboral, Long> {

    List<Vida_Laboral> findByTipoContrato(Tipo_contrato tipoContrato);


}