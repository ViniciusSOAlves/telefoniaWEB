package ifsuldeminas.telefonia.model.pessoal;


import jakarta.persistence.Entity;

@Entity
public class ClientePessoaFisica extends Cliente{
    private long cpf;
}
