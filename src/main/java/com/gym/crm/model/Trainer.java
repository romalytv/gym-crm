package com.gym.crm.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Trainer extends User {

    private Long userId;
    private TrainingType specialization;
}
