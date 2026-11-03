package ifsuldeminas.telefonia.model.comercial;

import ifsuldeminas.telefonia.model.Operadora;
import ifsuldeminas.telefonia.model.pessoal.Cliente;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Celular {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private long numero;
    private Operadora operadora;
    private Cliente cliente;
    private Plano plano;
    private List<Ligacao> feitas;
    private List<Ligacao> recebidas;
}
