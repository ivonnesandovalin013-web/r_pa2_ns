package ec.com.uce.infraestructure.repository;


import ec.com.uce.domain.model.Estudiante;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteRepositoryImpl implements PanacheRepositoryBase<Estudiante, Integer> {

    public Estudiante buscarPorCedula(String cedula) {
        return find("cedula", cedula).firstResult();
    }
}