package org.twozeroseven;

public class SecretCode {
    protected String decipheredCode;

    // Constructor
    public SecretCode(String decipheredCode) {
        this.decipheredCode = decipheredCode;
    }

    // Getter
    public String getDecipheredCode() {
        return decipheredCode;
    }
}