package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Materia;
import ec.com.uce.infraestructure.repository.MateriaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MateriaService {

    @Inject
    private MateriaRepositoryImpl materiaRepository;

    @Transactional
    public void guardar(Materia materia) {
        this.materiaRepository.persist(materia);
    }

    public String registrarLista(List<Materia> lista) {
        long inicio = System.currentTimeMillis();
        int total = lista.size();
        String tipo;

        if (total <= 10) {
            tipo = "SECUENCIAL";
            for (Materia m : lista) {
                this.guardar(m);
            }
        } else {
            tipo = "PARALELO";
            lista.parallelStream().forEach(m -> this.guardar(m));
        }

        long fin = System.currentTimeMillis();
        return "Registros procesados: " + total + 
            ", Tipo: " + tipo + 
            ", Tiempo de ejecución: " + (fin - inicio) + " ms";
    }

    public Materia buscarPorCodigo(String codigo) {
        return this.materiaRepository.buscarPorCodigo(codigo);
    }
}