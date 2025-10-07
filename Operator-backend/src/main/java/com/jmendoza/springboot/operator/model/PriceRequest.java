package com.jmendoza.springboot.operator.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

public class PriceRequest {
    private Long prisonId;
    private boolean exist;
    private Float price;

    public Long getPrisonId() {
        return this.prisonId;
    }
    public void setPrisonId(Long prisonId) {
        this.prisonId = prisonId;
    }
    public boolean getExist() {
        return this.exist;
    }
    public void setExist(boolean exist) {
        this.exist = exist;
    }
    public Float getPrice() {
        return this.price;
    }
    public void setPrice(Float price) {
        this.price = price;
    }
}
