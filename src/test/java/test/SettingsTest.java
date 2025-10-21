package test;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import view.Settings;

class SettingsTest {

	private Settings settings;
	
	@BeforeEach
	void setUp()  {
		settings = new Settings();
	}

    @Test
    public void testSetHeightTextBox() {
        // Given
        String height = "180";

        // When
        settings.setHeightTextBox(height);

        // Then
        assertEquals("180", settings.getHeightTextBox());
    }

    @Test
    public void testGetHeightTextBox() {
        // Given
        settings.setHeightTextBox("180");

        // When
        String result = settings.getHeightTextBox();

        // Then
        assertEquals("180", result);
    }

    @Test
    public void testSetWeightTextBox() {
        // Given
        String weight = "75";

        // When
        settings.setWeightTextBox(weight);

        // Then
        assertEquals("75", settings.getWeightTextBox());
    }

    @Test
    public void testGetWeightTextBox() {
        // Given
        settings.setWeightTextBox("75");

        // When
        String result = settings.getWeightTextBox();

        // Then
        assertEquals("75", result);
    }

    @Test
    public void testSetGoalTextBox() {
        // Given
        String goal = "2500";

        // When
        settings.setGoalTextBox(goal);

        // Then
        assertEquals("2500", settings.getGoalTextBox());
    }

    @Test
    public void testGetGoalTextBox() {
        // Given
        settings.setGoalTextBox("2500");

        // When
        String result = settings.getGoalTextBox();

        // Then
        assertEquals("2500", result);
    }

    @Test
    public void testCheckSedentaryCheckBox() {
        // Given
        settings.checkSedentaryCheckBox(true);

        // When
        boolean isSelected = settings.isSedentaryChecked();

        // Then
        assertTrue(isSelected);
    }

    @Test
    public void testIsSedentaryChecked() {
        // Given
        settings.checkSedentaryCheckBox(true);

        // When
        boolean result = settings.isSedentaryChecked();

        // Then
        assertTrue(result);
    }

    @Test
    public void testCheckModerateCheckBox() {
        // Given
        settings.checkModerateCheckBox(true);

        // When
        boolean isSelected = settings.isModerateCheked();

        // Then
        assertTrue(isSelected);
    }

    @Test
    public void testIsModerateChecked() {
        // Given
        settings.checkModerateCheckBox(true);

        // When
        boolean result = settings.isModerateCheked();

        // Then
        assertTrue(result);
    }

    @Test
    public void testCheckIntenseCheckBox() {
        // Given
        settings.checkIntenseCheckBox(true);

        // When
        boolean isSelected = settings.isIntenseChecked();

        // Then
        assertTrue(isSelected);
    }

    @Test
    public void testIsIntenseChecked() {
        // Given
        settings.checkIntenseCheckBox(true);
        // When
        boolean result = settings.isIntenseChecked();

        // Then
        assertTrue(result);
    }

    @Test
    public void testAddEventBackBtn() {
        // Test adding an event listener to the Back button
        settings.addEventBackBtn(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                assertNotNull(e); // Ensure that ActionEvent is not null
            }
        });

        // Simulate clicking the Back button
        ActionEvent event = new ActionEvent(settings.getBackBtn(), ActionEvent.ACTION_PERFORMED, "Back");
        for (ActionListener listener : settings.getBackBtn().getActionListeners()) {
            listener.actionPerformed(event);
        }
    }

    @Test
    public void testAddEventConfirmBtn() {
        // Test adding an event listener to the Confirm button
        settings.addEventConfirmBtn(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                assertNotNull(e); // Ensure that ActionEvent is not null
            }
        });

        // Simulate clicking the Confirm button
        ActionEvent event = new ActionEvent(settings.getConfirmBtn(), ActionEvent.ACTION_PERFORMED, "Confirm");
        for (ActionListener listener : settings.getConfirmBtn().getActionListeners()) {
            listener.actionPerformed(event);
        }
    }

}
