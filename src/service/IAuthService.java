package service;

import models.User;

public interface IAuthService {
    User login();
    void signup();
}