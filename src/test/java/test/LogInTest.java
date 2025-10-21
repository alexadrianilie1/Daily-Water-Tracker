package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import view.LogIn;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LogInTest {

    private LogIn logIn;

    @BeforeEach
    public void setUp() {
        logIn = new LogIn();
    }

    @Test
    public void testGetUsername() {
        logIn.setUsernameTextBox("testuser");
        assertEquals("testuser", logIn.getUsername());
    }

    @Test
    public void testGetPassword() {
        logIn.setPasswordField("password123");
        assertEquals("password123", logIn.getPassword());
    }

    @Test
    public void testSetErrorLabel() {
        logIn.setErrorLabel("Username or password is incorrect.");
        assertEquals("Username or password is incorrect.", logIn.getErrorLabel().getText());
    }


    @Test
    public void testAddEventLogIn() {
        logIn.addEventLogIn(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                assertNotNull(e); // verific ca ActionEvent nu este null
            }
        });

        // creaza un obiect ActionEvent pentru simularea unui click
        ActionEvent event = new ActionEvent(logIn.getLogInBtn(), ActionEvent.ACTION_PERFORMED, "LogIn");
        
        // simuleaza un click pe butonul de logare, adica invoca actionPerformed cu un obiect valid
        for (ActionListener listener : logIn.getLogInBtn().getActionListeners()) {
            listener.actionPerformed(event);
        }
    }

    @Test
    public void testAddEventSignUp() {
        logIn.addEventSignUp(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                assertNotNull(e); // verifica ca ActionEvent nu este null
            }
        });

        // creaza un obiect ActionEvent pentru simularea unui click
        ActionEvent event = new ActionEvent(logIn.getSignUpBtn(), ActionEvent.ACTION_PERFORMED, "SignUp");
        
        // simuleaza un click pe butonul de sign-up, adica invoca actionPerformed cu un obiect valid
        for (ActionListener listener : logIn.getSignUpBtn().getActionListeners()) {
            listener.actionPerformed(event);
        }
    }

    @Test
    public void testSetUsernameTextBox() {
        logIn.setUsernameTextBox("newUser");
        assertEquals("newUser", logIn.getUsername());
    }

    @Test
    public void testSetPasswordField() {
        logIn.setPasswordField("newPassword");
        assertEquals("newPassword", logIn.getPassword());
    }
}
