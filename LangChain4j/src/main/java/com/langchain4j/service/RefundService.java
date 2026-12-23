package com.langchain4j.service;

import com.langchain4j.model.RefundPolicy;
import com.langchain4j.repositories.RefundPolicyRepository;
import org.springframework.stereotype.Service;

@Service
public class RefundService {

    private RefundPolicyRepository repository;
    public RefundService(RefundPolicyRepository repository) {
        this.repository = repository;
    }

    public RefundPolicy checkEligibility(String orderSatus){
        System.out.println("Refund Service-->Checking Status :" +orderSatus);
        return repository.findByOrderStatus(orderSatus).orElseThrow(
                ()->new RuntimeException("Refund Policy Not Found For This" +orderSatus));

    }
}
