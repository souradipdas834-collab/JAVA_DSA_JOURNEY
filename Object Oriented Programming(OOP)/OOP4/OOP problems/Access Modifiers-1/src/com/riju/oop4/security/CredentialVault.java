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
    public String getOwnerName(){
        return ownerName;
    }
    public int getRotationIntervalDays(){
        return rotationIntervalDays;
    }
    public void setRotationIntervalDays(int days){
        if(days < 1 || days > 365){
            throw new IllegalArgumentException("Rotation interval must be between 1 and 365 days.");
        }
        this.rotationIntervalDays = days;
    }
}
