package com.mollel.ardhi.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name="Land")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Land {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID Id;

    private String plotNo;
    private String Region;
    private String landUse;

    private boolean isRegistered;



}
