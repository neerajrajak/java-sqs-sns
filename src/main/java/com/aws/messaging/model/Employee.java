package com.aws.messaging.model;

import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.*;

@Data
@Builder
public class Employee {
    private long id;
    private String firstName;
    private String lastName;
    private String emailId;
}
