package sv.edu.udb.desafiopractico1.repository;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestConstructor;
import sv.edu.udb.desafiopractico1.repository.domain.Materia;
import sv.edu.udb.desafiopractico1.repository.implementation.MateriaRepositoryImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
public class MateriaRepositoryTest {

    private final MateriaRepository materiaRepository;

    public MateriaRepositoryTest(MateriaRepository materiaRepository){
        this.materiaRepository = materiaRepository;
    }

    //comprobamos que la lista de materias no sea nula
    @Test
    void solicitar_ListadoDeMaterias_noDeberiaSerNulo(){
        final List<Materia> listaMaterias = materiaRepository.listar();

        assertNotNull(listaMaterias);
    }


}
