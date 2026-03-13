package dev.benish.emailservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    private String from;
    private String to;
    private String subject;
    private String message;
}
