package pe.com.uft.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import pe.com.uft.dto.base.BaseDTO;

@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
public class ProveedorDTO extends BaseDTO {

    private String razonSocial;
    private String ruc;
    private String nombreContacto;
    private String telefono;
    private String correo;
    private String direccion;
    private Boolean estado;
}