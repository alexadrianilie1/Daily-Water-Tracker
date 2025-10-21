package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import main.Main;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JCheckBox;
import javax.swing.JButton;

/**
 * Clasa Settings reprezinta fereastra de setari din aplicatie. Aceasta permite utilizatorului
 * sa completeze informatii legate de inaltime, greutate, activitate fizica si obiective zilnice.
 * De asemenea, contine butoane pentru a confirma modificarile si pentru a se intoarce la fereastra principala.
 */
public class Settings extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JLabel designLabel;
	private JLabel lblNewLabel_1;
	private JTextField heightTextBox;
	private JLabel lblNewLabel_2;
	private JTextField weightTextBox;
	private JLabel lblNewLabel_3;
	private JCheckBox sedentaryCheckBox;
	private JCheckBox moderateCheckBox;
	private JCheckBox intenseCheckBox;
	private JTextField goalTextBox;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JLabel lblNewLabel_6;
	private JLabel lblNewLabel_7;
	private JButton confirmBtn;
	private JButton backBtn;
	private JLabel userLabel;
	private JLabel errorLabel;

	/**
	 * Constructorul clasei Settings. Creeaza si initializeaza fereastra cu componentele de UI.
	 */
	public Settings() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 560, 480);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel = new JLabel("SETARI");
		lblNewLabel.setBounds(5, 5, 536, 30);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		contentPane.add(lblNewLabel);
		
		designLabel = new JLabel("");
		designLabel.setBackground(new Color(0, 128, 192));
		designLabel.setBounds(0, 33, 546, 5);
		designLabel.setOpaque(true);
		contentPane.add(designLabel);
		
		lblNewLabel_1 = new JLabel("Inaltime");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNewLabel_1.setBounds(187, 85, 70, 19);
		contentPane.add(lblNewLabel_1);
		
		heightTextBox = new JTextField();
		heightTextBox.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		heightTextBox.setBounds(267, 85, 96, 19);
		contentPane.add(heightTextBox);
		heightTextBox.setColumns(10);
		
		lblNewLabel_2 = new JLabel("Greutate");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNewLabel_2.setBounds(187, 114, 80, 19);
		contentPane.add(lblNewLabel_2);
		
		weightTextBox = new JTextField();
		weightTextBox.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		weightTextBox.setColumns(10);
		weightTextBox.setBounds(267, 114, 96, 19);
		contentPane.add(weightTextBox);
		
		lblNewLabel_3 = new JLabel("<html>Activitate<br> Fizica</html>");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNewLabel_3.setBounds(187, 143, 80, 42);
		contentPane.add(lblNewLabel_3);
		
		sedentaryCheckBox = new JCheckBox("Sedentary");
		sedentaryCheckBox.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		sedentaryCheckBox.setBounds(267, 164, 93, 21);
		contentPane.add(sedentaryCheckBox);
		
		moderateCheckBox = new JCheckBox("Moderate");
		moderateCheckBox.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		moderateCheckBox.setBounds(267, 187, 93, 21);
		contentPane.add(moderateCheckBox);
		
		intenseCheckBox = new JCheckBox("Intense");
		intenseCheckBox.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		intenseCheckBox.setBounds(267, 210, 93, 21);
		contentPane.add(intenseCheckBox);
		
		goalTextBox = new JTextField();
		goalTextBox.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		goalTextBox.setColumns(10);
		goalTextBox.setBounds(267, 258, 96, 21);
		contentPane.add(goalTextBox);
		
		lblNewLabel_4 = new JLabel("<html>Obiectiv<br> Zilnic</html>");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNewLabel_4.setBounds(187, 237, 80, 42);
		contentPane.add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("ml");
		lblNewLabel_5.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		lblNewLabel_5.setBounds(373, 264, 45, 13);
		contentPane.add(lblNewLabel_5);
		
		lblNewLabel_6 = new JLabel("cm");
		lblNewLabel_6.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		lblNewLabel_6.setBounds(373, 90, 45, 13);
		contentPane.add(lblNewLabel_6);
		
		lblNewLabel_7 = new JLabel("kg");
		lblNewLabel_7.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		lblNewLabel_7.setBounds(373, 119, 45, 13);
		contentPane.add(lblNewLabel_7);
		
		confirmBtn = new JButton("Confirm");
		confirmBtn.setBackground(new Color(0, 128, 192));
		confirmBtn.setForeground(new Color(255, 255, 255));
		confirmBtn.setFont(new Font("Tahoma", Font.BOLD, 18));
		confirmBtn.setBounds(221, 307, 116, 44);
		contentPane.add(confirmBtn);
		
		backBtn = new JButton("Back");
		backBtn.setForeground(new Color(255, 255, 255));
		backBtn.setBackground(new Color(0, 128, 192));
		backBtn.setFont(new Font("Tahoma", Font.BOLD, 18));
		backBtn.setBounds(221, 361, 116, 44);
		contentPane.add(backBtn);
		
		userLabel = new JLabel();
		userLabel.setHorizontalAlignment(SwingConstants.CENTER);
		userLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		userLabel.setBounds(5, 45, 536, 30);
		contentPane.add(userLabel);
		
		errorLabel = new JLabel("");
		errorLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
		errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
		errorLabel.setBounds(5, 420, 536, 13);
		contentPane.add(errorLabel);
	}
	
	/**
	 * Adauga un listener pentru butonul de "Back".
	 * @param event ActionListener care va fi adaugat butonului de back
	 */
	public void addEventBackBtn(ActionListener event) {
		backBtn.addActionListener(event);
	}
	
	/**
	 * Adauga un listener pentru butonul de "Confirm".
	 * @param event ActionListener care va fi adaugat butonului de confirmare
	 */
	public void addEventConfirmBtn(ActionListener event) {
		confirmBtn.addActionListener(event);
	}
	
	/**
	 * Seteaza textul erorii afisate pe eticheta.
	 * @param s Textul de afisat
	 */
	public void setErrorLabel(String s) {
		errorLabel.setText(s);
	}
	
	/**
	 * Seteaza culoarea textului etichetei de eroare.
	 * @param s Culoarea textului ("green" sau "red")
	 */
	public void setErrorLabelColor(String s) {
		if(s.equals("green")) {
			this.errorLabel.setForeground(new Color(0,128,64));
		} else if(s.equals("red")) {
			this.errorLabel.setForeground(new Color(255,0,0));
		}	
	}
	
	/**
	 * Seteaza textul etichetei cu numele utilizatorului.
	 * @param s Textul de afisat
	 */
	public void setUserLabel(String s) {
		userLabel.setText(s);
	}
	
	/**
	 * Seteaza valoarea inaltimei in caseta de text.
	 * @param s Valoarea inaltimei
	 */
	public void setHeightTextBox(String s) {
		heightTextBox.setText(s);
	}
	
	/**
	 * Obtine valoarea din caseta de text pentru inaltime.
	 * @return Valoarea inaltimei
	 */
	public String getHeightTextBox() {
		return this.heightTextBox.getText();
	}
	
	/**
	 * Seteaza valoarea greutatii in caseta de text.
	 * @param s Valoarea greutatii
	 */
	public void setWeightTextBox(String s) {
		weightTextBox.setText(s);
	}
	
	/**
	 * Obtine valoarea din caseta de text pentru greutate.
	 * @return Valoarea greutatii
	 */
	public String getWeightTextBox() {
		return this.weightTextBox.getText();
	}
	
	/**
	 * Seteaza valoarea obiectivului zilnic in caseta de text.
	 * @param s Valoarea obiectivului zilnic
	 */
	public void setGoalTextBox(String s) {
		goalTextBox.setText(s);
	}
	
	/**
	 * Obtine valoarea din caseta de text pentru obiectivul zilnic.
	 * @return Valoarea obiectivului zilnic
	 */
	public String getGoalTextBox() {
		return this.goalTextBox.getText();
	}
	
	/**
	 * Marcheaza caseta de activitate sedentara.
	 * @param stat Starea activitatii sedentare
	 */
	public void checkSedentaryCheckBox(boolean stat) {
		sedentaryCheckBox.setSelected(stat);
	}
	
	/**
	 * Verifica daca caseta de activitate sedentara este marcata.
	 * @return true daca este marcata, altfel false
	 */
	public boolean isSedentaryChecked() {
		return this.sedentaryCheckBox.isSelected();
	}
	
	/**
	 * Marcheaza caseta de activitate moderata.
	 * @param stat Starea activitatii moderate
	 */
	public void checkModerateCheckBox(boolean stat) {
		moderateCheckBox.setSelected(stat);
	}
	
	/**
	 * Verifica daca caseta de activitate moderata este marcata.
	 * @return true daca este marcata, altfel false
	 */
	public boolean isModerateCheked() {
		return this.moderateCheckBox.isSelected();
	}
	
	/**
	 * Marcheaza caseta de activitate intensa.
	 * @param stat Starea activitatii intense
	 */
	public void checkIntenseCheckBox(boolean stat) {
		intenseCheckBox.setSelected(stat);
	}
	
	/**
	 * Verifica daca caseta de activitate intensa este marcata.
	 * @return true daca este marcata, altfel false
	 */
	public boolean isIntenseChecked() {
		return this.intenseCheckBox.isSelected();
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
	 * Returneaza butonul de back
	 * @return butonul de back
	 */
	public JButton getConfirmBtn()
	{
		return this.confirmBtn;
	}
}
