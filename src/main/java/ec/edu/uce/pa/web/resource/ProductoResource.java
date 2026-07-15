package ec.edu.uce.pa.web.resource;

import ec.edu.uce.pa.application.service.ProductoService;
import ec.edu.uce.pa.domain.model.Producto;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;

@Path("/producto")
public class ProductoResource {
    @Inject
    private ProductoService productoService;

    public Producto  buscarPorId(Integer id){
        return this.productoService.buscarPorId(id);
    }
}
