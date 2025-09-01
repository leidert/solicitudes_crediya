package co.com.tanos.r2dbc.postgres_adacters.entities;

import co.com.tanos.model.application.enums.CreditType;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("solicitud")
public class ApplicationEntity {

    @Id
    private Long id;
    @Column("documento_usuario")
    private Long clientDni;
    @Column("monto")
    private Long amount;
    @Column("plazo_meses")
    private int term;
    @Column("tipo_credito")
    private CreditType creditType;
    @Column("detalle_credito")
    private String status;
    @Column("status_credito")
    private String detail;
}
