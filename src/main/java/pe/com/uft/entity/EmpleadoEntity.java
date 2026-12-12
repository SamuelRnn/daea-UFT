package pe.com.uft.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import pe.com.uft.entity.base.BaseEntity2;

@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Entity(name = "EmpleadoEntity")
@Table(name = "empleado")

public class EmpleadoEntity extends BaseEntity2 implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "apellido_paterno", length = 100, nullable = false)
    private String apellidoPaterno;

    @Column(name = "apellido_materno", length = 100, nullable = false)
    private String apellidoMaterno;

    @Column(name = "usuario", length = 40, nullable = false)
    private String usuario;

    @Column(name = "clave", length = 255, nullable = false)
    private String clave;

    @ManyToOne
    @JoinColumn(name = "tipodocumento_codigo", nullable = false)
    private TipodocumentoEntity tipodocumento;

    @ManyToOne
    @JoinColumn(name = "rol_codigo", nullable = false)
    private RolEntity rol;
}