package org.twozeroseven;

public class SecretCode {
    protected String decipheredCode;

    // Constructor
    public SecretCode(String decipheredCode) {
        this.decipheredCode = decipheredCode;
    }
    public SecretCode() {} // so we can add the codes via child classes

    // Getter
    public String getDecipheredCode() {
        return decipheredCode;
    }
    public void setDecipheredCode(String code) {this.decipheredCode = code; }
}