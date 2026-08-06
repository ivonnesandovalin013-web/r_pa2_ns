package ec.com.uce.web.resource;

import java.util.List;

import ec.com.uce.application.service.EstudianteService;
import ec.com.uce.domain.model.Estudiante;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/estudiantes")

public class EstudianteResource {

    @Inject
    private EstudianteService estudianteService;

    @POST
    @Path("/registrar")
    public String registrarEstudiantes(List<Estudiante> lista) {
        return this.estudianteService.registrarLista(lista);
    }

    @GET
    @Path("/{cedula}/materias")
    public Estudiante obtenerMaterias(@PathParam("cedula") String cedula) {
        Estudiante e = this.estudianteService.buscarPorCedula(cedula);
        if (e == null) {
            throw new RuntimeException("Estudiante no encontrado");
        }
        return e;
    }
}