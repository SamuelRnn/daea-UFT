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
@Entity(name = "ClienteEntity")
@Table(name = "cliente")

public class ClienteEntity extends BaseEntity2 implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "codigo")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "referencia", length = 200)
    private String referencia;

    @ManyToOne
    @JoinColumn(name = "distrito_codigo", nullable = false)
    private DistritoEntity distrito;

    @ManyToOne
    @JoinColumn(name = "tipodocumento_codigo")
    private TipodocumentoEntity tipodocumento;
}