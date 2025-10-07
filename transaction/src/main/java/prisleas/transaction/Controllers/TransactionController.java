package prisleas.transaction.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prisleas.transaction.domain.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.stream.Collectors;

import com.stripe.model.checkout.Session;
import org.springframework.ui.Model;
import prisleas.transaction.model.TransactionRequest;
import prisleas.transaction.model.TransferRequest;
import prisleas.transaction.model.TransferResponse;


@RestController
public class TransactionController {

    @Autowired
    private final transient TransactionService transactionService;

    @Autowired
    private final transient PaymentService paymentService;


    @Autowired
    private final transient TransferService transferService;


    public TransactionController(TransactionService transactionService, PaymentService paymentService, TransferService transferService) {
        this.transactionService = transactionService;
        this.paymentService = paymentService;
        this.transferService = transferService;
    }



    @PostMapping("/addTransaction")
    public ResponseEntity<String> register(@RequestBody Transaction transaction) {
        transactionService.addTransaction(transaction);
        return ResponseEntity.ok("registration successful");
    }

    @GetMapping("/getAll")
    public ResponseEntity<String> getAll() {
        float s = transactionService.getAllTransaction().size();
        return ResponseEntity.ok(String.valueOf(s));
    }

    @PostMapping("/payment")
    public ResponseEntity<String> payment() {
        Session session = paymentService.createPaymentSession(10.0);
        System.out.println(session);
        return ResponseEntity.ok(session.getId());
    }


    @GetMapping("/getHistory")
    public ResponseEntity<List<Transaction>> getHistory(
            @RequestParam(required = false) Long buyerId,
            @RequestParam(required = false) Long sellerId){

        if (buyerId != null && sellerId != null) {
            return ResponseEntity.badRequest().body(null);
        }

        if (buyerId != null) {
            return ResponseEntity.ok(transactionService.getHistory(true, buyerId));
        } else {
            return ResponseEntity.ok(transactionService.getHistory(false, sellerId));
        }
    }


    @PostMapping("/makeTransaction")
    public ResponseEntity<String> makeTransaction(@RequestBody TransactionRequest transactionRequest) {

        if (!transactionService.checkRequiredFields(transactionRequest)) {
            return ResponseEntity.badRequest().body("Missing required fields");
        }

        Session session = paymentService.createPaymentSession(transactionRequest.getPrice());
        String sessionUrl = session.getUrl();

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        CompletableFuture.runAsync(() -> {
            try {
                for (int i = 0; i < 180; i++) {
                    Thread.sleep(1000);
                    Boolean paymentSuccess = paymentService.checkPaymentStatus(session.getId());
                    if (paymentSuccess) {
                        transactionService.addTransactionByRequest(transactionRequest);
                        break;
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                scheduler.shutdown();
            }
        });

        return ResponseEntity.ok(sessionUrl);
    }

    @PostMapping("/transfer/addTransfer")
    public ResponseEntity<List<TransferResponse>> addTransfer(@RequestBody TransferRequest transferRequest) {
        Boolean success = transferService.addTransferByRequest(transferRequest);
        if (success) {
            List<Transfer> transfers = transferService.getTransferByTransactionId(transferRequest.getTid());
            List<TransferResponse> transferResponses = transfers.stream()
                    .map(transfer -> new TransferResponse(transfer.getId(), transfer.getStartPlace(), transfer.getStatus()))
                    .collect(Collectors.toList());
            return ResponseEntity.ok(transferResponses);
        } else {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @GetMapping("/transfer/updateStatus")
    public ResponseEntity<TransferResponse> updateStatus(@RequestParam String transfer_id, @RequestParam String status) {
        TransferResponse res = transferService.updateStatus(transfer_id, status);
        if (res == null) {
            return ResponseEntity.badRequest().body(null);
        } else {
            return ResponseEntity.ok(res);
        }
    }


    @GetMapping("/failure")
    public String paymentFailure(Model model) {
        return "payment-failed";
    }

    @GetMapping("/success")
    public String paymentSuccess(@RequestParam("session_id") String sessionId, Model model) {
        return "payment-successful, session id: " + sessionId;
    }



}
