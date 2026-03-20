package com.grupo7.dragonbyte.model.embeddable;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class UbicacionUsuario {
    private String pais;
    private String departamento;
    private String ciudad;
    
}
