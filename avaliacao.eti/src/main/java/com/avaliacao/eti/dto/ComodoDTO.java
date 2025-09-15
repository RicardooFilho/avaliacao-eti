package com.avaliacao.eti.dto;

import com.avaliacao.eti.domain.Comodo;

public record ComodoDTO(
        Long id,
        String nome
) {
    public ComodoDTO(Comodo comodo) {
        this(comodo.getId(), comodo.getNome());
    }
}
