package co.com.tanos.model.application;

import co.com.tanos.model.application.enums.CreditType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Application {

    private Long id;
    private Long clientDni;
    private Long amount;
    private int term;
    private CreditType creditType;
    private String status;
    private String detail;

}
