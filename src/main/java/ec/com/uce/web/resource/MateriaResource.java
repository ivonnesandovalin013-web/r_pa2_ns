package ec.com.uce.web.resource;

import java.util.List;

import ec.com.uce.application.service.MateriaService;
import ec.com.uce.domain.model.Materia;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/materias")
public class MateriaResource {

    @Inject
    private MateriaService materiaService;

    @POST
    @Path("/registrar")
    public String registrarMaterias(List<Materia> lista) {
        return this.materiaService.registrarLista(lista);
    }

    @GET
    @Path("/{codigo}/estudiantes")
    public Materia obtenerEstudiantes(@PathParam("codigo") String codigo) {
        Materia m = this.materiaService.buscarPorCodigo(codigo);
        if (m == null) {
            throw new RuntimeException("Materia no encontrada");
        }
        return m;
    }
}