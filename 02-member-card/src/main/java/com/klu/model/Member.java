package com.klu.model;

public class Member {

    private String memberId;
    private String name;
    private String phone;
    private Card card;

    // Getters and Setters
    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    // Print method
    public void print() {
        System.out.println(memberId + " | " + name + " | " + phone + " | " + card);
    }
}
