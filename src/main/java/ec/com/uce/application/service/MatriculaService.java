package ec.com.uce.application.service;

import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.domain.model.Materia;
import ec.com.uce.infraestructure.repository.EstudianteRepositoryImpl;
import ec.com.uce.infraestructure.repository.MateriaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MatriculaService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepository;

    @Inject
    private MateriaRepositoryImpl materiaRepository;

    @Transactional
    public String matricular(String cedula, String codigoMateria) {
        Estudiante estudiante = this.estudianteRepository.buscarPorCedula(cedula);
        if (estudiante == null) {
            return "Error: Estudiante no encontrado con cédula: " + cedula;
        }

        Materia materia = this.materiaRepository.buscarPorCodigo(codigoMateria);
        if (materia == null) {
            return "Error: Materia no encontrada con código: " + codigoMateria;
        }

        estudiante.getMaterias().add(materia);
        materia.getEstudiantes().add(estudiante);


        return "Matrícula exitosa: " + estudiante.getNombre() + " " + estudiante.getApellido() +
               " -> " + materia.getNombre();
    }
}