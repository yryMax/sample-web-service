package prisleas.transaction.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import prisleas.transaction.domain.Transfer;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransferRequest {
    String tid;
    String start_place;
    Transfer.Status status;
}
