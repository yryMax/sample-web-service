package com.jmendoza.springboot.operator.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "prisons")
public class Prison {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String coordinates;  // 经纬度作为字符串存储，格式例如"lat,lng"
    private String description;
    
    private String genderRestriction;  // 性别限制
    private String securityLevel;  // 安全等级
    
    private Long lessorId; // 客户的id

    private Float price;

    public Float getPrice() {
        return this.price;
    }
    public void setPrice(Float price) {
        this.price = price;
    }

    public Long getId() {
        return this.id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCoordinates() {
        return this.coordinates;
    }
    public void setCoordinates(String coordinates) {
        this.coordinates = coordinates;
    }
    public String getDescription() {
        return this.description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getGenderRestriction() {
        return this.genderRestriction;
    }
    public void setGenderRestriction(String genderRestriction) {
        this.genderRestriction = genderRestriction;
    }
    public String getSecurityLevel() {
        return this.securityLevel;
    }
    public void setSecurityLevel(String securityLevel) {
        this.securityLevel = securityLevel;
    }
    public Long getLessorId() {
        return this.lessorId;
    }
    public void setLessorId(Long lessorId) {
        this.lessorId = lessorId;
    }
}
