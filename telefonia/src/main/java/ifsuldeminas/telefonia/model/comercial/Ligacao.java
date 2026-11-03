package ifsuldeminas.telefonia.model.comercial;

import java.util.Date;

import jakarta.persistence.*;
import jakarta.persistence.Temporal;

@Entity
public class Ligacao {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @Temporal(TemporalType.TIMESTAMP)
    private Date data;
    private long duracao;



    @ManyToOne
    private Celular origem;


    //Na classe Celular foi OneToMany
    @ManyToOne
    private Celular destino;
}
