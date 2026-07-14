package ec.edu.uce.pa.web.resource;

import ec.edu.uce.pa.application.service.ReporteService;
import ec.edu.uce.pa.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;

@Path("/reportes")
public class ReporteResource {
    @Inject
    private ReporteService reporteService;

    public Reporte buscarPorId(Integer id) {
        return this.reporteService.buscarPorId(id);
    }
}
