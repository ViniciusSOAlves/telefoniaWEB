package ifsuldeminas.telefonia.model.comercial;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue(value = "celularPrePago")
public class CelularPrePago {
    private int diaVencimento;
}
