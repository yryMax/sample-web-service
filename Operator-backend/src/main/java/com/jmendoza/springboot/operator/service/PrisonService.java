
package com.jmendoza.springboot.operator.service;

import java.util.Optional;

import com.jmendoza.springboot.operator.exception.PrisonUnavaliableException;
import com.jmendoza.springboot.operator.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.jmendoza.springboot.operator.repository.PrisonRepository;

@Component
public class PrisonService {
    
    @Autowired
    private PrisonRepository prisonRepository;

    public Prison savePrison(Prison prison) {
        return prisonRepository.save(prison);
    }

    public boolean isPrisonTradeable(Long prisonId) {
        Optional<Prison> prisonOptional = prisonRepository.findById(prisonId);
        if (prisonOptional.isPresent() == false) {
            return false;
        }
        if (prisonOptional.get().getLessorId() == null) {
            return false;
        }
        return true;
    }

    public Long leasePrison(TransactionRequest transactionRequest)  throws PrisonUnavaliableException {
        Long prisonId = transactionRequest.getProductId();
        if (!isPrisonTradeable(prisonId) ) throw new PrisonUnavaliableException();

        Prison prison = prisonRepository.findById(prisonId).get();

        return prison.getLessorId();
    }


    public PriceRequest reqPrice(Long prisonId) {
        PriceRequest priceRequest = new PriceRequest();
        priceRequest.setPrisonId(prisonId);
        Optional<Prison> prison = prisonRepository.findById(prisonId);
        if (prison.isPresent() == false) {
            priceRequest.setExist(false);
            return priceRequest;
        }
        priceRequest.setPrice(prison.get().getPrice());
        priceRequest.setExist(true);
        return priceRequest;
    }
}
