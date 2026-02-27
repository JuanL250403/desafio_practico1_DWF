package sv.edu.udb.desafiopractico1.service;

import sv.edu.udb.desafiopractico1.repository.domain.Materia;

import java.util.List;

public interface MateriaService {
    // listar materias
    List<Materia> listar();

    // calcular promedio
    double promedio();
}
