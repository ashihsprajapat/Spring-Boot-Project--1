package com.example.demo.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.groups.Default;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Bean;

import java.util.Date;

//lombok
@Entity
@Table(name = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class userEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email ;
    private Long otp;

    @Column( columnDefinition = "BOOLEAN DEFAULT FALSE" ,nullable = true)
    private  Boolean isVerify=false;

    @Column(nullable = false)
    private Date dob;

    @Column(nullable = true)
    private Date validTime;

    @Column(nullable = true)
    private Long number;
    private String password;
    private String address;


}
// create table users (
//id  bigint primery key ,
//name varchar(255) not null,
//email varchar(255) Not null unique,
//password varChar(255) ,
//otp bigint
//dob date,
//number bigint,
//validTime date,
//isVerify boolean default false not null,
// address varchar(255) )

