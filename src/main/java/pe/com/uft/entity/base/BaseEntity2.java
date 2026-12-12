package pe.com.uft.entity.base;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@MappedSuperclass
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class BaseEntity2 {
	
	//CLIENTE Y EMPLEADO
    @Column(name = "nombre", length = 150, nullable = false)
    private String nombre;

    @Column(name = "documento", length = 15)
    private String documento;

    @Column(name = "direccion", length = 200)
    private String direccion;

    @Column(name = "telefono", length = 15)
    private String telefono;

    @Column(name = "correo", length = 100)
    private String correo;

    @Column(name = "estado", nullable = false)
    private Boolean estado;
}