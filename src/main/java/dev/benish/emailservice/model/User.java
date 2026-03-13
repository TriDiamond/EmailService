package dev.benish.emailservice.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {
    private String from;
    private String to;
    private String subject;
    private String message;
}
