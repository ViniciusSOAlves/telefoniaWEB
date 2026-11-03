package ifsuldeminas.telefonia.model.comercial;

import java.util.Date;

import jakarta.persistence.*;
import org.hibernate.annotations.Temporal;

@Entity
public class Ligacao {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @Temporal(TemporalType.TIMESTAMP)
    private Date data;
    private long duracao;
    private Celular origem;
    private Celular destino;
}
