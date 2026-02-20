package uce.edu.web.api.concesionario.application;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.inject.Inject;
import uce.edu.web.api.concesionario.infraestructure.VehiculoRepository;
import uce.edu.web.api.concesionario.application.representation.VehiculoRepresentation;
import uce.edu.web.api.concesionario.domain.Vehiculo;
import java.util.ArrayList;
import java.util.List;


@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    VehiculoRepository vehiculoRepository;

    // =========================
    // MAPEO
    // =========================

    private VehiculoRepresentation mapVehiculoToRepresentation(Vehiculo v){
        VehiculoRepresentation vr = new VehiculoRepresentation();
        vr.id = v.id;
        vr.marca = v.marca;
        vr.modelo = v.modelo;
        vr.chasis = v.chasis;
        vr.fechaFabricacion = v.fechaFabricacion;
        vr.fechaMatricula = v.fechaMatricula;
        return vr;
    }

    private Vehiculo mapRepresentationToVehiculo(VehiculoRepresentation vr){
        Vehiculo v = new Vehiculo();
        v.id = vr.id;
        v.marca = vr.marca;
        v.modelo = vr.modelo;
        v.chasis = vr.chasis;
        v.fechaFabricacion = vr.fechaFabricacion;
        v.fechaMatricula = vr.fechaMatricula;
        return v;
    }

    // =========================
    // CRUD
    // =========================

    // CREAR
    public void crearVehiculo(VehiculoRepresentation vr){
        Vehiculo v = this.mapRepresentationToVehiculo(vr);
        this.vehiculoRepository.persist(v);
    }

    // LISTAR
    public List<VehiculoRepresentation> listarTodos(){
        List<Vehiculo> lista = this.vehiculoRepository.listAll();
        List<VehiculoRepresentation> listaR = new ArrayList<>();

        for(Vehiculo v : lista){
            listaR.add(this.mapVehiculoToRepresentation(v));
        }

        return listaR;
    }

    // CONSULTAR POR ID
    public VehiculoRepresentation consultarPorId(Long id){
        Vehiculo v = this.vehiculoRepository.findById(id);

        if(v == null){
            throw new RuntimeException("Vehículo no encontrado");
        }

        return this.mapVehiculoToRepresentation(v);
    }

    // ACTUALIZAR COMPLETO
    public void actualizar(Long id, VehiculoRepresentation vr){
        Vehiculo v = this.vehiculoRepository.findById(id);

        if(v == null){
            throw new RuntimeException("Vehículo no encontrado");
        }

        v.marca = vr.marca;
        v.modelo = vr.modelo;
        v.chasis = vr.chasis;
        v.fechaFabricacion = vr.fechaFabricacion;
        v.fechaMatricula = vr.fechaMatricula;
    }

    // ACTUALIZAR PARCIAL
    public void actualizarParcial(Long id, VehiculoRepresentation vr){
        Vehiculo v = this.vehiculoRepository.findById(id);

        if(v == null){
            throw new RuntimeException("Vehículo no encontrado");
        }

        if(vr.marca != null){
            v.marca = vr.marca;
        }
        if(vr.modelo != null){
            v.modelo = vr.modelo;
        }
        if(vr.chasis != null){
            v.chasis = vr.chasis;
        }
        if(vr.fechaFabricacion != null){
            v.fechaFabricacion = vr.fechaFabricacion;
        }
        if(vr.fechaMatricula != null){
            v.fechaMatricula = vr.fechaMatricula;
        }
    }

    // ELIMINAR
    public void eliminar(Long id){
        Vehiculo v = this.vehiculoRepository.findById(id);

        if(v == null){
            throw new RuntimeException("Vehículo no encontrado");
        }

        this.vehiculoRepository.delete(v);
    }
}