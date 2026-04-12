package com.practice.encrypt.entity;

public class HashResponse {

    private String manDateReqDoc;
    private String checkSum;

    public HashResponse(String manDateReqDoc, String checkSum) {
        this.manDateReqDoc = manDateReqDoc;
        this.checkSum = checkSum;
    }

    public String getManDateReqDoc() {
        return manDateReqDoc;
    }

    public String getCheckSum() {
        return checkSum;
    }
}