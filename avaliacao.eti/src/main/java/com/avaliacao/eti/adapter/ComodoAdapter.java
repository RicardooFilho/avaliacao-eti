package com.avaliacao.eti.adapter;

import com.avaliacao.eti.domain.Comodo;
import com.avaliacao.eti.dto.ComodoDTO;
import org.springframework.stereotype.Component;

@Component
public class ComodoAdapter implements Adapter<Comodo, ComodoDTO> {

    @Override
    public Comodo toEntity(ComodoDTO comodoDTO) {

        return Comodo.of(comodoDTO);
    }

    @Override
    public ComodoDTO toDTO(Comodo comodo) {

        return new ComodoDTO(comodo);
    }
}
