package org.example.Clases;

public class UserService {
    private Logger logger = Logger.getInstance();

    public void loginUser(String user) {
        logger.log("UserService: Usuario " + user + " ha iniciado sesión");
    }

    public void logoutUser(String user) {
        logger.log("UserService: Usuario " + user + " ha cerrado sesión");
    }
}
