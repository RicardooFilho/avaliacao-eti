package com.avaliacao.eti.dto;

import com.avaliacao.eti.domain.Imovel;

import java.time.LocalDate;

public record ImovelDTO(
        Long id,
        String descricao,
        LocalDate dataCompra,
        String endereco
) {
    public ImovelDTO(Imovel imovel) {
        this(imovel.getId(), imovel.getDescricao(), imovel.getDataCompra(), imovel.getEndereco());
    }
}
