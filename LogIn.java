package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import org.junit.jupiter.api.Test;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


/**
 * Clasa LogIn reprezinta interfata grafica pentru logarea utilizatorului
 * in aplicatia Daily Water Tracker.
 * 
 * <p>Contine campuri pentru introducerea numelui de utilizator si a parolei,
 * butoane pentru logare si inregistrare, precum si functionalitati pentru gestionarea
 * evenimentelor corespunzatoare.</p>
 * 
 * @author [Ilie Alexandru Adrian]
 * @version 1.0
 */
public class LogIn extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField usernameTextBox;
    private JPasswordField passwordField;
    private JButton signUpBtn;
    private JButton logInBtn;
    private JLabel logInTitle;
    private JLabel errorLabel;
    private JLabel designLabel;

    /**
     * Constructor pentru crearea ferestrei LogIn.
     * Initializeaza componentele interfetei grafice.
     */
    public LogIn() {
        // Setari initiale pentru fereastra
        setTitle("Daily Water Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 525, 383);
        
        // Crearea panoului principal
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        // Configurarea titlului de logare
        logInTitle = new JLabel("LOG IN");
        logInTitle.setHorizontalAlignment(SwingConstants.CENTER);
        logInTitle.setFont(new Font("Tahoma", Font.BOLD, 25));
        logInTitle.setBounds(10, 10, 491, 47);
        contentPane.add(logInTitle);
        
        // Label si camp pentru numele de utilizator
        JLabel usernameLaber = new JLabel("Username");
        usernameLaber.setFont(new Font("Tahoma", Font.BOLD, 18));
        usernameLaber.setHorizontalAlignment(SwingConstants.CENTER);
        usernameLaber.setBounds(125, 126, 135, 13);
        contentPane.add(usernameLaber);
        
        usernameTextBox = new JTextField();
        usernameTextBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
        usernameTextBox.setToolTipText("Username");
        usernameTextBox.setHorizontalAlignment(SwingConstants.LEFT);
        usernameTextBox.setBounds(245, 123, 155, 19);
        contentPane.add(usernameTextBox);
        usernameTextBox.setColumns(10);
        
        // Label si camp pentru parola
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        passwordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        passwordLabel.setBounds(125, 149, 135, 13);
        contentPane.add(passwordLabel);
        
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        passwordField.setToolTipText("Password");
        passwordField.setHorizontalAlignment(SwingConstants.LEFT);
        passwordField.setBounds(245, 146, 155, 19);
        contentPane.add(passwordField);
        
        // Buton pentru logare
        logInBtn = new JButton("Log In");
        logInBtn.setForeground(new Color(255, 255, 255));
        logInBtn.setBackground(new Color(0, 128, 192));
        logInBtn.setFont(new Font("Tahoma", Font.BOLD, 18));
        logInBtn.setBounds(207, 191, 101, 29);
        contentPane.add(logInBtn);
        
        // Buton pentru inregistrare
        signUpBtn = new JButton("Sign Up");
        signUpBtn.setForeground(new Color(255, 255, 255));
        signUpBtn.setBackground(new Color(0, 128, 192));
        signUpBtn.setFont(new Font("Tahoma", Font.BOLD, 18));
        signUpBtn.setBounds(192, 230, 128, 29);
        contentPane.add(signUpBtn);
        
        // Label pentru afisarea mesajelor de eroare
        errorLabel = new JLabel("");
        errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
        errorLabel.setForeground(new Color(255, 0, 0));
        errorLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
        errorLabel.setBounds(125, 269, 275, 19);
        contentPane.add(errorLabel);
        
        // Element grafic decorativ
        designLabel = new JLabel("");
        designLabel.setBackground(new Color(0, 128, 192));
        designLabel.setBounds(0, 53, 511, 4);
        designLabel.setOpaque(true);
        contentPane.add(designLabel);
    }
    
     

    /**
     * Returneaza numele de utilizator introdus.
     * 
     * @return String ce reprezinta numele de utilizator.
     */
    public String getUsername() {
        return this.usernameTextBox.getText();
    }

    /**
     * Returneaza parola introdusa.
     * 
     * @return String ce reprezinta parola.
     */
    @SuppressWarnings("deprecation")
    public String getPassword() {
        return this.passwordField.getText();
    }

    /**
     * Adauga un event listener pentru butonul de Log In.
     * 
     * @param event ActionListener pentru butonul Log In.
     */
    public void addEventLogIn(ActionListener event) {
        logInBtn.addActionListener(event);
    }

    /**
     * Adauga un event listener pentru butonul de Sign Up.
     * 
     * @param event ActionListener pentru butonul Sign Up.
     */
    public void addEventSignUp(ActionListener event) {
        signUpBtn.addActionListener(event);
    }

    /**
     * Seteaza mesajul pentru eticheta de eroare.
     * 
     * @param eroare Mesajul de eroare de afisat.
     */
    public void setErrorLabel(String eroare) {
        errorLabel.setText(eroare);
    }
    
    public JLabel getErrorLabel()
    {
    	return this.errorLabel;
    }

    /**
     * Seteaza textul din campul pentru parola.
     * 
     * @param password Parola de setat.
     */
    public void setPasswordField(String password) {
        passwordField.setText(password);
    }

    /**
     * Seteaza textul din campul pentru numele de utilizator.
     * 
     * @param username Numele de utilizator de setat.
     */
    public void setUsernameTextBox(String username) {
        usernameTextBox.setText(username);
    }
    
    /**
     * Returneaza butonul de Log In
     * @return butonul de Log In
     */
    public JButton getLogInBtn()
    {
    	return this.logInBtn;
    }
    
    /**
     * Returneaza butonul de Sign Up
     * @return butonul de Sign Up
     */
    public JButton getSignUpBtn()
    {
    	return this.signUpBtn;
    }
}
