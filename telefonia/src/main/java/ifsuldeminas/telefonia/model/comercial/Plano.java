package ifsuldeminas.telefonia.model.comercial;

import ifsuldeminas.telefonia.model.Operadora;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Plano {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String nome;
    private double valorporMinuto;
    private Operadora operadora;
}
