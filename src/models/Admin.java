package models;

import enumaration.UserType;

public class Admin extends User{
    public Admin(String name, String email, String password, int phoneNo){
        super(name,email,password,phoneNo, UserType.ADMIN);
    }
}
