package com.avaliacao.eti.adapter;

import com.avaliacao.eti.domain.Imovel;
import com.avaliacao.eti.dto.ImovelDTO;
import org.springframework.stereotype.Component;

@Component
public class ImovelAdapter implements Adapter<Imovel, ImovelDTO> {

    @Override
    public Imovel toEntity(ImovelDTO imovelDTO) {
        return Imovel.of(imovelDTO);
    }

    @Override
    public ImovelDTO toDTO(Imovel imovel) {
        return new ImovelDTO(imovel);
    }
}
