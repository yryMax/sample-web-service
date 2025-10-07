package prisleas.transaction.domain;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import prisleas.transaction.model.TransactionRequest;

import java.util.Date;
import java.util.List;


@Service
public class TransactionService {

    @Autowired
    private final transient TransactionRepository transactionRepository;



    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Transaction> getAllTransaction() {
        return transactionRepository.findAll();
    }


    public void addTransaction(Transaction transaction) {
        transactionRepository.save(transaction);
    }

    // get transaction by buyerId or sellerId
    public List<Transaction> getHistory(boolean isBuyer, Long id) {
        if (isBuyer) {
            return transactionRepository.findByBuyerid(id);
        } else {
            return transactionRepository.findBySellerid(id);
        }
    }


    public void addTransactionByRequest(TransactionRequest transactionRequest) {
        Transaction transaction = new Transaction();
        transaction.setBuyerid(transactionRequest.getBuyerId());
        transaction.setSellerid(transactionRequest.getSellerId());
        transaction.setTransaction_date(new Date());
        transaction.setProductid(transactionRequest.getProductId());
        transaction.setStart_date(transactionRequest.getStart_date());
        transaction.setDuration(transactionRequest.getDuration());
        transactionRepository.save(transaction);
    }


    public boolean checkRequiredFields(TransactionRequest transactionRequest) {
        return transactionRequest.getBuyerId() != null &&
                transactionRequest.getSellerId() != null &&
                transactionRequest.getProductId() != null &&
                transactionRequest.getDuration() != 0 &&
                transactionRequest.getStart_date() != null &&
                transactionRequest.getStart_date().after(new Date());

    }
}
