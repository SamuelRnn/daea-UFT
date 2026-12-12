package pe.com.uft.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import pe.com.uft.dto.ClienteDTO;
import pe.com.uft.dto.EmpleadoDTO;
import pe.com.uft.dto.ProductoDTO;

import pe.com.uft.entity.ClienteEntity;
import pe.com.uft.entity.EmpleadoEntity;
import pe.com.uft.entity.ProductoEntity;

@Configuration
public class ModelMapping {

    @Bean
    public ModelMapper modelMapper() {

        ModelMapper modelMapper = new ModelMapper();

        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STANDARD)
                .setAmbiguityIgnored(true);

        // producto -> categoria y marca
        modelMapper.emptyTypeMap(ProductoDTO.class, ProductoEntity.class)
                .addMappings(mapper -> {
                    mapper.skip(ProductoEntity::setCategoria);
                    mapper.skip(ProductoEntity::setMarca);
                }).implicitMappings();

        // cliente -> distrito y tipodocumento
        modelMapper.emptyTypeMap(ClienteDTO.class, ClienteEntity.class)
                .addMappings(mapper -> {
                    mapper.skip(ClienteEntity::setDistrito);
                    mapper.skip(ClienteEntity::setTipodocumento);
                }).implicitMappings();

        // empleado -> rol y tipodocumento
        modelMapper.emptyTypeMap(EmpleadoDTO.class, EmpleadoEntity.class)
                .addMappings(mapper -> {
                    mapper.skip(EmpleadoEntity::setRol);
                    mapper.skip(EmpleadoEntity::setTipodocumento);
                }).implicitMappings();

        // No enviar la clave al convertir Entity a DTO
        modelMapper.emptyTypeMap(EmpleadoEntity.class, EmpleadoDTO.class)
                .addMappings(mapper -> mapper.skip(EmpleadoDTO::setClave))
                .implicitMappings();

        return modelMapper;
    }
}
