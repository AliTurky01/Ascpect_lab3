package org.example.Service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class AccountServiceImpl implements AccountService{
    @Override
    public void transaction() {

    }

    @Override
    public int withdraw() {
        System.out.println("Withdraw");
        return 1000;
    }

    @Override
    public void throwMethod() {
        throw new IllegalStateException();
    }
}
