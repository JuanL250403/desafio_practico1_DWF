package sv.edu.udb.desafiopractico1.service.implementation;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import sv.edu.udb.desafiopractico1.repository.MateriaRepository;
import sv.edu.udb.desafiopractico1.repository.domain.Materia;
import sv.edu.udb.desafiopractico1.repository.implementation.MateriaRepositoryImpl;
import sv.edu.udb.desafiopractico1.service.MateriaService;

import java.util.List;

@Service
public class MateriaServiceImpl implements MateriaService {

    private final MateriaRepository materiaRepository;

    // inyeccion de dependencias por contructor de MateriaRepository
    public MateriaServiceImpl(MateriaRepository materiaRepository){
        this.materiaRepository = materiaRepository;
    }

    //uso de MateriaRepository para listar materias
    @Override
    public List<Materia> listar(){
        return materiaRepository.listar();
    }

    // uso de MateriaRepository para obtener notas
    // aplicando lógica de negocio
    @Override
    public double promedio (){
        List<Materia> materias = materiaRepository.listar();

        double notasTotal = 0;

        //cantidad de materias
        int materiasCiclo = materias.size();

        //sumatoria, total de notas
        for (Materia materia: materias){
            notasTotal += materia.getNota();
        }

        //calculo de promedio
        //siendo el promedio el total de notas entre la cantidad de materias
        double promedio = notasTotal / materiasCiclo;

        return promedio;
    }
}
