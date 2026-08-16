package com.harsh.collegemanagementsystem.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String registrationId;

    @Column(length = 1000)
    private String message;

    @Column(length = 2000)
    private String reply;
}
