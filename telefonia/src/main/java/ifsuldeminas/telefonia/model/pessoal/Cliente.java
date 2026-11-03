package ifsuldeminas.telefonia.model.pessoal;

import ifsuldeminas.telefonia.model.Operadora;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String nome;

    @ManyToOne
    private Operadora operadora;


}
