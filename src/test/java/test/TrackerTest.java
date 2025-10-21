package test;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import view.Tracker;

class TrackerTest {

	private Tracker tracker;
	@BeforeEach
	void setUp(){
		tracker = new Tracker();
	}
	
	@Test
	public void testSetErrorLabel()
	{
		tracker.setErrorLabel("Eroare");
		assertEquals("Eroare",tracker.getErrorLabel().getText());
	}
	
	@Test
	public void testGetErrorLabel()
	{
		tracker.setErrorLabel("Eroare");
		assertEquals("Eroare",tracker.getErrorLabel().getText());
	}
	
	@Test
	public void testSetErrorLabelColor()
	{
		tracker.setErrorLabelColor("red");
		assertEquals(Color.RED,tracker.getErrorLabel().getForeground());
		
		tracker.setErrorLabelColor("green");
		assertEquals(new Color(0,128,64),tracker.getErrorLabel().getForeground());
		
		tracker.setErrorLabelColor("black");
		assertEquals(Color.BLACK,tracker.getErrorLabel().getForeground());
	}
	
	@Test
	public void TestSetUsernameLabel()
	{
		tracker.setUsernameLabel("Alex");
		assertEquals("Alex",tracker.getUsernameLabel());
	}
	
	@Test
	public void testSetGoalLabel()
	{
		tracker.setGoalLabel("1000");
		assertEquals("1000",tracker.getGoalLabel());
	}
	
	@Test
	public void testProgressCntLabel()
	{
		Integer val = 100;
		tracker.setProgressCntLabel(val);
		assertEquals(val.toString(),tracker.getProgressCntLabel());
	}
	
    @Test
    public void testAddEventLogOut() {
        tracker.addEventLogOutBtn(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                assertNotNull(e); // verific ca ActionEvent nu este null
            }
        });

        // creaza un obiect ActionEvent pentru simularea unui click
        ActionEvent event = new ActionEvent(tracker.getLogOutBtn(), ActionEvent.ACTION_PERFORMED, "LogOut");
        
        // simuleaza un click pe butonul de logare, adica invoca actionPerformed cu un obiect valid
        for (ActionListener listener : tracker.getLogOutBtn().getActionListeners()) {
            listener.actionPerformed(event);
        }
    }
    
    @Test
    public void testAddEventSettings() {
        tracker.addEventSettingsBtn(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                assertNotNull(e); // verific ca ActionEvent nu este null
            }
        });

        // creaza un obiect ActionEvent pentru simularea unui click
        ActionEvent event = new ActionEvent(tracker.getSettingsBtn(), ActionEvent.ACTION_PERFORMED, "LogOut");
        
        // simuleaza un click pe butonul de logare, adica invoca actionPerformed cu un obiect valid
        for (ActionListener listener : tracker.getSettingsBtn().getActionListeners()) {
            listener.actionPerformed(event);
        }
    }
}
