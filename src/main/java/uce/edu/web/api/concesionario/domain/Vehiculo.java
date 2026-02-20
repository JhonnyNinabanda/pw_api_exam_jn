package uce.edu.web.api.concesionario.domain;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.util.List;

@Entity
@Table(name = "vehiculo")
@SequenceGenerator(name="seq_vehiculo", sequenceName="vehiculo_seq", allocationSize=1)
public class Vehiculo {

    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="seq_vehiculo")
    public Integer id;
    public String marca;
    public String modelo;
    public String chasis;

    public LocalDate fechaFabricacion;
    public LocalDate fechaMatricula;

    public List<Vehiculo> vehiculos;


}
