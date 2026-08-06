package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.infraestructure.repository.EstudianteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepository;

    @Transactional
    public void guardar(Estudiante estudiante) {
        this.estudianteRepository.persist(estudiante);
    }

    public String registrarLista(List<Estudiante> lista) {
        long inicio = System.currentTimeMillis();
        int total = lista.size();
        String tipo;

        if (total <= 10) {
            tipo = "SECUENCIAL";
            for (Estudiante e : lista) {
                this.guardar(e);
            }
        } else {
            tipo = "PARALELO";
            lista.parallelStream().forEach(e -> this.guardar(e));
        }

        long fin = System.currentTimeMillis();
        return "Registros procesados: " + total + 
            ", Tipo: " + tipo + 
            ", Tiempo de ejecución: " + (fin - inicio) + " ms";
    }

    public Estudiante buscarPorCedula(String cedula) {
        return this.estudianteRepository.buscarPorCedula(cedula);
    }
}