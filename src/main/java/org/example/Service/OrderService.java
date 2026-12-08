package org.example.Service;

import org.example.annotation.Cachable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Cachable
    public String  getOrder(String id)
    {
        return ("Order" + id);
    }

    public void processOrder()
    {
        getOrder("1");
    }

}
