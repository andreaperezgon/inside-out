package org.factoriaf5.project_inside_out.service;

public class AuthenticationService {

    private static final String PASSWORD = "insideout123";

    public boolean authenticate(String password) {
        return PASSWORD.equals(password);
    }
}