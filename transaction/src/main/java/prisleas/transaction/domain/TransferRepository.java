package prisleas.transaction.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import prisleas.transaction.domain.Transfer;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, String> {
    List<Transfer> findByTransaction_Id(String tid);
}