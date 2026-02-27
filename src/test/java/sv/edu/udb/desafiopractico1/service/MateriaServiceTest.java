package sv.edu.udb.desafiopractico1.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestConstructor;
import sv.edu.udb.desafiopractico1.repository.domain.Materia;
import sv.edu.udb.desafiopractico1.service.implementation.MateriaServiceImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
public class MateriaServiceTest {

    private final MateriaService materiaService;

    public MateriaServiceTest(MateriaService materiaService){
        this.materiaService = materiaService;
    }

    //comprobamos que la lista de materias no sea nula
    @Test
    void solicitar_ListadoDeMaterias_noDeberiaSerNulo(){
        final List<Materia> listaMaterias = materiaService.listar();

        assertNotNull(listaMaterias);
    }

    //comprobamos que el calculo del promedio sea correcto
    @Test
    void solicitarPromedio_deberiSerElEsperado(){
        //calculo realizado a mano
        //promedioEsperado = 46.7 / 5
        final double promedioEsperado = 9.34;

        //obtenemos promedio del servicio
        final double promedioCalculado = materiaService.promedio();

        //verificamos que el promedio sea el esperado
        assertEquals(promedioEsperado, promedioCalculado);
    }
}
