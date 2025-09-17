package com.avaliacao.eti.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@EqualsAndHashCode(of = "id")
@ToString
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class Imovel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String descricao;

    @Column(name = "data_compra")
    private LocalDate dataCompra;

    @Column
    private String endereco;

    @OneToMany(mappedBy = "imovel", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<Comodo> comodos = new ArrayList<>();

    public void addComodo(Comodo comodo) {

        comodos.add(comodo);
    }

    public void removeComodo(Comodo comodo) {

        comodos.removeIf(c -> c.getId().equals(comodo.getId()));
    }



}
