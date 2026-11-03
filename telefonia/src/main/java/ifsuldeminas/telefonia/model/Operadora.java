package ifsuldeminas.telefonia.model;

import ifsuldeminas.telefonia.model.comercial.Celular;
import ifsuldeminas.telefonia.model.comercial.Plano;
import ifsuldeminas.telefonia.model.pessoal.Cliente;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.List;

public class Operadora {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String nome;
    private List<Cliente> clientes;
    private List<Celular> celulares;
    private List<Plano> planos;
}
