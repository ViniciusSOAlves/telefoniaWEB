package ifsuldeminas.telefonia.model.comercial;

import java.util.Date;


import jakarta.persistence.Entity;

@Entity
public class CelularPosPago {
    private double saldo;
    private Date dataValidade;
}
