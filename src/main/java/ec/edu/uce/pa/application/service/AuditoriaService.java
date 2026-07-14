package ec.edu.uce.pa.application.service;

import ec.edu.uce.pa.domain.model.Auditoria;
import ec.edu.uce.pa.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AuditoriaService {
    @Inject
    private AuditoriaRepository auditoriaRepository;

    public void guardar(Auditoria auditoria) {
        this.auditoriaRepository.crear(auditoria);
    }
}
