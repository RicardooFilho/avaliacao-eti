package com.avaliacao.eti.service;

import com.avaliacao.eti.adapter.ComodoAdapter;
import com.avaliacao.eti.dto.ComodoDTO;
import com.avaliacao.eti.repository.ComodoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComodoService {

    private final ComodoRepository repository;
    private final ComodoAdapter adapter;

    public List<ComodoDTO> findAll() {

        return repository.findAll()
                .stream()
                .map(adapter::toDTO)
                .toList();
    }

    public ComodoDTO findById(Long id) {

        return repository.findById(id)
                .map(adapter::toDTO)
                .orElseThrow(EntityNotFoundException::new);
    }

    public Long save(ComodoDTO newComodo) {

        return repository.save(adapter.toEntity(newComodo)).getId();
    }

    public void update(Long id, ComodoDTO newComodo) {

        repository.findById(id)
                .map(imovel -> repository.save(adapter.toEntity(newComodo)))
                .orElseThrow(EntityNotFoundException::new);
    }

    public void delete(Long id) {

        repository.deleteById(id);
    }
}
