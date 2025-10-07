package prisleas.transaction.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransactionRequest {
    Long buyerId;
    Long sellerId;
    Long productId;
    long duration;
    Date start_date;
    float price;
}
