package com.gym.crm.model;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Trainee extends User {

    private Long userId;
    private LocalDate dateOfBirth;
    private String address;
}
