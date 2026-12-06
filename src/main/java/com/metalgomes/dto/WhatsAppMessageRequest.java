package com.metalgomes.dto;

public class WhatsAppMessageRequest {

    public String number;
    public String text;

    public WhatsAppMessageRequest(String number, String text) {
        this.number = number;
        this.text = text;
    }
}
