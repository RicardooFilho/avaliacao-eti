package com.avaliacao.eti.repository;

import com.avaliacao.eti.domain.Comodo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComodoRepository extends JpaRepository<Comodo, Long> {

    @Query("""
            SELECT c
            FROM Comodo c
            WHERE c.imovel IS NULL
            """)
    List<Comodo> findAllUnlinked();
}
