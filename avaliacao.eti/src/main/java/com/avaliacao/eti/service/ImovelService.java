package com.avaliacao.eti.service;

import com.avaliacao.eti.adapter.ImovelAdapter;
import com.avaliacao.eti.dto.ImovelDTO;
import com.avaliacao.eti.repository.ImovelRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImovelService {

    private final ImovelRepository repository;
    private final ImovelAdapter adapter;

    public List<ImovelDTO> findAll() {

        return repository.findAll()
                .stream()
                .map(adapter::toDTO)
                .toList();
    }

    public ImovelDTO findById(Long id) {

        return repository.findById(id)
                .map(adapter::toDTO)
                .orElseThrow(EntityNotFoundException::new);
    }

    public Long save(ImovelDTO newImovel) {

        return repository.save(adapter.toEntity(newImovel)).getId();
    }

    public void update(Long id, ImovelDTO newImovel) {

        repository.findById(id)
                .map(imovel -> repository.save(adapter.toEntity(newImovel)))
                .orElseThrow(EntityNotFoundException::new);
    }

    public void delete(Long id) {

        repository.findById(id)
                .ifPresentOrElse(repository::delete,
                        () -> {
                            throw new EntityNotFoundException();
                        });
    }
}
