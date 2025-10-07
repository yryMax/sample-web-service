package prisleas.transaction.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, String> {
    // get transactions by buyerId
    List<Transaction> findByBuyerid(Long buyerId);

    // get transactions by sellerId
    List<Transaction> findBySellerid(Long sellerId);

}
