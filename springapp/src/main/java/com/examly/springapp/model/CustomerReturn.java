package com.examly.springapp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;


@Entity
public class CustomerReturn {
    @Id
    @GeneratedValue
    private long customerReturnId;
    private LocalDateTime returnDate;
    private int quantity;
    private String reason;
    public long getCustomerReturnId() {
        return customerReturnId;
    }
    public void setCustomerReturnId(long customerReturnId) {
        this.customerReturnId = customerReturnId;
    }
    public LocalDateTime getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getReason() {
        return reason;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }
    public CustomerReturn(LocalDateTime returnDate, int quantity, String reason) {
        this.returnDate = returnDate;
        this.quantity = quantity;
        this.reason = reason;
    }
    public CustomerReturn() {
    } 
    
}
