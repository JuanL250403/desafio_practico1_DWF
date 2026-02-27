package sv.edu.udb.desafiopractico1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sv.edu.udb.desafiopractico1.repository.domain.Materia;
import sv.edu.udb.desafiopractico1.service.MateriaService;

import java.util.List;

@RestController
@RequestMapping("/api/materias")
public class MateriaController {

    public final MateriaService materiaService;

    //inyeccion de dependencias por constructor de MateriaService
    public MateriaController(MateriaService materiaService){
        this.materiaService = materiaService;
    }

    //devolviendo el listado de materias proporcionado por el servicio
    @GetMapping
    public List<Materia> listarMaterias(){
        return materiaService.listar();
    }

    //devolviendo el promedio de notas calculado y proporcionado por el servicio
    @GetMapping("/promedio")
    public double promedioMaterias(){
        return materiaService.promedio();
    }
}
