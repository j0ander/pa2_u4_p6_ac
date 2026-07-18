package ec.edu.uce.pa.web.resource;

import ec.edu.uce.pa.application.service.TransferenciaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/transferencia")
public class RecursoTransferencia {
    @Inject
    private TransferenciaService transferenciaService;
    @Path("/realizarTransferencia")
    @POST
    public String realizarTransferencia(TransferenciaResource resource){
        //no necesariamente debe estar una entidad, pued estae un objeto resource (llamada fachada)
        return this.transferenciaService.realizarTransferencia(resource.getCuentaOrigen(), resource.getCuentaDestino(), resource.getMonto());
    }
    @Path("/realizarTransferenciaReactiva")
    @POST
    public String realizarTransferenciaReactiva(TransferenciaResource resource){
        //no necesariamente debe estar una entidad, pued estae un objeto resource (llamada fachada)
        return this.transferenciaService.realizarTransferenciaReactiva(resource.getCuentaOrigen(), resource.getCuentaDestino(), resource.getMonto());
    }
}
