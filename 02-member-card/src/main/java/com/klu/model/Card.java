package com.klu.model;

public class Card {

    private String cardNo;
    private String issueDate;
    private String validTill;

    // Getters and Setters
    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getValidTill() {
        return validTill;
    }

    public void setValidTill(String validTill) {
        this.validTill = validTill;
    }

    // toString
    @Override
    public String toString() {
        return "Card [cardNo=" + cardNo +
               ", issueDate=" + issueDate +
               ", validTill=" + validTill + "]";
    }
}
