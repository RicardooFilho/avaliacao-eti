package com.avaliacao.eti.domain;

import com.avaliacao.eti.dto.ComodoDTO;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table
@EqualsAndHashCode(of = "id")
@ToString
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class Comodo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nome;

    public static Comodo of(ComodoDTO dto) {

        Comodo comodo = new Comodo();
        comodo.setNome(dto.nome());

        return comodo;
    }

}
