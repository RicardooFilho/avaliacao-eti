package com.avaliacao.eti.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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

    @ManyToOne
    @JoinColumn(name = "imovel_id")
    @JsonIgnoreProperties(value = "comodos")
    private Imovel imovel;

}
