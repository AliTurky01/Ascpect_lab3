package org.example.Service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service

public class AccountServiceImpl2 implements AccountService{

    @Override
    public void transaction() {
        System.out.println("t2");
    }

    @Override
    public int withdraw() {
        return 0;
    }

    @Override
    public void throwMethod() {

    }
}
