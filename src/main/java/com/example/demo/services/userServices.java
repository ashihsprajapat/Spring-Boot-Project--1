package com.example.demo.services;

import  com.example.demo.respostory.userRespostory;
import com.example.demo.Entity.userEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Component
public class userServices {

    @Autowired
    private userRespostory userRepostory;

    //get by id
    public  userEntity getById(Long id){
        try{
            Optional<userEntity> user=  userRepostory.findById(id);
            // select * from users where id = ?
            if(user.isPresent()){
                return  user.get();
            }

            return  null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    // get all users
    public List<userEntity>  getAllUser(){
        try{

            List<userEntity> users =  userRepostory.findAll();
            // select * from  users ;
            return  users;

        }catch (Exception e){
            System.out.println(e.getMessage());
            throw e;
        }
    }

    //create users
    public  userEntity createUser(userEntity user){
        try{


        Optional<userEntity> findUser = userRepostory.findByEmail(user.getEmail());
        //  select * from users where email = ?
        if(findUser.isPresent()){
            userEntity u = findUser.get();

            System.out.println("user already exist");
            return null ;
        }

       return  userRepostory.save(user);
        }catch (Exception e){
            System.out.println("error occur ---->"+e.getMessage());
            throw e;
        }
    }

    //update user
    public  userEntity updateUser(Long id, userEntity newuser){
        try {

                userEntity user= userRepostory.getReferenceById(id);
                if(user == null){
                    System.out.println("user not  found by this id");
                    return  new userEntity();
                }
                user.setName(newuser.getName());
                user.setEmail(newuser.getEmail());
                user.setPassword(newuser.getPassword());
                if(newuser.getAddress() != null)
                    user.setAddress(newuser.getAddress());
                if(newuser.getDob() != null)
                    user.setDob(newuser.getDob());

                userRepostory.save(user);
                //INSERT INTO users (name,email,password,dob,number,otp,is_verify,valid_time,address)
            //VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?);
            //UPDATE users SET name=?, email=?, ... WHERE id=?;
                return user;

        }catch (Exception e){
            throw e;
        }
    }

    // count of users
    public  int count(){
          List<userEntity>users= userRepostory.findAll();
        return users.size();
    }
}
