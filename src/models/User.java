package models;

import enumaration.UserType;

public abstract class User {
    private String userId;
    private String name;
    private String email;
    private String password;
    private int phoneNo;
    private int loyaltyPoints=0;
    private UserType userType;
    private static Integer counter=0;

    public User(String name, String email, String password, int phoneNo, UserType userType) {
        this.userId=(++counter).toString();
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNo = phoneNo;
        this.userType = userType;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(int phoneNo) {
        this.phoneNo = phoneNo;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", phoneNo=" + phoneNo +
                ", loyaltyPoints=" + loyaltyPoints +
                ", userType=" + userType +
                '}';
    }
}
