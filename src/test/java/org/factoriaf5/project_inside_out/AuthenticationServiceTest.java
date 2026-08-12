package org.factoriaf5.project_inside_out;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.factoriaf5.project_inside_out.service.AuthenticationService;
import org.junit.jupiter.api.Test;

public class AuthenticationServiceTest {

    @Test
    void shouldAuthenticateWithCorrectPassword() {

        AuthenticationService authenticationService =
                new AuthenticationService();

        boolean authenticated =
                authenticationService.authenticate("insideout123");

        assertTrue(authenticated);
    }

    @Test
    void shouldRejectIncorrectPassword() {

        AuthenticationService authenticationService =
                new AuthenticationService();

        boolean authenticated =
                authenticationService.authenticate("incorrecta");

        assertFalse(authenticated);
    }
}