package ec.edu.uce.pa.application.service;

import java.util.List;

import ec.edu.uce.pa.domain.model.Reporte;
import ec.edu.uce.pa.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

   @Inject
   private ReporteRepositoryImpl impl;

   public List<Reporte> buscarTodos() {
      return  (List<Reporte>) this.impl.findAll();
   }

   public Reporte buscarPorId(Integer id) {
      return this.impl.findById(id);
   }

   public void guardar(Reporte reporte) {
      this.impl.persist(reporte);
   }

   public void actualizar(Reporte reporte, Integer id) {
      Reporte reporteBase = this.buscarPorId(id);
      reporteBase.setAutor(reporte.getAutor());
      reporteBase.setFechaCreacion(reporte.getFechaCreacion());
      reporteBase.setFormato(reporte.getFormato());
      reporteBase.setTitulo(reporte.getTitulo());

      // no hace falta un update
   }

  /*  public void actualizar2(Reporte reporte) {
      Reporte reporteBase = this.buscarPorId(reporte.getId());

   } */

   public void eliminar(Integer id) {
      this.impl.delete(buscarPorId(id));
   }

}
