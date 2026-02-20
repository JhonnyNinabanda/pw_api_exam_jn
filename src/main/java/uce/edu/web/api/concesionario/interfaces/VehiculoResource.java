package uce.edu.web.api.concesionario.interfaces;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import uce.edu.web.api.concesionario.application.VehiculoService;
import uce.edu.web.api.concesionario.application.representation.VehiculoRepresentation;

@Path("/vehiculos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("admin") 
public class VehiculoResource {

    @Inject
    VehiculoService vehiculoService;

    // ======================
    // CREAR
    // ======================
    @POST
    public void crearVehiculo(VehiculoRepresentation vr){
        vehiculoService.crearVehiculo(vr);
    }

    // ======================
    // LISTAR TODOS
    // ======================
    @GET
    public List<VehiculoRepresentation> listarVehiculos(){
        return vehiculoService.listarTodos();
    }

    // ======================
    // CONSULTAR POR ID
    // ======================
    @GET
    @Path("/{id}")
    public VehiculoRepresentation consultarPorId(@PathParam("id") Long id){
        return vehiculoService.consultarPorId(id);
    }

    // ======================
    // ACTUALIZAR COMPLETO
    // ======================
    @PUT
    @Path("/{id}")
    public void actualizarVehiculo(@PathParam("id") Long id, VehiculoRepresentation vr){
        vehiculoService.actualizar(id, vr);
    }

    // ======================
    // ACTUALIZAR PARCIAL
    // ======================
    @PATCH
    @Path("/{id}")
    public void actualizarParcial(@PathParam("id") Long id, VehiculoRepresentation vr){
        vehiculoService.actualizarParcial(id, vr);
    }

    // ======================
    // ELIMINAR
    // ======================
    @DELETE
    @Path("/{id}")
    public void eliminarVehiculo(@PathParam("id") Long id){
        vehiculoService.eliminar(id);
    }
}