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
public class EmpleadoDTO extends BaseDTO {

    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String documento;
    private String direccion;
    private String telefono;
    private String correo;
    private String usuario;
    private String clave;
    private Boolean estado;

    private TipodocumentoDTO tipodocumento;
    private RolDTO rol;
}