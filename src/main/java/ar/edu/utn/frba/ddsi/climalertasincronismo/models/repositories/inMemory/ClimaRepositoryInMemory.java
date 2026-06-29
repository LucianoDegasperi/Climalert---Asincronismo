package ar.edu.utn.frba.ddsi.climalertasincronismo.models.repositories.inMemory;

import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.DatosClimaticos;
import ar.edu.utn.frba.ddsi.climalertasincronismo.models.repositories.ClimaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ClimaRepositoryInMemory implements ClimaRepository {
    private final List<DatosClimaticos> baseDeDatosClimaticos = new ArrayList<DatosClimaticos>();


    public void save(DatosClimaticos datosClimaticos){
        baseDeDatosClimaticos.add(datosClimaticos);
    }

    public Optional<DatosClimaticos> findUltimosDatosClimaticos(){
        DatosClimaticos ultimosDatosClimaticos = baseDeDatosClimaticos.getLast();

        return Optional.of(ultimosDatosClimaticos);
    }

}
