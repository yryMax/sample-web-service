package prisleas.transaction.domain;

import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import prisleas.transaction.model.TransferRequest;
import prisleas.transaction.model.TransferResponse;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransferService {

    @Autowired
    private final transient TransferRepository transferRepository;

    @Autowired
    private final transient TransactionRepository transactionRepository;

    public TransferService(TransferRepository transferRepository, TransactionRepository transactionRepository) {
        this.transferRepository = transferRepository;
        this.transactionRepository = transactionRepository;
    }

    public List<Transfer> getTransferByTransactionId(String tid) {
        return transferRepository.findByTransaction_Id(tid);
    }


    public Boolean addTransferByRequest(TransferRequest transferRequest) {
        Transaction t = transactionRepository.findById(transferRequest.getTid()).orElse(null);
        if (t == null) {
            return false;
        }

        Transfer transfer = new Transfer();
        transfer.setStatus(transferRequest.getStatus());
        transfer.setStartPlace(transferRequest.getStart_place());
        transfer.setTransaction(t);
        try {
            transferRepository.save(transfer);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public TransferResponse updateStatus(String transferId, String status) {

        Transfer transfer = transferRepository.findById(transferId).orElse(null);
        if (transfer == null) {
            return null;
        }
        transfer.setStatus(Transfer.Status.valueOf(status));
        try {
            transferRepository.save(transfer);
            return new TransferResponse(transfer.getId(),  transfer.getStartPlace(), transfer.getStatus());
        } catch (Exception e) {
            return null;
        }

    }
}

