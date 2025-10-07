package prisleas.transaction.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;


@Entity
@Table(name = "transactions")
@Data
public class Transaction {

    @Id
    @Column(name = "id", nullable = false, unique = true)
    private final String id = java.util.UUID.randomUUID().toString();

    //buyerid
    @Column(name = "buyerid", nullable = false)
    private Long buyerid;

    //sellerid
    @Column(name = "sellerid", nullable = false)
    private Long sellerid;

    //productid
    @Column(name = "productid", nullable = false)
    private Long productid;

    //transaction date
    @Column(name = "transaction_date", nullable = false)
    private Date transaction_date;

    //start date
    @Column(name = "start_date", nullable = false)
    private Date start_date;

    //duration
    @Column(name = "duration", nullable = false)
    private long duration;

}