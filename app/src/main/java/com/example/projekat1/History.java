package com.example.projekat1;

// history klasa se koristi za pohrsnu podataks
// ima dva polja, operation i result
public class History {
    private String operation;
    private String result;

    public History(String operation, String result) {
        this.operation = operation;
        this.result = result;
    }

    public String getOperation() {
        return operation;
    }

    public String getResult() {
        return result;
    }
}
