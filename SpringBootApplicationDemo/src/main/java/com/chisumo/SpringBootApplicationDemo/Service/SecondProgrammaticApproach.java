package com.chisumo.SpringBootApplicationDemo.Service;

import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

@Component
public class SecondProgrammaticApproach {
    TransactionTemplate transactionTemplate;

    public SecondProgrammaticApproach(TransactionTemplate transactionTemplate) {
        this.transactionTemplate = transactionTemplate;
    }

    public void updateUser(){
        TransactionCallback<TransactionStatus> dbOperationTask = (TransactionStatus status)->{
            System.out.println("Performing database operation");
            return status;
        };
        transactionTemplate.execute(dbOperationTask);
    }
}
