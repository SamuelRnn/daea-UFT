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
public class ClienteDTO extends BaseDTO {

    private String nombre;
    private String documento;
    private String direccion;
    private String referencia;
    private String telefono;
    private String correo;
    private Boolean estado;

    private DistritoDTO distrito;
    private TipodocumentoDTO tipodocumento;
}