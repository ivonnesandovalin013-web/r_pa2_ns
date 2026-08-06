package ec.com.uce.web.resource;

import ec.com.uce.application.service.MatriculaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/matriculas")

public class MatriculaResource {

    @Inject
    private MatriculaService matriculaService;

    @POST
    @Path("/registrar")
    public String matricular(MatriculaRequest request) {
        return this.matriculaService.matricular(request.getCedula(), request.getCodigoMateria());
    }

    public static class MatriculaRequest {
        private String cedula;
        private String codigoMateria;
        
        public String getCedula() {
            return cedula;
        }
        public void setCedula(String cedula) {
            this.cedula = cedula;
        }
        public String getCodigoMateria() {
            return codigoMateria;
        }
        public void setCodigoMateria(String codigoMateria) {
            this.codigoMateria = codigoMateria;
        }


        
    }
}