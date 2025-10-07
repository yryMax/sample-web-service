package prisleas.transaction.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import prisleas.transaction.domain.Transfer;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransferResponse {
    String id;
    String start_place;
    Transfer.Status status;

}
