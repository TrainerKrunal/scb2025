package com.example.scb.chennai.denali.springbootdemo.entities;


import jakarta.persistence.*;

import java.time.LocalDate;

@Entity(name="User")
@Table(name="users")
public class User {

    @Id
    @SequenceGenerator(
            name="user_sequence",
            sequenceName = "user_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "user_sequence"
    )
    @Column(
            name="id",
            updatable = false
    )
    private int id;


    @Column(
            name="name",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private  String name;

    @Column(
            name="email",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String email;

    @Column(
            name="accountType",
            nullable = false,
            columnDefinition = "Text"
    )
    private String accountType;

    @Column(
            name="contact",
            nullable = false,
            columnDefinition = "BIGINT"
    )
    private long contact;

    @Column(
            name="account_creation_data",
            nullable = false,
            columnDefinition = "DATE"
    )
    private LocalDate accountCreationDate;

    public User(){

    }

    public User(int id, String name, String email, String accountType, long contact, LocalDate accountCreationDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.accountType = accountType;
        this.contact = contact;
        this.accountCreationDate = accountCreationDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public long getContact() {
        return contact;
    }

    public void setContact(long contact) {
        this.contact = contact;
    }

    public LocalDate getAccountCreationDate() {
        return accountCreationDate;
    }

    public void setAccountCreationDate(LocalDate accountCreationDate) {
        this.accountCreationDate = accountCreationDate;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", accountType='" + accountType + '\'' +
                ", contact=" + contact +
                ", accountCreationDate=" + accountCreationDate +
                '}';
    }
}
