package ec.edu.uce.pa.infraestructure.repository;

import ec.edu.uce.pa.domain.model.Auditoria;
import ec.edu.uce.pa.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository{
    @Inject
    private EntityManager entityManager;
    @Override
    public void crear(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }

}
