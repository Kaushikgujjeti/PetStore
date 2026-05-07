//package com.example.PetStore.entity;
//
//import jakarta.persistence.*;
//import org.springframework.data.annotation.CreatedDate;
//import org.springframework.data.jpa.domain.support.AuditingEntityListener;
//
//import java.time.Instant;
//
//@Entity
//@EntityListeners(AuditingEntityListener.class)
//public class Order {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    private String address;
//    private String status;
//
//    private String Payment;
//
//    @ManyToOne
//    @JoinColumn(name= "user_id")
//    private User user;
//
//    @ManyToOne
//    @JoinColumn(name= "pet_id")
//    private Pet pet;
//
//    @CreatedDate
//    private Instant createdDate;
//
//    public Order() {
//
//    }
//
//    public Order(Integer id, String address, String status, String payment, User user, Pet pet, Instant createdDate) {
//        this.id = id;
//        this.address = address;
//        this.status = status;
//        Payment = payment;
//        this.user = user;
//        this.pet = pet;
//        this.createdDate = createdDate;
//    }
//
//    public Integer getId() {
//        return id;
//    }
//
//    public void setId(Integer id) {
//        this.id = id;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public String getPayment() {
//        return Payment;
//    }
//
//    public void setPayment(String payment) {
//        Payment = payment;
//    }
//
//    public User getUser() {
//        return user;
//    }
//
//    public void setUser(User user) {
//        this.user = user;
//    }
//
//    public Pet getPet() {
//        return pet;
//    }
//
//    public void setPet(Pet pet) {
//        this.pet = pet;
//    }
//
//    public Instant getCreatedDate() {
//        return createdDate;
//    }
//
//    public void setCreatedDate(Instant createdDate) {
//        this.createdDate = createdDate;
//    }
//}