package ar.edu.utn.frba.ddsi.climalertasincronismo.schedulers;

import ar.edu.utn.frba.ddsi.climalertasincronismo.services.ClimaService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaScheduler {

    private final ClimaService climaService;

    public ClimaScheduler(ClimaService climaService) {
        this.climaService = climaService;
    }

    //ya que el analisis de datos se ejecutan cada 1 min y se guardan cada 5,
    //con esto cargamos los datos por primera vez para que no tire error, por eso lo decidí poner
    @EventListener(ApplicationReadyEvent.class)
    public void cargarDatosIniciales() {
        climaService.guardarClimaActual();
    }

    @Scheduled(cron = "0 */5 * * * *")
    public void obtenerYAlmacenarDatosClimaticosActuales(){
        climaService.guardarClimaActual();
    }

    @Scheduled(cron = "0 * * * * *")
    public void analizarDatosClimaticos(){
        climaService.analizarUltimosDatos();
    }
}
