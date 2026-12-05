package com.riju.oop4.security;

public class CredentialVault {
    private String ownerName;
    private int rotationIntervalDays;
    public String vaultLabel;

    public CredentialVault(String ownerName, int rotationIntervalDays, String vaultLabel) {
        this.ownerName = ownerName;
        this.vaultLabel = vaultLabel;
        setRotationIntervalDays(rotationIntervalDays);
    }
    public int getRotationIntervalDays(){
        return rotationIntervalDays;
    }
    public void setRotationIntervalDays(int days){
        if(days >= 1 && days <= 365){
            this.rotationIntervalDays = days;
        }
    }
}
