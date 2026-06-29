package ar.edu.utn.frba.ddsi.climalertasincronismo.services.impl;

import ar.edu.utn.frba.ddsi.climalertasincronismo.dtos.datosClimaticos.DatosClimaticosDTO;
import ar.edu.utn.frba.ddsi.climalertasincronismo.events.AlertaEventPublisher;
import ar.edu.utn.frba.ddsi.climalertasincronismo.mappers.DatosClimaticosMapper;
import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.DatosClimaticos;
import ar.edu.utn.frba.ddsi.climalertasincronismo.models.repositories.ClimaRepository;
import ar.edu.utn.frba.ddsi.climalertasincronismo.services.ClimaService;
import org.springframework.stereotype.Service;

@Service
public class ClimaServiceImpl implements ClimaService {

    private final ClimaRepository climaRepository;
    private final WeatherApiClient weatherApiClient;
    private final DatosClimaticosMapper datosClimaticosMapper;
    private final AlertaEventPublisher alertaEventPublisher;

    public ClimaServiceImpl(ClimaRepository climaRepository, WeatherApiClient weatherApiClient, DatosClimaticosMapper datosClimaticosMapper, AlertaEventPublisher alertaEventPublisher){
        this.climaRepository = climaRepository;
        this.weatherApiClient = weatherApiClient;
        this.datosClimaticosMapper = datosClimaticosMapper;
        this.alertaEventPublisher = alertaEventPublisher;
    }

    public void guardarClimaActual(){
        DatosClimaticosDTO datosClimaticosDTO = this.weatherApiClient.obtenerClima();

        DatosClimaticos datosClimaticos = this.datosClimaticosMapper.mapToDatosClimaticosDominio(datosClimaticosDTO);

        this.climaRepository.save(datosClimaticos);
    }

    public void analizarUltimosDatos(){
        DatosClimaticos ultimosDatosClimaticos = this.climaRepository.findUltimosDatosClimaticos().orElseThrow(() -> new RuntimeException("Datos no encontrados"));

        if(ultimosDatosClimaticos.estaEnAlerta()){
            alertaEventPublisher.publicarAlertaEvent(ultimosDatosClimaticos);
        }

    }

}
