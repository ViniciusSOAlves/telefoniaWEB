package ifsuldeminas.telefonia.model.pessoal;

import jakarta.persistence.Entity;

@Entity
public class ClientePessoaJuridica extends Cliente{
    private long cnpj;
}
