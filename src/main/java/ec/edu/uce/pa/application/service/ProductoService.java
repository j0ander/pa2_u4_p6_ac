package ec.edu.uce.pa.application.service;

import java.util.List;

import ec.edu.uce.pa.application.service.interceptors.Auditar;
import ec.edu.uce.pa.domain.model.Producto;
import ec.edu.uce.pa.infraestructure.repository.ProductoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepositoryImpl productoRepositoryImpl;

    public List<Producto> buscarTodos() {
        return (List<Producto>) this.productoRepositoryImpl.findAll();
    }

    public Producto buscarPorId(Integer id) {
        return this.productoRepositoryImpl.findById(id);
    }

    public void guardar(Producto producto) {
        this.productoRepositoryImpl.persist(producto);
    }

    public void actualizar(Producto producto, Integer id) {
        Producto productoBase = this.buscarPorId(id);
        productoBase.setNombre(producto.getNombre());
        productoBase.setPrecio(producto.getPrecio());
        productoBase.setStock(producto.getStock());
        productoBase.setCategoria(producto.getCategoria());
        productoBase.setCodigoBarras(producto.getCodigoBarras());
    }

    public void eliminar(Integer id) {
        this.productoRepositoryImpl.delete(buscarPorId(id));
    }

}