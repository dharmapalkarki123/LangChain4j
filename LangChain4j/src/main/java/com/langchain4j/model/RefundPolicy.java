package com.langchain4j.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "refund_policy")
public class RefundPolicy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderStatus;

    private boolean eligible;

    private String message;


}
