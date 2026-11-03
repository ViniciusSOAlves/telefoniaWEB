package ifsuldeminas.telefonia.model.comercial;

import java.util.Date;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;


@Entity
@DiscriminatorValue(value = "celularPosPago")
public class CelularPosPago {
    private double saldo;
    @Temporal(TemporalType.DATE)
    private Date dataValidade;
}
