package prisleas.transaction.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Date;

import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Random;

@Entity
@Table(name = "transfer")
@Data
public class Transfer {

    @Id
    @Column(name = "id", nullable = false, unique = true)
    private String id;

    @ManyToOne
    @JoinColumn(name = "tid", nullable = false)
    private Transaction transaction;

    @Column(name = "start_place", nullable = false)
    private String startPlace;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;

    @PrePersist
    public void prePersist() {
        if (this.id == null) {
            this.id = generateUniqueId();
        }
    }

    private String generateUniqueId() {
        String uniqueId;
        do {
            uniqueId = String.format("%06d", new Random().nextInt(1000000));
        } while (TransferIdChecker.isIdExists(uniqueId));
        return uniqueId;
    }

    public enum Status {
        WAITING_FOR_TRANSFER,
        TRANSFERRING,
        TRANSFERRED,
        RELEASED
    }
}

@Component
class TransferIdChecker {

    private static TransferRepository transferRepository;

    @Autowired
    public TransferIdChecker(TransferRepository transferRepository) {
        TransferIdChecker.transferRepository = transferRepository;
    }

    public static boolean isIdExists(String id) {
        return transferRepository.existsById(id);
    }
}