package com.jmendoza.springboot.operator.controller;

import com.jmendoza.springboot.operator.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.jmendoza.springboot.operator.service.PrisonService;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/api/prison")
public class PrisonController {
    
    @Autowired
    private PrisonService prisonService;

    @PostMapping("/upload")
    public @ResponseBody String uploadPrison(@RequestBody Prison prison) {
        prisonService.savePrison(prison);
        return "prison id: " + prison.getId();
    }

    /*
    @PostMapping("/checkPrisonAvailability")
    public @ResponseBody Transaction checkPrisonAvailability(@RequestBody Long prisonId) {
        //return prisonService.isPrisonTradeable(prisonId);
        return null;
    }*/

    @PostMapping("/leasePrisonTo")
    public ResponseEntity<String> leasePrisonTo(@RequestBody TransactionRequest leaseRequest) throws Exception {
        try {
            Long lessorId = prisonService.leasePrison(leaseRequest);
            RequestTransaction requestTransaction = new RequestTransaction();
            requestTransaction.setSellerId(lessorId);
            requestTransaction.setBuyerId(leaseRequest.getBuyerId());
            requestTransaction.setProductId(leaseRequest.getProductId());
            requestTransaction.setPrice(prisonService.reqPrice(leaseRequest.getProductId()).getPrice());
            requestTransaction.setDuration(leaseRequest.getDuration());
            requestTransaction.setStart_date(leaseRequest.getStart_date());

            ResponseEntity<String> response = new RestTemplate().postForEntity("http://transaction:8086/makeTransaction",
                    requestTransaction, String.class);

            return response;

        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }

    }


    @PostMapping("/reqPrice")
    public @ResponseBody PriceRequest reqPrice(@RequestBody Long prisonId) {
        return prisonService.reqPrice(prisonId);
    }
}
