package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import db.DataBase;
import main.Main;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.FlowLayout;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.Locale;
import java.awt.Color;
import javax.swing.JButton;

/**
 * Clasa Stats reprezinta interfata grafica pentru ecranul de statistici saptamanale.Are label-uri pentru zilele saptamani si un label pentru progres,precum si un buton de Back.
*/
public class Stats extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final DataBase d = new DataBase();
	private JPanel contentPane;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel weekAndYearLabel;
	private JLabel luni;
	private JLabel marti;
	private JLabel miercuri;
	private JLabel joi;
	private JLabel vineri;
	private JLabel sambata;
	private JLabel duminica;
	private JButton backBtn;
	private JLabel progressLabel;

	/**
	 * Create the frame.
	 */
	public Stats() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 580);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel = new JLabel("VIZUALIZARE STATISTICI");
		lblNewLabel.setBounds(5, 5, 526, 27);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("New label");
		lblNewLabel_1.setBackground(new Color(0, 128, 192));
		lblNewLabel_1.setForeground(new Color(0, 128, 192));
		lblNewLabel_1.setBounds(0, 33, 536, 5);
		contentPane.add(lblNewLabel_1);
		lblNewLabel_1.setOpaque(true);
		
		weekAndYearLabel = new JLabel("Saptamana 2 din anul 2025");
		weekAndYearLabel.setFont(new Font("Tahoma", Font.BOLD, 17));
		weekAndYearLabel.setHorizontalAlignment(SwingConstants.CENTER);
		weekAndYearLabel.setBounds(5, 48, 526, 27);
		contentPane.add(weekAndYearLabel);
		
		luni = new JLabel("LUNI:");
		luni.setHorizontalAlignment(SwingConstants.LEFT);
		luni.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		luni.setBounds(157, 94, 249, 35);
		contentPane.add(luni);
		
		marti = new JLabel("MARTI:");
		marti.setHorizontalAlignment(SwingConstants.LEFT);
		marti.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		marti.setBounds(157, 139, 249, 35);
		contentPane.add(marti);
		
		miercuri = new JLabel("MIERCURI:");
		miercuri.setHorizontalAlignment(SwingConstants.LEFT);
		miercuri.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		miercuri.setBounds(157, 184, 249, 35);
		contentPane.add(miercuri);
		
		joi = new JLabel("JOI:");
		joi.setHorizontalAlignment(SwingConstants.LEFT);
		joi.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		joi.setBounds(157, 229, 249, 35);
		contentPane.add(joi);
		
		vineri = new JLabel("VINERI:");
		vineri.setHorizontalAlignment(SwingConstants.LEFT);
		vineri.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		vineri.setBounds(157, 274, 249, 35);
		contentPane.add(vineri);
		
		sambata = new JLabel("SAMBATA:");
		sambata.setHorizontalAlignment(SwingConstants.LEFT);
		sambata.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		sambata.setBounds(157, 319, 249, 35);
		contentPane.add(sambata);
		
		duminica = new JLabel("DUMINICA:");
		duminica.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
		duminica.setBounds(157, 364, 249, 35);
		contentPane.add(duminica);
		
		backBtn = new JButton("Back");
		backBtn.setBackground(new Color(0, 128, 192));
		backBtn.setForeground(new Color(255, 255, 255));
		backBtn.setFont(new Font("Tahoma", Font.BOLD, 20));
		backBtn.setBounds(226, 486, 100, 47);
		contentPane.add(backBtn);
		
		progressLabel = new JLabel("New label");
		progressLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		progressLabel.setHorizontalAlignment(SwingConstants.CENTER);
		progressLabel.setBounds(0, 415, 536, 47);
		contentPane.add(progressLabel);
	}
	
	/**
	 * Metoda pentru resetarea progresului saptamanal
	 */
	public void resetWeeklyProgress()
	{
		Statement stat = d.getStatement();
		String sql = "SELECT * FROM waterstats WHERE user_id = '" + Main.getID() + "'";
		ResultSet rs;
		try {
			rs = stat.executeQuery(sql);
			if(rs.next())
			{
				int weekNumber = rs.getInt("week_number");
				LocalDate today = LocalDate.now();
				int currentWeekNumber = today.get(WeekFields.of(Locale.getDefault()).weekOfYear());
				if(weekNumber != currentWeekNumber)
				{
					String sqlUpdate = "UPDATE waterstats SET week_number = '" + currentWeekNumber +
							"', monday_ml = '" + 0 +
							"', tuesday_ml = '" + 0 +
							"', wednesday_ml = '" + 0 +
							"', thursday_ml = '" + 0 +
							"', friday_ml = '" + 0 +
							"', saturday_ml = '" + 0 +
							"', sunday_ml = '" + 0 + "'";
					stat.executeUpdate(sqlUpdate);
					
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	/**
	 * Metoda pentru calcularea progresului saptamanal
	 * @return returneaza procentul care reprezinta progresul
	 */
	public double calculateProgress()
	{
		Statement stat = d.getStatement();
		String sql = "SELECT * FROM users WHERE id = '" + Main.getID() + "'";
		try {
			ResultSet rs = stat.executeQuery(sql);
			if(rs.next())
			{
				int hydrationGoalSum = rs.getInt("hydration_goal") * 7;
				String sqlWaterStats = "SELECT * FROM waterstats WHERE user_id = '" + Main.getID() + "'";
				ResultSet rsWaterStats = stat.executeQuery(sqlWaterStats);
				if(rsWaterStats.next())
				{
					int mondayMl = rsWaterStats.getInt("monday_ml");
					int tuesdayMl = rsWaterStats.getInt("tuesday_ml");
					int wednesdayMl = rsWaterStats.getInt("wednesday_ml");
					int thursdayMl = rsWaterStats.getInt("thursday_ml");
					int fridayMl = rsWaterStats.getInt("friday_ml");
					int saturdayMl = rsWaterStats.getInt("saturday_ml");
					int sundayMl = rsWaterStats.getInt("sunday_ml");
					
					int sum = mondayMl + tuesdayMl + wednesdayMl + thursdayMl + fridayMl + saturdayMl + sundayMl;
					
					double procent = ((double) sum / hydrationGoalSum) * 100;
					
					return procent;

					
				}
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
		
	}
	
	/**
	 * Setter pentru progressLabel
	 * @param s - textul de inserat
	 */
	public void setProgressLabel(String s)
	{
		this.progressLabel.setText(s);
	}
	
	/**
	 * Metoda pentru adaugarea unui event pe butonul de Back
	 * @param event 
	 */
	public void addEventBackBtn(ActionListener event)
	{
		this.backBtn.addActionListener(event);
	}
	
	/**
	 * Setter pentru WeekAndYearLabel
	 * @param s - textul de inserat
	 */
	public void setWeekAndYearLabel(String s)
	{
		this.weekAndYearLabel.setText(s);
	}
	
	/**
	 * Setter pentru label-ul cu ziua de Luni
	 * @param s - textul de inserat
	 */
	public void setLuni(String s)
	{
		this.luni.setText(s);
	}
	/**
	 * Setter pentru label-ul cu ziua de Marti
	 * @param s - textul de inserat
	 */
	public void setMarti(String s)
	{
		this.marti.setText(s);
	}
	/**
	 * Setter pentru label-ul cu ziua de Miercuri
	 * @param s - textul de inserat
	 */
	public void setMiercuri(String s)
	{
		this.miercuri.setText(s);
	}
	/**
	 * Setter pentru label-ul cu ziua de Joi
	 * @param s - textul de inserat
	 */
	public void setJoi(String s)
	{
		this.joi.setText(s);
	}
	/**
	 * Setter pentru label-ul cu ziua de Vineri
	 * @param s - textul de inserat
	 */
	public void setVineri(String s)
	{
		this.vineri.setText(s);
	}
	/**
	 * Setter pentru label-ul cu ziua de Sambata
	 * @param s - textul de inserat
	 */
	public void setSambata(String s)
	{
		this.sambata.setText(s);
	}
	/**
	 * Setter pentru label-ul cu ziua de Duminica
	 * @param s - textul de inserat
	 */
	public void setDuminica(String s)
	{
		this.duminica.setText(s);
	}
}
