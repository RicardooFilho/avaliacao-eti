package com.avaliacao.eti.service;

import com.avaliacao.eti.domain.Comodo;
import com.avaliacao.eti.domain.Imovel;
import com.avaliacao.eti.repository.ImovelRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ImovelService {

    private final ImovelRepository repository;
    private final ComodoService comodoService;

    public List<Imovel> findAll() {

        return repository.findAll();
    }

    public Imovel findById(Long id) {

        return repository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
    }

    public Long save(Imovel newImovel) {

        List<Comodo> comodos = newImovel.getComodos();

        Imovel saved = repository.save(newImovel);

        setComodosRelation(comodos, saved);

        return saved.getId();
    }

    public void update(Long id, Imovel newImovel) {

        setComodosRelation(newImovel.getComodos(), newImovel);

        repository.findById(id)
                .map(imovel -> repository.save(newImovel))
                .orElseThrow(EntityNotFoundException::new);
    }

    public void delete(Long id) {

        repository.findById(id)
                .ifPresentOrElse(repository::delete,
                        () -> {
                            throw new EntityNotFoundException();
                        });
    }

    private void setComodosRelation(List<Comodo> comodos, Imovel imovel) {

        comodos
                .stream()
                .filter(comodo -> Objects.isNull(comodo.getImovel()))
                .forEach(comodo -> {
                    comodo.setImovel(imovel);

                    comodoService.save(comodo);
                });
    }
}
