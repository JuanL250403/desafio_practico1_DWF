package sv.edu.udb.desafiopractico1.repository;

import sv.edu.udb.desafiopractico1.repository.domain.Materia;

import java.util.List;

public interface MateriaRepository {
    // listar materias
    List<Materia> listar();
}
