package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import view.LogIn;
import view.SignUp;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignUpTest {

    private SignUp signUp;

    @BeforeEach
    public void setUp() {
        signUp = new SignUp();
    }

    @Test
    public void testGetUsername() {
        signUp.setUsername("testuser");
        assertEquals("testuser", signUp.getUsername());
    }

    @Test
    public void testGetPassword() {
        signUp.setPassword("password123");
        assertEquals("password123", signUp.getPassword());
    }

    @Test
    public void testSetErrorLabel() {
        signUp.setErrorLabel("Username or password is incorrect.");
        assertEquals("Username or password is incorrect.", signUp.getErrorLabel());
    }


    @Test
    public void testAddEventLogIn() {
       signUp.addEventCreateAccBtn(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                assertNotNull(e); // verific ca ActionEvent nu este null
            }
        });

        // creaza un obiect ActionEvent pentru simularea unui click
        ActionEvent event = new ActionEvent(signUp.getCreateAccountBtn(), ActionEvent.ACTION_PERFORMED, "SignUp");
        
        // simuleaza un click pe butonul de logare, adica invoca actionPerformed cu un obiect valid
        for (ActionListener listener : signUp.getCreateAccountBtn().getActionListeners()) {
            listener.actionPerformed(event);
        }
    }

    @Test
    public void testAddEventSignUp() {
        signUp.addEventBackBtn(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                assertNotNull(e); // verifica ca ActionEvent nu este null
            }
        });

        // creaza un obiect ActionEvent pentru simularea unui click
        ActionEvent event = new ActionEvent(signUp.getBackBtn(), ActionEvent.ACTION_PERFORMED, "Back");
        
        // simuleaza un click pe butonul de sign-up, adica invoca actionPerformed cu un obiect valid
        for (ActionListener listener : signUp.getBackBtn().getActionListeners()) {
            listener.actionPerformed(event);
        }
    }

    @Test
    public void testSetUsernameTextBox() {
        signUp.setUsername("newUser");
        assertEquals("newUser", signUp.getUsername());
    }

    @Test
    public void testSetPasswordField() {
    	signUp.setPassword("newPassword");
        assertEquals("newPassword", signUp.getPassword());
    }
    
    @Test
    public void testGetConfirmPassword()
    {
    	signUp.setConfimPassword("password123");
    	assertEquals("password123", signUp.getConfimPassword());
    }
    
    @Test
    public void testSetConfirmPassword()
    {
    	signUp.setConfimPassword("password123");
    	assertEquals("password123", signUp.getConfimPassword());
    }
    
    @Test
    public void testIsCheckBoxSedentaryChecked()
    {
    	signUp.setSendentaryCheckBox(true);
    	assertEquals(true,signUp.getSedentaryCheckBox().isSelected());
    }
    
    @Test
    public void testIsCheckBoxModerateChecked()
    {
    	signUp.setModerateCheckBox(true);
    	assertEquals(true,signUp.getModerateCheckBox().isSelected());
    }
    
    @Test
    public void testIsCheckBoxIntenseChecked()
    {
    	signUp.setIntenseCheckBox(true);
    	assertEquals(true,signUp.getIntenseCheckBox().isSelected());
    }
    
    @Test
    public void testSetHeight()
    {
    	signUp.setHeightTextBox("180");
    	assertEquals("180",signUp.getHeightTextBox());
    }
    
    @Test
    public void testSetWeight()
    {
    	signUp.setWeightTextBox("70");
    	assertEquals("70",signUp.getWeightTextBox());
    }
    
}
