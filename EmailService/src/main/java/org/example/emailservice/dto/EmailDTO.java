package org.example.emailservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailDTO {

    private String from;
    private String to;
    private String subject;
    private String body;

}
