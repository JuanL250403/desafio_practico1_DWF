package sv.edu.udb.desafiopractico1.repository.implementation;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import sv.edu.udb.desafiopractico1.repository.MateriaRepository;
import sv.edu.udb.desafiopractico1.repository.domain.Materia;

import java.util.List;

// implementa interfaz MateriaRepository
@Repository
public class MateriaRepositoryImpl implements MateriaRepository {

    // gestor de entidades
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Materia> listar(){
        // consulta JPQL para listar materias
        final String QUERY = "SELECT m FROM Materia m";

        // ejecucion de consulta y conversion a una listas
        return entityManager.createQuery(QUERY, Materia.class).getResultList();
    }

}
