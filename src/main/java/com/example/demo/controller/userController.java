package com.example.demo.controller;


import com.example.demo.Entity.userEntity;
import com.example.demo.services.userServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/user")
public class userController {

    @Autowired
    public userServices userServices;

    userEntity User;


    @GetMapping
    public  ResponseEntity<List<userEntity>> getAllUsers(){
        return  ResponseEntity.status(HttpStatus.OK).body(userServices.getAllUser());
    }

    @PostMapping
    public ResponseEntity<userEntity> cerateUser(  @RequestBody userEntity user){
        try{

           userEntity newUser= userServices.createUser(user);
           if(newUser == null)
                return  ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(null);
           return  ResponseEntity.status(HttpStatus.CREATED).body(newUser);
        }catch (Exception e){
            System.out.println(" error in controller "+e.getMessage());
            throw e;

        }

    }

    @PutMapping("/{id}")
    public  ResponseEntity<userEntity> updateUser( @PathVariable Long id,  @RequestBody userEntity newUser){
        try {
            userEntity findUser= userServices.updateUser(id,newUser);
            System.out.println("find user values is "+findUser);
            if(findUser == null) {
                System.out.println("Bed getways");
                return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(null);
            }
            return  ResponseEntity.status(HttpStatus.OK).body(findUser);
        }catch (Exception e){
            throw e;
        }
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Integer>> userCount(){
        int c=  userServices.count();
        HashMap<String, Integer> res= new HashMap<>();
        res.put("Count", c);
        return   ResponseEntity.status(HttpStatus.OK).body( res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<userEntity> getById(@PathVariable Long id){
        try{
            userEntity findUser= userServices.getById(id);
            if(findUser == null)
                return  ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(null);
            return  ResponseEntity.status(HttpStatus.OK).body(findUser);
        }catch (Exception e){
            throw e;
        }
    }






}
