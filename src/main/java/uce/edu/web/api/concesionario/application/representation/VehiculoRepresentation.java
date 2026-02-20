package uce.edu.web.api.concesionario.application.representation;
import java.time.LocalDate;
import java.util.List;

public class VehiculoRepresentation {

    public Integer id;
    public String marca;
    public String modelo;
    public String chasis;
    public LocalDate fechaFabricacion;
    public LocalDate fechaMatricula;

    public List<LinkDTO> links;

}
