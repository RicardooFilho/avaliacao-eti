package com.avaliacao.eti.service;

import com.avaliacao.eti.domain.Comodo;
import com.avaliacao.eti.repository.ComodoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComodoService {

    private final ComodoRepository repository;

    public List<Comodo> findAll() {

        return repository.findAll();
    }

    public Comodo findById(Long id) {

        return repository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }

    public List<Comodo> findAllUnlinked() {

        return repository.findAllUnlinked();
    }

    public Long save(Comodo newComodo) {

        return repository.save(newComodo).getId();
    }

    public void update(Long id, Comodo newComodo) {

        repository.findById(id)
                .map(imovel -> repository.save(newComodo))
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
