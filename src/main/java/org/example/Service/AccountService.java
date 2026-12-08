package org.example.Service;

import org.springframework.stereotype.Service;

@Service
public interface AccountService {
    public void transaction();
    public int withdraw();
    public void throwMethod();

}
