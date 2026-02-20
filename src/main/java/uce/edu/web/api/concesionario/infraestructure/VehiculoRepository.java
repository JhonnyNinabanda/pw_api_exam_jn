package uce.edu.web.api.concesionario.infraestructure;
import uce.edu.web.api.concesionario.domain.Vehiculo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VehiculoRepository implements PanacheRepository<Vehiculo> {

}
