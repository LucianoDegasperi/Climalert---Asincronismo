package ar.edu.utn.frba.ddsi.climalertasincronismo.models.repositories;

import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.DatosClimaticos;

import java.util.Optional;

public interface ClimaRepository {
    public void save(DatosClimaticos datosClimaticos);

    public Optional<DatosClimaticos> findUltimosDatosClimaticos();
}
