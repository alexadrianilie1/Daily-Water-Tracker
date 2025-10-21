package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JCheckBox;

/**
 * Clasa SignUp reprezinta interfata grafica pentru autentificarea utilizatorului
 * in aplicatia Daily Water Tracker.
 * 
 * <p>Contine campuri pentru introducerea numelui de utilizator a parolei,a inaltimii,a greutatii si a activitatii fizice,precum si
 * butoane pentru inregistrare si intoarcere la ecranul de log in, precum si functionalitati pentru gestionarea
 * evenimentelor corespunzatoare.</p>
 * 
 * @author [Ilie Alexandru Adrian]
 * @version 1.0
 */

public class SignUp extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField usernameTextBox;
	private JPasswordField passwordField;
	private JLabel confimPasswordLabel;
	private JPasswordField confimPasswordField;
	private JLabel signUpTitle;
	private JButton createAccountBtn;
	private JButton backBtn;
	private JLabel errorLabel;
	private JLabel designLabel;
	private JTextField heightTextBox;
	private JLabel lblWeightinCm;
	private JTextField weightTextBox;
	private JLabel lblKg;
	private JLabel lblP;
	private JCheckBox sedentaryCheckBox;
	private JCheckBox moderateCheckBox;
	private JCheckBox intenseCheckBox;
	/**
     * Constructor pentru crearea ferestrei SignUp.
     * Initializeaza componentele interfetei grafice.
     */
	public SignUp() {
		setAlwaysOnTop(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 510, 539);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		signUpTitle = new JLabel("SIGN UP");
		signUpTitle.setHorizontalAlignment(SwingConstants.CENTER);
		signUpTitle.setFont(new Font("Tahoma", Font.BOLD, 25));
		signUpTitle.setBounds(10, 10, 476, 46);
		contentPane.add(signUpTitle);
		
		JLabel usernameLabel = new JLabel("Username *");
		usernameLabel.setHorizontalAlignment(SwingConstants.CENTER);
		usernameLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		usernameLabel.setBounds(132, 117, 99, 13);
		contentPane.add(usernameLabel);
		
		usernameTextBox = new JTextField();
		usernameTextBox.setHorizontalAlignment(SwingConstants.LEFT);
		usernameTextBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		usernameTextBox.setBounds(232, 111, 199, 19);
		contentPane.add(usernameTextBox);
		usernameTextBox.setColumns(10);
		
		JLabel passwordLabel = new JLabel("Password *");
		passwordLabel.setHorizontalAlignment(SwingConstants.CENTER);
		passwordLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		passwordLabel.setBounds(132, 142, 99, 13);
		contentPane.add(passwordLabel);
		
		passwordField = new JPasswordField();
		passwordField.setFont(new Font("Tahoma", Font.PLAIN, 12));
		passwordField.setHorizontalAlignment(SwingConstants.LEFT);
		passwordField.setBounds(232, 140, 199, 19);
		contentPane.add(passwordField);
		
		confimPasswordLabel = new JLabel("Confirm password *");
		confimPasswordLabel.setHorizontalAlignment(SwingConstants.CENTER);
		confimPasswordLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		confimPasswordLabel.setBounds(61, 165, 170, 21);
		contentPane.add(confimPasswordLabel);
		
		confimPasswordField = new JPasswordField();
		confimPasswordField.setFont(new Font("Tahoma", Font.PLAIN, 12));
		confimPasswordField.setHorizontalAlignment(SwingConstants.LEFT);
		confimPasswordField.setBounds(232, 169, 199, 19);
		contentPane.add(confimPasswordField);
		
		createAccountBtn = new JButton("Create account");
		createAccountBtn.setForeground(new Color(255, 255, 255));
		createAccountBtn.setBackground(new Color(0, 128, 192));
		createAccountBtn.setFont(new Font("Tahoma", Font.BOLD, 16));
		createAccountBtn.setBounds(232, 366, 170, 36);
		contentPane.add(createAccountBtn);
		
		backBtn = new JButton("Back");
		backBtn.setForeground(new Color(255, 255, 255));
		backBtn.setBackground(new Color(0, 128, 192));
		backBtn.setFont(new Font("Tahoma", Font.BOLD, 16));
		backBtn.setBounds(232, 412, 85, 36);
		contentPane.add(backBtn);
		
		errorLabel = new JLabel("");
		errorLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
		errorLabel.setForeground(new Color(255, 0, 0));
		errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
		errorLabel.setBounds(51, 467, 380, 13);
		contentPane.add(errorLabel);
		
		designLabel = new JLabel("");
		designLabel.setBackground(new Color(0, 128, 192));
		designLabel.setBounds(0, 51, 496, 5);
		designLabel.setOpaque(true);
		contentPane.add(designLabel);
		
		JLabel lblHeightinCm = new JLabel("Height (in cm) *");
		lblHeightinCm.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeightinCm.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblHeightinCm.setBounds(61, 196, 170, 21);
		contentPane.add(lblHeightinCm);
		
		heightTextBox = new JTextField();
		heightTextBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		heightTextBox.setBounds(232, 196, 74, 19);
		contentPane.add(heightTextBox);
		heightTextBox.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("cm");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblNewLabel.setBounds(316, 202, 45, 13);
		contentPane.add(lblNewLabel);
		
		lblWeightinCm = new JLabel("Weight (in kg) *");
		lblWeightinCm.setHorizontalAlignment(SwingConstants.CENTER);
		lblWeightinCm.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblWeightinCm.setBounds(61, 227, 170, 21);
		contentPane.add(lblWeightinCm);
		
		weightTextBox = new JTextField();
		weightTextBox.setFont(new Font("Tahoma", Font.PLAIN, 12));
		weightTextBox.setColumns(10);
		weightTextBox.setBounds(232, 227, 74, 19);
		contentPane.add(weightTextBox);
		
		lblKg = new JLabel("kg");
		lblKg.setFont(new Font("Tahoma", Font.PLAIN, 10));
		lblKg.setBounds(316, 233, 45, 13);
		contentPane.add(lblKg);
		
		lblP = new JLabel("Physical activity *");
		lblP.setHorizontalAlignment(SwingConstants.CENTER);
		lblP.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblP.setBounds(61, 258, 170, 21);
		contentPane.add(lblP);
		
		sedentaryCheckBox = new JCheckBox("Sedentary");
		sedentaryCheckBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
		sedentaryCheckBox.setHorizontalAlignment(SwingConstants.LEFT);
		sedentaryCheckBox.setBounds(224, 254, 93, 21);
		contentPane.add(sedentaryCheckBox);
		
	    moderateCheckBox = new JCheckBox("Moderate");
		moderateCheckBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
		moderateCheckBox.setHorizontalAlignment(SwingConstants.LEFT);
		moderateCheckBox.setBounds(224, 277, 93, 21);
		contentPane.add(moderateCheckBox);
		
		intenseCheckBox = new JCheckBox("Intense");
		intenseCheckBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
		intenseCheckBox.setHorizontalAlignment(SwingConstants.LEFT);
		intenseCheckBox.setBounds(224, 300, 93, 21);
		contentPane.add(intenseCheckBox);
	}
	
	/**
	 * Returneaza username-ul introdus.
	 * 
	 * @return Numele de utilizator.
	 */
	public String getUsername()
	{
		return this.usernameTextBox.getText();
	}
	
	/**
	 * Returneaza parola introdusa.
	 * 
	 * @return Parola.
	 */
	@SuppressWarnings("deprecation")
	public String getPassword()
	{
		return this.passwordField.getText();
	}
	
	/**
	 * Returneaza confirmarea parolei.
	 * 
	 * @return Parola confirmata.
	 */
	@SuppressWarnings("deprecation")
	public String getConfimPassword()
	{
		return this.confimPasswordField.getText();
	}
	
	/**
	 * Returneaza inaltimea introdusa.
	 * 
	 * @return Inaltimea.
	 */
	public String getHeightTextBox()
	{
		return this.heightTextBox.getText();
	}
	
	/**
	 * Returneaza greutatea introdusa.
	 * 
	 * @return Greutatea.
	 */
	public String getWeightTextBox()
	{
		return this.weightTextBox.getText();
	}
	
	/**
	 * Verifica daca este bifata optiunea "Sedentar".
	 * 
	 * @return True daca este bifata, altfel false.
	 */
	public boolean isSedentaryChecked()
	{
		return this.sedentaryCheckBox.isSelected();
	}
	
	/**
	 * Verifica daca este bifata optiunea "Moderata".
	 * 
	 * @return True daca este bifata, altfel false.
	 */
	public boolean isModerateChecked()
	{
		return this.moderateCheckBox.isSelected();
	}
	
	/**
	 * Verifica daca este bifata optiunea "Intensa".
	 * 
	 * @return True daca este bifata, altfel false.
	 */
	public boolean isIntenseChecked()
	{
		return this.intenseCheckBox.isSelected();
	}
	
	/**
	 * Seteaza inaltimea in campul corespunzator.
	 * 
	 * @param height Inaltimea.
	 */
	public void setHeightTextBox(String height)
	{
		this.heightTextBox.setText(height);
	}
	
	/**
	 * Seteaza greutatea in campul corespunzator.
	 * 
	 * @param weight Greutatea.
	 */
	public void setWeightTextBox(String weight)
	{
		this.weightTextBox.setText(weight);
	}
	
	/**
	 * Seteaza starea casetei de selectie "Sedentar".
	 * 
	 * @param state Starea.
	 */
	public void setSendentaryCheckBox(boolean state)
	{
		this.sedentaryCheckBox.setSelected(state);
	}
	
	/**
	 * Seteaza starea casetei de selectie "Moderate".
	 * 
	 * @param state Starea.
	 */
	public void setModerateCheckBox(boolean state)
	{
		this.moderateCheckBox.setSelected(state);
	}
	
	/**
	 * Seteaza starea casetei de selectie "Intense".
	 * 
	 * @param state Starea.
	 */
	public void setIntenseCheckBox(boolean state)
	{
		this.intenseCheckBox.setSelected(state);
	}
	
	/**
	 * Adauga un eveniment pentru butonul de intoarcere.
	 * 
	 * @param event Evenimentul care trebuie adaugat.
	 */
	public void addEventBackBtn(ActionListener event)
	{
		backBtn.addActionListener(event);
	}
	
	/**
	 * Adauga un eveniment pentru butonul de creare cont.
	 * 
	 * @param event Evenimentul care trebuie adaugat.
	 */
	public void addEventCreateAccBtn(ActionListener event)
	{
		createAccountBtn.addActionListener(event);
	}
	
	/**
	 * Seteaza mesajul de eroare.
	 * 
	 * @param eroare Mesajul de eroare.
	 */
	public void setErrorLabel(String eroare)
	{
		this.errorLabel.setText(eroare);
	}
	
	/**
	 * Seteaza username-ul in campul corespunzator.
	 * 
	 * @param username Numele de utilizator.
	 */
	public void setUsername(String username)
	{
		this.usernameTextBox.setText(username);
	}
	
	/**
	 * Seteaza parola in campul corespunzator.
	 * 
	 * @param password Parola.
	 */
	public void setPassword(String password)
	{
		this.passwordField.setText(password);
	}
	
	/**
	 * Seteaza confirmarea parolei in campul corespunzator.
	 * 
	 * @param confirmPassword Parola confirmata.
	 */
	public void setConfimPassword(String confirmPassword)
	{
		this.confimPasswordField.setText(confirmPassword);
	}
	
	/**
	 * Seteaza culoarea etichetei de eroare.
	 * 
	 * @param color Culoarea dorita (ex: "verde", "rosu").
	 */
	public void setErrorLabelColor(String color)
	{
		if(color == "green")
			this.errorLabel.setForeground(new Color(0,128,64));
		else if(color == "red")
			this.errorLabel.setForeground(new Color(255,0,0));
	}
	
	/**
	 * Returneaza mesajul de eroare
	 * @return mesaj de eroare
	 */
	public String getErrorLabel()
	{
		return this.errorLabel.getText();
	}
	
	/**
	 * Returneaza butonul de creare a contului
	 * @return butonul de creare a contului
	 */
	public JButton getCreateAccountBtn()
	{
		return this.createAccountBtn;
	}
	
	/**
	 * Returneaza butonul de back
	 * @return butonul de back
	 */
	public JButton getBackBtn()
	{
		return this.backBtn;
	}
	
	/**
	 * Returneaza checkbox-ul Sedentary
	 * @return checkbox-ul Sedentary
	 */
	public JCheckBox getSedentaryCheckBox()
	{
		return this.sedentaryCheckBox;
	}
	
	/**
	 * Returneaza checkbox-ul Moderate
	 * @return checkbox-ul Moderate
	 */
	public JCheckBox getModerateCheckBox()
	{
		return this.moderateCheckBox;
	}
	
	/**
	 * Returneaza checkbox-ul Intense
	 * @return checkbox-ul Intense
	 */
	public JCheckBox getIntenseCheckBox()
	{
		return this.intenseCheckBox;
	}
}
