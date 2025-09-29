package com.ceiba.biblioteca.application.validations;

import com.ceiba.biblioteca.application.exceptions.TipoUsuarioNoPermitidoException;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.List;

@Component
public class ValidadorTipoUsuario {

    private static final List<Integer> TIPOS_USUARIO_PERMITIDOS = Arrays.asList(1, 2, 3);

    //Valida que el tipo de usuario sea permitido (1, 2 o 3)
    public void validar(Integer tipoUsuario) {
        if (!TIPOS_USUARIO_PERMITIDOS.contains(tipoUsuario)) {
            throw new TipoUsuarioNoPermitidoException();
        }
    }

}
