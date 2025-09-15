package com.avaliacao.eti.domain;

import com.avaliacao.eti.dto.ImovelDTO;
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

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comodo> comodos = new ArrayList<>();

    public static Imovel of(ImovelDTO dto) {

        Imovel imovel = new Imovel();
        imovel.setDescricao(dto.descricao());
        imovel.setDataCompra(dto.dataCompra());
        imovel.setEndereco(dto.endereco());

        return imovel;
    }

    public void addComodo(Comodo comodo) {

        comodos.add(comodo);
    }

    public void removeComodo(Comodo comodo) {

        comodos.removeIf(c -> c.getId().equals(comodo.getId()));
    }



}
