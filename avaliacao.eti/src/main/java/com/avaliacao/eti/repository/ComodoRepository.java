package com.avaliacao.eti.repository;

import com.avaliacao.eti.domain.Comodo;
import com.avaliacao.eti.domain.Imovel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComodoRepository extends JpaRepository<Comodo, Long> {
}
