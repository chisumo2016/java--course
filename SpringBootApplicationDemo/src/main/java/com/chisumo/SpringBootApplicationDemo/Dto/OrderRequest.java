package com.chisumo.SpringBootApplicationDemo.Dto;

public class OrderRequest {
    private  String customerEmail;

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }
}
