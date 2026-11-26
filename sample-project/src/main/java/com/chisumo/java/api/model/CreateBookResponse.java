package com.chisumo.java.api.model;

public class CreateBookResponse {

    int status;
    String description;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "CreateBookResponse[" +
                "status=" + status +
                ", description='" + description + '\'' +
                ']';
    }
}
