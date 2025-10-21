package view;

import java.awt.EventQueue;
import javax.swing.JScrollPane;
import main.Main;
import db.DataBase;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import java.awt.Font;
import javax.swing.Box;
import javax.swing.DefaultListModel;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.border.LineBorder;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Calendar;
import javax.swing.AbstractListModel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import java.awt.ScrollPane;
import java.awt.List;
import javax.swing.JMenuBar;
import javax.swing.JPopupMenu;
import java.awt.Canvas;
import java.awt.Panel;
import javax.swing.JToggleButton;
import javax.swing.JProgressBar;

/**
 * Clasa Tracker reprezinta fereastra de principala din aplicatie. Aceasta permite utilizatorului
 * sa adauge sau sa stearga o cantitate de apa.
 * De asemenea contine comenzi rapide de adaugare,precum si butoane pentru navigarea in
 * fereastra de Log In si Setting.
 */

public class Tracker extends JFrame {

	private static final long serialVersionUID = 1L;
	private final static DataBase d = new DataBase();
	private JPanel contentPane;
	private JLabel dayLabel;
	private JLabel addWater;
	private static JTextField addWaterTextBox;
	private static JLabel progressCntLabel;
	private JButton logOutBtn;
	private JLabel ml500WaterLabel;
	private JLabel dailyWaterTrackerLabel;
	private JLabel designLabel;
	private JLabel addDrinkLabel;
	private JLabel ml200WaterIcon;
	private JLabel ml250WaterLabel;
	private JLabel ml250WaterIcon;
	private JLabel ml500WaterIcon;
	private JLabel ml750WaterIcon;
	private JLabel ml200WaterLabel;
	private JLabel ml750WaterLabel;
	private JLabel progressLabel;
	private JLabel dinLabel;
	private JLabel goalLabel;
	private JLabel mlLabel;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel usernameLabel;
	private JLabel removeWater;
	private JLabel removeWaterLabel;
	private JButton settingsBtn;
	private JProgressBar progressBar;
	private JButton viewStatsBtn;
	private static JLabel errorLabel;
	private static JLabel printLabel;
	
	/**
	 * Constructorul clasei Tracker. Creeaza si initializeaza fereastra cu componentele de UI.
	 */
	public Tracker() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 720, 540);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		dailyWaterTrackerLabel = new JLabel("DAILY WATER TRACKER");
		dailyWaterTrackerLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		dailyWaterTrackerLabel.setHorizontalAlignment(SwingConstants.CENTER);
		dailyWaterTrackerLabel.setBounds(5, 5, 696, 30);
		contentPane.add(dailyWaterTrackerLabel);
		
		
		DayOfWeek dayOfWeek = DayOfWeek.from(LocalDate.now());
		dayLabel = new JLabel(dayOfWeek.toString());
		dayLabel.setHorizontalAlignment(SwingConstants.CENTER);
		dayLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		dayLabel.setBounds(5, 42, 696, 30);
		contentPane.add(dayLabel);
		
		designLabel = new JLabel("");
		designLabel.setForeground(new Color(0, 128, 192));
		designLabel.setBackground(new Color(0, 128, 192));
		designLabel.setBounds(0, 82, 706, 5);
		contentPane.add(designLabel);
		designLabel.setOpaque(true);
		
		addDrinkLabel = new JLabel("<html>ADAUGARE<br/>CANTITATE</html>");
		addDrinkLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		addDrinkLabel.setFont(new Font("Tahoma", Font.BOLD, 19));
		addDrinkLabel.setForeground(new Color(0, 128, 192));
		addDrinkLabel.setBounds(373, 260, 115, 80);
		contentPane.add(addDrinkLabel);
		
		addWater = new JLabel("+");
		addWater.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				addWater.setForeground(new Color(0,128,92));
				addWater.setCursor(new Cursor(Cursor.HAND_CURSOR));
			}
			@Override
			public void mouseExited(MouseEvent e) {
				addWater.setForeground(Color.BLACK);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				try {
					Integer addWater = Integer.parseInt(addWaterTextBox.getText());
					Tracker.updateWater(addWater);
					//Tracker.printLabel.setText(null);
					
				} catch (NumberFormatException e1)
				{
					Tracker.errorLabel.setText("Insert a numeric value");
					Tracker.errorLabel.setForeground(Color.RED);
					 	Timer timer = new javax.swing.Timer(3000, event -> {
			            Tracker.errorLabel.setText(null); // Resetează textul la null
			        });
			        timer.setRepeats(false); // Asigură-te că timer-ul rulează doar o dată
			        timer.start(); // Pornește timer-ul
				}
			}
		});
		addWater.setHorizontalAlignment(SwingConstants.CENTER);
		addWater.setFont(new Font("Times New Roman", Font.BOLD, 65));
		addWater.setBounds(363, 224, 110, 58);
		contentPane.add(addWater);
		
		ml200WaterIcon = new JLabel("New label");
		ml200WaterIcon.setHorizontalAlignment(SwingConstants.CENTER);
		ml200WaterIcon.setForeground(new Color(0, 128, 192));
		ml200WaterIcon.setIcon(new ImageIcon("C:\\Users\\iliea\\Downloads\\waterBottle750.png"));
		ml200WaterIcon.setBounds(150, 385, 92, 74);
		contentPane.add(ml200WaterIcon);
		
		ml250WaterLabel = new JLabel("250 ml");
		ml250WaterLabel.setHorizontalAlignment(SwingConstants.CENTER);
		ml250WaterLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		ml250WaterLabel.setBounds(269, 362, 61, 13);
		contentPane.add(ml250WaterLabel);
		
		ml250WaterIcon = new JLabel("New label");
		ml250WaterIcon.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Tracker.updateWater(250);
			}
			@Override
			public void mouseEntered(MouseEvent e) {
				ml250WaterLabel.setForeground(new Color(0,128,92));
				ml250WaterIcon.setCursor(new Cursor(Cursor.HAND_CURSOR));
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				ml250WaterLabel.setForeground(Color.BLACK);
			}
		});
		ml250WaterIcon.setIcon(new ImageIcon("C:\\Users\\iliea\\Downloads\\waterBottle750.png"));
		ml250WaterIcon.setBounds(252, 385, 92, 74);
		contentPane.add(ml250WaterIcon);
		
		ml500WaterLabel = new JLabel("500 ml");
		ml500WaterLabel.setHorizontalAlignment(SwingConstants.CENTER);
		ml500WaterLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		ml500WaterLabel.setBounds(381, 362, 61, 13);
		contentPane.add(ml500WaterLabel);
		
		ml500WaterIcon = new JLabel("New label");
		ml500WaterIcon.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Tracker.updateWater(500);
			}
			@Override
			public void mouseEntered(MouseEvent e) {
				ml500WaterIcon.setCursor(new Cursor(Cursor.HAND_CURSOR));
				ml500WaterLabel.setForeground(new Color(0,128,92));
			}
			@Override
			public void mouseExited(MouseEvent e)
			{
				ml500WaterLabel.setForeground(Color.BLACK);
			}
		});
		ml500WaterIcon.setIcon(new ImageIcon("C:\\Users\\iliea\\Downloads\\waterBottle750.png"));
		ml500WaterIcon.setBounds(363, 385, 92, 74);
		contentPane.add(ml500WaterIcon);
		
		ml750WaterIcon = new JLabel("New label");
		
		ml750WaterLabel = new JLabel("750 ml");
		ml750WaterLabel.setHorizontalAlignment(SwingConstants.CENTER);
		ml750WaterLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		ml750WaterLabel.setBounds(481, 362, 61, 13);
		contentPane.add(ml750WaterLabel);
		
		ml750WaterIcon.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Tracker.updateWater(750);
			}
			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub
				ml750WaterIcon.setCursor(new Cursor(Cursor.HAND_CURSOR));
				ml750WaterLabel.setForeground(new Color(0,128,92));
			}
			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub
				ml750WaterLabel.setForeground(Color.BLACK);
			}
		});
		ml750WaterIcon.setIcon(new ImageIcon("C:\\Users\\iliea\\Downloads\\waterBottle750.png"));
		ml750WaterIcon.setBounds(465, 385, 92, 74);
		contentPane.add(ml750WaterIcon);
		
		ml200WaterLabel = new JLabel("200 ml");
		ml200WaterLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		ml200WaterLabel.setBounds(169, 362, 61, 13);
		contentPane.add(ml200WaterLabel);
		
		
		
		ml200WaterIcon.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				ml200WaterLabel.setForeground(new Color(0,128,92));
				ml200WaterIcon.setCursor(new Cursor(Cursor.HAND_CURSOR));
			}
			
			@Override
			public void mouseExited(MouseEvent e)
			{
				ml200WaterLabel.setForeground(Color.BLACK);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				Tracker.updateWater(200);
			}
		});
		
		progressLabel = new JLabel("PROGRES");
		progressLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		progressLabel.setHorizontalAlignment(SwingConstants.CENTER);
		progressLabel.setBounds(5, 92, 696, 30);
		contentPane.add(progressLabel);
		
		progressCntLabel = new JLabel();
		progressCntLabel.setHorizontalAlignment(SwingConstants.CENTER);
		progressCntLabel.setFont(new Font("Tahoma", Font.BOLD, 30));
		progressCntLabel.setBounds(234, 119, 79, 30);
		checkAndResetProgress();
		contentPane.add(progressCntLabel);
		
		dinLabel = new JLabel("DIN");
		dinLabel.setHorizontalAlignment(SwingConstants.CENTER);
		dinLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		dinLabel.setBounds(307, 119, 45, 30);
		contentPane.add(dinLabel);
		
		goalLabel = new JLabel("3000");
		goalLabel.setForeground(new Color(0, 128, 192));
		goalLabel.setBackground(new Color(0, 128, 192));
		goalLabel.setHorizontalAlignment(SwingConstants.CENTER);
		goalLabel.setFont(new Font("Tahoma", Font.BOLD, 30));
		goalLabel.setBounds(354, 119, 79, 30);
		contentPane.add(goalLabel);
		
		mlLabel = new JLabel("ML");
		mlLabel.setHorizontalAlignment(SwingConstants.CENTER);
		mlLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		mlLabel.setBounds(424, 119, 45, 30);
		contentPane.add(mlLabel);
		
		lblNewLabel = new JLabel("<html>INTRODUCETI<br/>CANTITATEA:</html>");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setBounds(279, 172, 142, 42);
		contentPane.add(lblNewLabel);
		
		addWaterTextBox = new JTextField();
		addWaterTextBox.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				addWaterTextBox.setCursor(new Cursor(Cursor.TEXT_CURSOR));
			}
		});
		addWaterTextBox.setBounds(424, 195, 45, 19);
		contentPane.add(addWaterTextBox);
		addWaterTextBox.setColumns(10);
		
		lblNewLabel_1 = new JLabel("ml");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(479, 197, 45, 13);
		contentPane.add(lblNewLabel_1);
		
		usernameLabel = new JLabel();
		usernameLabel.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		usernameLabel.setHorizontalAlignment(SwingConstants.CENTER);
		usernameLabel.setBounds(586, 10, 118, 13);
		contentPane.add(usernameLabel);
		
		logOutBtn = new JButton("Log Out");
		logOutBtn.setForeground(new Color(255, 255, 255));
		logOutBtn.setBackground(new Color(0, 128, 192));
		logOutBtn.setFont(new Font("Tahoma", Font.BOLD, 16));
		logOutBtn.setBounds(596, 27, 105, 21);
		contentPane.add(logOutBtn);
		
		removeWater = new JLabel("-");
		removeWater.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				removeWater.setCursor(new Cursor(Cursor.HAND_CURSOR));
				removeWater.setForeground(new Color(0,128,92));
			}
			@Override
			public void mouseExited(MouseEvent e)
			{
				removeWater.setForeground(Color.BLACK);
			}
			@Override
			public void mouseClicked(MouseEvent e) {
				try {
					Tracker.deleteWater(Integer.parseInt(addWaterTextBox.getText()));
					
				} catch (NumberFormatException e1)
				{
					Tracker.errorLabel.setText("Insert a numeric value");
					Tracker.errorLabel.setForeground(Color.RED);
					Timer timer = new javax.swing.Timer(3000, event -> {
			        Tracker.errorLabel.setText(null); // Resetează textul la null
			        });
			        timer.setRepeats(false); // Asigură-te că timer-ul rulează doar o dată
			        timer.start(); // Pornește timer-ul
				}
			}
		});
		removeWater.setHorizontalAlignment(SwingConstants.CENTER);
		removeWater.setFont(new Font("Times New Roman", Font.BOLD, 65));
		removeWater.setBounds(252, 224, 110, 58);
		contentPane.add(removeWater);
		
		removeWaterLabel = new JLabel("<html>STERGERE<br/>CANTITATE</html>");
		removeWaterLabel.setHorizontalAlignment(SwingConstants.LEFT);
		removeWaterLabel.setForeground(new Color(0, 128, 192));
		removeWaterLabel.setFont(new Font("Tahoma", Font.BOLD, 19));
		removeWaterLabel.setBounds(252, 260, 115, 80);
		contentPane.add(removeWaterLabel);
		
		settingsBtn = new JButton("Setari");
		settingsBtn.setForeground(Color.WHITE);
		settingsBtn.setFont(new Font("Tahoma", Font.BOLD, 16));
		settingsBtn.setBackground(new Color(0, 128, 192));
		settingsBtn.setBounds(596, 51, 105, 21);
		contentPane.add(settingsBtn);
		
		progressBar = new JProgressBar();
		progressBar.setBackground(new Color(255, 255, 255));
		progressBar.setStringPainted(true);
		progressBar.setForeground(new Color(0, 128, 192));
		progressBar.setValue(100);
		progressBar.setBounds(150, 149, 392, 13);
		contentPane.add(progressBar);
		
		errorLabel = new JLabel("");
		errorLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		errorLabel.setHorizontalAlignment(SwingConstants.CENTER);
		errorLabel.setBounds(5, 480, 696, 13);
		contentPane.add(errorLabel);
		
		printLabel = new JLabel("");
		printLabel.setHorizontalAlignment(SwingConstants.CENTER);
		printLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		printLabel.setBounds(5, 480, 696, 13);
		contentPane.add(printLabel);
		
		viewStatsBtn = new JButton("<html>Vizualizare<br/>Statistici</html>");
		viewStatsBtn.setForeground(Color.WHITE);
		viewStatsBtn.setFont(new Font("Tahoma", Font.BOLD, 16));
		viewStatsBtn.setBackground(new Color(0, 128, 192));
		viewStatsBtn.setBounds(586, 451, 115, 42);
		contentPane.add(viewStatsBtn);
		
		checkAndResetProgress();
		
	}
	
	public void addEventViewStatsBtn(ActionListener event)
	{
		viewStatsBtn.addActionListener(event);
	}
	
    /**
     * Seteaza mesajul de eroare in eticheta de eroare.
     * 
     * @param s Mesajul de eroare care va fi afisat in eticheta de eroare.
     */
    public void setErrorLabel(String s)
    {
        Tracker.errorLabel.setText(s);
    }
    
    /**
     * Returneaza variabila JLabel unde  e afisat mesajul de eroare.
     * @return JLabel-ul de eroare
     */ 
    public JLabel getErrorLabel()
    {
    	return Tracker.errorLabel;
    }

    /**
     * Seteaza mesajul de afisare in eticheta de printare.
     * 
     * @param s Mesajul care va fi afisat in eticheta de printare.
     */
    public void setPrintLabel(String s)
    {
        this.printLabel.setText(s);
    }

    /**
     * Seteaza culoarea textului etichetei de eroare.
     * 
     * @param s Culoarea dorita (red, green sau black).
     */
    public void setErrorLabelColor(String s)
    {
        if(s.equals("red"))
        {
            Tracker.errorLabel.setForeground(Color.RED);
        }
        else if(s.equals("green"))
        {
            Tracker.errorLabel.setForeground(new Color(0,128,64));
        }
        else if(s.equals("black"))
        {
            Tracker.errorLabel.setForeground(Color.BLACK);
        }
    }
    

    /**
     * Obtine bara de progres (JProgressBar) a aplicatiei.
     * 
     * @return Bara de progres utilizata pentru a afisa progresul.
     */
    public JProgressBar getProgressBar()
    {
        return this.progressBar;
    }

    /**
     * Seteaza textul etichetei care afiseaza numele utilizatorului.
     * 
     * @param s Numele utilizatorului care va fi afisat in eticheta.
     */
    public void setUsernameLabel(String s)
    {
        usernameLabel.setText(s);
    }
    
    /**
     * Returneaza text-ul din usernameLabel
     * @return test-ul din cadrul variabilei usernameLabel
     */
    public String getUsernameLabel()
    {
    	return this.usernameLabel.getText();
    }

    /**
     * Seteaza textul etichetei care afiseaza obiectivul de hidratare.
     * 
     * @param s Obiectivul de hidratare care va fi afisat in eticheta.
     */
    public void setGoalLabel(String s)
    {
        goalLabel.setText(s);
    }
    
    /**
     * Returneaza text-ul din cadrul etichetei care afiseaza obiectivul de hidratare.
     * @return Obiectivul de hidratare
     */
    public String getGoalLabel()
    {
    	return this.goalLabel.getText();
    }

    /**
     * Adauga un eveniment pentru butonul de deconectare (log out).
     * 
     * @param event Evenimentul care va fi adaugat pentru butonul de log out.
     */
    public void addEventLogOutBtn(ActionListener event)
    {
        logOutBtn.addActionListener(event);
    }
    
    /**
     * Returneaza butonul de log out
     * @return butonul de Log Out
     */
    public JButton getLogOutBtn()
    {
    	return this.logOutBtn;
    }
    
    /**
     * Adauga un eveniment pentru butonul de setari.
     * 
     * @param event Evenimentul care va fi adaugat pentru butonul de setari.
     */
    public void addEventSettingsBtn(ActionListener event)
    {
        settingsBtn.addActionListener(event);
    }
    
    /**
     * Returneaza butonul de settings
     * @return butonul de settings
     */
    public JButton getSettingsBtn()
    {
    	return this.settingsBtn;
    }

    /**
     * Adauga un eveniment pentru butonul de adaugare apa (add water).
     * 
     * @param event Evenimentul care va fi adaugat pentru butonul de adaugare apa.
     */
    public void addEventAddWater(MouseListener event)
    {
        addWater.addMouseListener(event);
    }

    /**
     * Seteaza valoarea etichetei de progres cu o valoare intreaga.
     * 
     * @param val Valoarea care va fi afisata in eticheta de progres.
     */
    public void setProgressCntLabel(Integer val)
    {
        progressCntLabel.setText(val.toString());
    }
    
    public String getProgressCntLabel()
    {
    	return Tracker.progressCntLabel.getText();
    }

    /**
     * Obtine textul introdus in caseta de text pentru adaugarea apei.
     * 
     * @return Textul introdus in caseta de text pentru adaugarea apei.
     */
    public String getAddWaterTextBox()
    {
        return addWaterTextBox.getText();
    }

    /**
     * Verifica daca progresul utilizatorului trebuie resetat si efectueaza resetarea daca este necesar.
     * Aceasta metoda verifica data ultimei actualizari si, daca ziua curenta este diferita,
     * resetaza cantitatea de apa consumata si actualizeaza data ultimei actualizari in baza de date.
     */
    public void checkAndResetProgress() {
        try {
            String username = Main.getUsername();
            Statement stat = d.getStatement();
            progressCntLabel.setText("0");
            // Obtinem ultima data salvata in baza de date
            String sqlGetDate = "SELECT last_update_date FROM users WHERE username = '" + username + "'";
            ResultSet rsGetDate = stat.executeQuery(sqlGetDate);

            if (rsGetDate.next()) {
                LocalDate lastUpdateDate = rsGetDate.getDate("last_update_date").toLocalDate();
                LocalDate currentDate = LocalDate.now();

                // Resetam progresul daca ziua curenta este diferita de ultima zi salvata
                if (!lastUpdateDate.isEqual(currentDate)) {
                    String sqlResetProgress = "UPDATE users SET waterCount = 0, last_update_date = '" 
                            + currentDate + "' WHERE username = '" + username + "'";
                    stat.executeUpdate(sqlResetProgress);
                    // Resetam vizual progresul
                    Tracker.progressCntLabel.setText("0");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Actualizeaza cantitatea de apa consumata de utilizator.
     * Aceasta metoda adauga cantitatea de apa specificata la totalul consumat si actualizeaza progresul.
     * 
     * @param addWater Cantitatea de apa care va fi adaugata la consumul curent.
     */
    public static void updateWater(int addWater)
    {
        try {
            String username = Main.getUsername();
            System.out.println(username);
            Statement stat = d.getStatement();
            String sqlGetWater = "SELECT waterCount, hydration_goal from users WHERE username = '" + username + "'";
            ResultSet rsGetWater = stat.executeQuery(sqlGetWater);
            if(rsGetWater.next())
            {
                int currentWater = rsGetWater.getInt("waterCount");
                int goal = rsGetWater.getInt("hydration_goal");
                Integer newWater = currentWater + addWater;
                String sql = "UPDATE users SET waterCount = '" + newWater + "', last_update_date = '"
                        + LocalDate.now() + "' WHERE username = '" 
                        + username + "'";
                stat.executeUpdate(sql);
                Main.updateProgress(newWater,goal);
                progressCntLabel.setText(newWater.toString());
                addWaterTextBox.setText(null);
            }
        
        } catch (SQLException e1) {
            // TODO Auto-generated catch block
            System.out.println("CEVA");
            //e1.printStackTrace();
        } catch (NumberFormatException e1)
        {
            //e1.printStackTrace();
            Tracker.errorLabel.setText("Insert a numeric value");
            Tracker.errorLabel.setForeground(Color.RED);
        }
    }

    /**
     * Sterge o cantitate de apa din totalul consumat.
     * Aceasta metoda scade cantitatea specificata de apa din totalul consumat, dar doar daca aceasta
     * este mai mica sau egala cu cantitatea curenta. Daca nu este, se afiseaza un mesaj de eroare.
     * 
     * @param removeWater Cantitatea de apa care va fi scazuta din consumul curent.
     */
    public static void deleteWater(int removeWater)
    {
        try {
            String username = Main.getUsername();
            System.out.println(username);
            Statement stat = d.getStatement();
            String sqlGetWater = "SELECT waterCount, hydration_goal from users WHERE username = '" + username + "'";
            ResultSet rsGetWater = stat.executeQuery(sqlGetWater);
            if(rsGetWater.next())
            {
                int currentWater = rsGetWater.getInt("waterCount");
                int goal = rsGetWater.getInt("hydration_goal");
                Integer newWater;
                if(currentWater >= removeWater) {
                    newWater = currentWater - removeWater;
                    String sql = "UPDATE users SET waterCount = '" + newWater + "', last_update_date = '"
                            + LocalDate.now() + "' WHERE username = '" 
                            + username + "'";
                    stat.executeUpdate(sql);
                    Main.updateProgress(newWater,goal);
                    progressCntLabel.setText(newWater.toString());
                    addWaterTextBox.setText(null);
                }
                else {
                    
                    Tracker.errorLabel.setText("The value must be lower or equal than the current water");
                    Tracker.errorLabel.setForeground(Color.RED);
                    Timer timer = new javax.swing.Timer(3000, event -> {
                    Tracker.errorLabel.setText(null); // Reseteaza textul dupa 3 secunde
                    });
                    timer.setRepeats(false); // Se asigura ca timer-ul ruleaza doar o data
                    timer.start(); // Porneste timer-ul
                }
            }
        
        } catch (SQLException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        } catch (NumberFormatException e1)
        {
            e1.printStackTrace();
        }
    }
    
    public Integer getTotalWater()
    {
    	return Integer.parseInt(progressCntLabel.getText());
    }
}
