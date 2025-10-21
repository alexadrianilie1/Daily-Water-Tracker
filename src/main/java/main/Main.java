package main;

import javax.swing.*;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.WeekFields;
import java.util.Locale;

import view.LogIn;
import view.Settings;
import view.SignUp;
import view.Stats;
import view.Tracker;
import db.DataBase;



/**
 * Clasa principala a aplicatiei de gestionare a hidratarii. 
 * Aceasta inițializeaza ferestrele aplicației, gestioneaza evenimentele și interacțiunile dintre utilizatori și baza de date.
 */
public class Main {

    /** Obiect pentru fereastra de autentificare. */
    private static LogIn login;

    /** Obiect pentru fereastra de creare cont. */
    private static SignUp signup;

    /** Obiect pentru fereastra principală de urmarire a hidratarii. */
    private static Tracker tracker;

    /** Obiect pentru conexiunea la baza de date. */
    private final static DataBase d = new DataBase();

    /** Numele de utilizator al utilizatorului curent autentificat. */
    private static String username;

    /** Obiect pentru fereastra de setari. */
    private static Settings settings;

    /** Obiect pentru fereastra de statistici. */
    private static Stats stats;
    
    /** ID-ul utilizatorului. */
    private static int ID;
    /**
     * Reseteaza câmpurile din fereastra de autentificare.
     */
    public static void deleteLogInFields() {
        login.setPasswordField(null);
        login.setUsernameTextBox(null);
        login.setErrorLabel(null);
    }

    /**
     * Reseteaza câmpurile din fereastra de creare cont.
     */
    public static void deleteSignUpFields() {
        signup.setUsername(null);
        signup.setPassword(null);
        signup.setConfimPassword(null);
        signup.setHeightTextBox(null);
        signup.setWeightTextBox(null);
        signup.setSendentaryCheckBox(false);
        signup.setModerateCheckBox(false);
        signup.setIntenseCheckBox(false);
    }

    /**
     * Actualizeaza numarul de zile consecutive in care utilizatorul a utilizat aplicatia.
     */
    public static void updateCountDays() {
        Statement stat = d.getStatement();
        String sql = "SELECT count_days, last_update_date FROM users where username = '" + username + "'";
        try {
            ResultSet rs = stat.executeQuery(sql);
            if (rs.next()) {
                int countDays = rs.getInt("count_days");
                LocalDate lastUpdateDate = rs.getDate("last_update_date").toLocalDate();
                LocalDate currentDate = LocalDate.now();
                if (!lastUpdateDate.equals(currentDate)) {
                    countDays++;
                    if (countDays == 8) {
                        countDays = 1;
                    }
                    String sqlUpdateCountDays = "UPDATE users SET count_days = '" + countDays + "'";
                    stat.executeUpdate(sqlUpdateCountDays);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Calculeaza obiectivul zilnic de hidratare în functie de înălțime, greutate și nivelul de activitate fizică.
     * 
     * @param height Înălțimea utilizatorului (cm)
     * @param weight Greutatea utilizatorului (kg)
     * @param activity Nivelul de activitate fizică ("Sedentary", "Moderate", "Intense")
     * @return Obiectivul zilnic de hidratare (ml)
     */
    public static int calculateGoal(int height, int weight, String activity) {
        int baseHydration = weight / 30;
        double activityFactor = 0;
        if (activity == "Sedentary") {
            activityFactor = 1.0;
        } else if (activity == "Moderate") {
            activityFactor = 1.2;
        } else if (activity == "Intense") {
            activityFactor = 1.5;
        }

        double goal = baseHydration * activityFactor;

        if (height > 170) {
            int extraHeight = height - 170;
            double heightAdjustment = (extraHeight / 10) * 0.1;
            goal += heightAdjustment;
        }

        return (int) Math.round(goal * 1000);
    }

    /**
     * Actualizează progresul în atingerea obiectivului de hidratare.
     * 
     * @param currentWater Cantitatea de apă băută (ml)
     * @param goalWater Obiectivul zilnic de hidratare (ml)
     */
    public static void updateProgress(int currentWater, int goalWater) {
        int progress = (int) ((double) currentWater / goalWater * 100);
        tracker.getProgressBar().setValue(progress);
        tracker.getProgressBar().setString(progress + "%");
    }

    /**
     * Punctul de intrare în aplicație.
     * Inițializează interfața grafică și gestionează evenimentele utilizatorilor.
     * 
     * @param args Argumente din linia de comandă
     */
    public static void main(String[] args) {
        login = new LogIn();
        signup = new SignUp();
        tracker = new Tracker();
        settings = new Settings();
        stats = new Stats();
        updateCountDays();
        tracker.checkAndResetProgress();

        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                login.setVisible(true);

             // Event pentru butonul "Sign Up" din Login
                login.addEventSignUp(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        login.setVisible(false);  // Inchide fereastra de Login
                        signup.setVisible(true);  // Deschide fereastra de SignUp
                        deleteSignUpFields();
                    }
                });

                // Event pentru butonul "Log In" din Login
                login.addEventLogIn(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Verifică dacă username-ul și parola sunt completate
                        if (login.getUsername().isBlank() || login.getPassword().isBlank()) {
                            login.setErrorLabel("Username or Password is empty");
                        } else {
                            // Verifică datele în baza de date
                            login.setErrorLabel(null);
                            try {
                                String sql = "SELECT * FROM users WHERE username='" + login.getUsername()
                                        + "' AND password='" + login.getPassword() + "'";
                                Statement stat = d.getStatement();
                                ResultSet rs = stat.executeQuery(sql);
                                if (rs.next()) {
                                	ID = rs.getInt("id");
                                    username = login.getUsername();
                                    String sqlWater = "SELECT waterCount, hydration_goal, height, weight, physical_activity FROM users WHERE username='" + login.getUsername() + "'";
                                    ResultSet rsWater = stat.executeQuery(sqlWater);
                                    if (rsWater.next()) {
                                    	tracker.checkAndResetProgress();
                                        int currentWater = rsWater.getInt("waterCount");
                                        Integer goal = rsWater.getInt("hydration_goal");
                                        Integer height = rsWater.getInt("height");
                                        Integer weight = rsWater.getInt("weight");
                                        String physicalActivity = rsWater.getString("physical_activity");
                                        login.dispose();  // Închide fereastra de login
                                        tracker.checkAndResetProgress();
                                        tracker.setVisible(true);  // Deschide Tracker
                                        tracker.setProgressCntLabel(currentWater);
                                        tracker.setGoalLabel(goal.toString());
                                        updateProgress(currentWater,goal);
                                        tracker.setUsernameLabel("User: " + username);
                                        settings.setUserLabel("User: " + username);
                                        settings.setHeightTextBox(height.toString());
                                        settings.setWeightTextBox(weight.toString());
                                        if(physicalActivity.equals("Sedentary"))
                                        {
                                        	settings.checkSedentaryCheckBox(true);
        							    	settings.checkModerateCheckBox(false);
        							    	settings.checkIntenseCheckBox(false);
                                        }
                                        else if(physicalActivity.equals("Moderate"))
                                        {
                                        	settings.checkSedentaryCheckBox(false);
        							    	settings.checkModerateCheckBox(true);
        							    	settings.checkIntenseCheckBox(false);
                                        }
                                        else
                                        {
                                        	settings.checkSedentaryCheckBox(false);
        							    	settings.checkModerateCheckBox(false);
        							    	settings.checkIntenseCheckBox(true);
                                        }
                                        settings.setGoalTextBox(goal.toString());
                                    }
                                } else {
                                    login.setErrorLabel("User not found");
                                }
                            } catch (SQLException e1) {
                                e1.printStackTrace();
                            }
                        }
                    }
                });

                // Event pentru butonul "Back" din SignUp
                signup.addEventBackBtn(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                    	deleteLogInFields();
                    	deleteSignUpFields();
                    	signup.setErrorLabel(null);
                        signup.setVisible(false);  // Inchide fereastra de SignUp
                        login.setVisible(true);    // Deschide fereastra de Login
                    }
                });

                // Event pentru butonul "Create Account" din SignUp
                signup.addEventCreateAccBtn(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (signup.getUsername().isBlank() || signup.getPassword().isBlank()
                                || signup.getConfimPassword().isBlank() || signup.getHeightTextBox().isBlank()
                                || signup.getWeightTextBox().isBlank()) {
                        	signup.setErrorLabelColor("red");
                            signup.setErrorLabel("Empty Fields");
                        } else {
                        	if((signup.isSedentaryChecked() && !signup.isModerateChecked() && !signup.isIntenseChecked())
                        			|| (!signup.isSedentaryChecked() && signup.isModerateChecked() && !signup.isIntenseChecked())
                        			|| (!signup.isSedentaryChecked() && !signup.isModerateChecked() && signup.isIntenseChecked())) {
                            if (signup.getPassword().equals(signup.getConfimPassword())) {
                                try {
                                	int goal;
                                	String physicalActivity;
                                	if(signup.isSedentaryChecked())
                                	{
                                		physicalActivity = "Sedentary";
                                		goal = calculateGoal(Integer.parseInt(signup.getHeightTextBox()),Integer.parseInt(signup.getWeightTextBox()),"Sedentary");
                                	}
                                	else if(signup.isModerateChecked())
                                	{
                                		physicalActivity = "Moderate";
                                		goal = calculateGoal(Integer.parseInt(signup.getHeightTextBox()),Integer.parseInt(signup.getWeightTextBox()),"Moderate");
                                	}
                                	else
                                	{
                                		physicalActivity = "Intense";
                                		goal = calculateGoal(Integer.parseInt(signup.getHeightTextBox()),Integer.parseInt(signup.getWeightTextBox()),"Intense");
                                	}
                                    Statement stat = d.getStatement();
                                    String sqlExists = "SELECT * FROM users WHERE username='" + signup.getUsername() + "'";
                                    ResultSet rsExists = stat.executeQuery(sqlExists);
                                    if (!rsExists.next()) {
                                    	int water = 0;
                                        String sqlInsert = "INSERT INTO users (username, password, waterCount, last_update_date, height, weight, physical_activity, hydration_goal) VALUES ('" + signup.getUsername()
                                                + "', '" + signup.getPassword() + "', '" + water + "', '" + LocalDate.now() + "', '"
                                                + Integer.parseInt(signup.getHeightTextBox()) + "', '" + Integer.parseInt(signup.getWeightTextBox())
                                                + "', '" + physicalActivity + "', '" + goal + "')";
                                        stat.executeUpdate(sqlInsert);
                                        String sqlGetUserId = "SELECT id FROM users WHERE username='" + signup.getUsername() + "'";
                                        ResultSet rsUserId = stat.executeQuery(sqlGetUserId);
                                        int userId = 0;
                                        if (rsUserId.next()) {
                                            userId = rsUserId.getInt("id"); // Obține id-ul utilizatorului nou creat
                                        }
                                        LocalDate today = LocalDate.now();
                        				int currentWeekNumber = today.get(WeekFields.of(Locale.getDefault()).weekOfYear());
                        				int currentYear = today.getYear();
                        				String sqlInsertIntoWater = "INSERT INTO waterstats (user_id, week_number, year, monday_ml, tuesday_ml, wednesday_ml, thursday_ml, friday_ml, saturday_ml, sunday_ml) " +
                                                "VALUES ('" + userId + "', '" + currentWeekNumber + "', '" + currentYear + "', 0, 0, 0, 0, 0, 0, 0)";
                        				stat.executeUpdate(sqlInsertIntoWater);
                        				signup.setErrorLabelColor("green");
                                        signup.setErrorLabel("Account created successfully!");
                                        deleteSignUpFields();
                                    } else {
                                    	signup.setErrorLabelColor("red");
                                        signup.setErrorLabel("Account already exists");
                                    }
                                } catch (SQLException e1) {
                                    e1.printStackTrace();
                                } catch (NumberFormatException e1) {
                                	signup.setErrorLabel("Height or Weight must be numeric");
                                	signup.setErrorLabelColor("red");
                                }
                            } else {
                            	signup.setErrorLabelColor("red");
                                signup.setErrorLabel("Password and Confirm Password must be the same");
                            }
                        } else
                        {
                        	if(!signup.isIntenseChecked() && !signup.isModerateChecked() && !signup.isIntenseChecked())
                        	{
                        		signup.setErrorLabel("Select a physical activity");
                        		signup.setErrorLabelColor("red");
                        	}
                        	else
                        	{
                        		signup.setErrorLabel("Only one physical activity can be selected");
                        		signup.setErrorLabelColor("red");
                        	}
                        }
                        	}
                    }
                });

                // Event pentru butonul "Log Out" din Tracker
                tracker.addEventLogOutBtn(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                    	deleteLogInFields();
                    	deleteSignUpFields();
                        tracker.setVisible(false);  // Închide fereastra de Tracker
                        login.setVisible(true);     // Deschide fereastra de Login
                        tracker.setPrintLabel(null);
                    }
                });
                
                // Event pentru butonul de "Settings" din Tracker
                tracker.addEventSettingsBtn(new ActionListener() {
                	@Override
                	public void actionPerformed(ActionEvent e) {
                		// TODO Auto-generated method stub
                		tracker.dispose();
                		settings.setVisible(true);
                		tracker.setPrintLabel(null);
                		
                		Statement stat = d.getStatement();
                		username = login.getUsername();
                        String sqlWater = "SELECT hydration_goal, height, weight, physical_activity FROM users WHERE username='" + username + "'";
                        ResultSet rsWater;
						try {
							rsWater = stat.executeQuery(sqlWater);
							try {
							if (rsWater.next()) {
							    Integer goal = rsWater.getInt("hydration_goal");
							    Integer height = rsWater.getInt("height");
							    Integer weight = rsWater.getInt("weight");
							    String physicalActivity = rsWater.getString("physical_activity");
							    settings.setUserLabel("User: " + username);
							    settings.setHeightTextBox(height.toString());
							    settings.setWeightTextBox(weight.toString());
							    if(physicalActivity.equals("Sedentary"))
							    {
							    	settings.checkSedentaryCheckBox(true);
							    	settings.checkModerateCheckBox(false);
							    	settings.checkIntenseCheckBox(false);
							    }
							    else if(physicalActivity.equals("Moderate"))
							    {
							    	settings.checkSedentaryCheckBox(false);
							    	settings.checkModerateCheckBox(true);
							    	settings.checkIntenseCheckBox(false);
							    }
							    else
							    {
							    	settings.checkSedentaryCheckBox(false);
							    	settings.checkModerateCheckBox(false);
							    	settings.checkIntenseCheckBox(true);
							    }
							    settings.setGoalTextBox(goal.toString());
							}
						} catch (SQLException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
						} catch (SQLException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
                        
                	}
                });
                
                // Event pentru butonul de "Vizualizare Statistici" din Tracker
                tracker.addEventViewStatsBtn(new ActionListener() {
                	
					@Override
					public void actionPerformed(ActionEvent e) {
						// TODO Auto-generated method stub
						stats.resetWeeklyProgress();
						tracker.dispose();
						stats.setVisible(true);
						Statement stat = d.getStatement();
						String sql = "SELECT * FROM waterstats WHERE user_id = '" + ID + "'";
						
						try {
							
								String sqlUsers = "SELECT waterCount FROM users where id = '" + ID + "'";
								ResultSet rsUsers = stat.executeQuery(sqlUsers);
								if(rsUsers.next()) {
									int waterCount = rsUsers.getInt("waterCount");
									LocalDate today = LocalDate.now();
									String dayOfTheWeek = today.getDayOfWeek().toString();
									int weekNumber = today.get(WeekFields.of(Locale.getDefault()).weekOfYear());
									String sqlUpdateStats = "UPDATE waterstats SET week_number = '" + weekNumber + "'";
									stat.executeUpdate(sqlUpdateStats);
									switch(dayOfTheWeek)
									{
									case "MONDAY" :
										sqlUpdateStats = "UPDATE waterstats SET monday_ml = '" + waterCount + "' WHERE user_id = '" + ID + "'";
										stat.executeUpdate(sqlUpdateStats);
										break;
									case "TUESDAY" :
										sqlUpdateStats = "UPDATE waterstats SET tuesday_ml = '" + waterCount + "' WHERE user_id = '" + ID + "'";
										stat.executeUpdate(sqlUpdateStats);
										break;
									case "WEDNESDAY" :
										sqlUpdateStats = "UPDATE waterstats SET wednesday_ml = '" + waterCount + "' WHERE user_id = '" + ID + "'";
										stat.executeUpdate(sqlUpdateStats);
										break;
									case "THURSDAY" :
										sqlUpdateStats = "UPDATE waterstats SET thursday_ml = '" + waterCount + "' WHERE user_id = '" + ID + "'";
										stat.executeUpdate(sqlUpdateStats);
										break;
									case "FRIDAY" :
										sqlUpdateStats = "UPDATE waterstats SET friday_ml = '" + waterCount + "' WHERE user_id = '" + ID + "'";
										stat.executeUpdate(sqlUpdateStats);
										break;
									case "SATURDAY" :
										sqlUpdateStats = "UPDATE waterstats SET saturday_ml = '" + waterCount + "' WHERE user_id = '" + ID + "'";
										stat.executeUpdate(sqlUpdateStats);
										break;
									case "SUNDAY" :
										sqlUpdateStats = "UPDATE waterstats SET sunday_ml = '" + waterCount + "' WHERE user_id = '" + ID + "'";
										stat.executeUpdate(sqlUpdateStats);
										break;
									default:
										System.out.println("Nu merge");
									}
									ResultSet rs = stat.executeQuery(sql);
									if(rs.next())
									{
										int week_number = rs.getInt("week_number");
										int year = rs.getInt("year");
										stats.setWeekAndYearLabel("Saptamana " + week_number + " din anul " + year);
										
										
										int monday_ml = rs.getInt("monday_ml");
										stats.setLuni("LUNI: " +  monday_ml + " ml");
										
										int tuesday_ml = rs.getInt("tuesday_ml");
										stats.setMarti("MARTI: " + tuesday_ml + " ml");
										
										int wednesday_ml = rs.getInt("wednesday_ml");
										stats.setMiercuri("MIERCURI: " + wednesday_ml + " ml");
										
										int thursday_ml = rs.getInt("thursday_ml");
										stats.setJoi("JOI: " + thursday_ml + " ml");
										
										int friday_ml = rs.getInt("friday_ml");
										stats.setVineri("VINERI: " + friday_ml + " ml");
										
										int saturday_ml = rs.getInt("saturday_ml");
										stats.setSambata("SAMBATA: " + saturday_ml + " ml");
										
										int sunday_ml = rs.getInt("sunday_ml");
										stats.setDuminica("DUMINICA: " + sunday_ml + " ml");
										
										double procent = stats.calculateProgress();
										String procentFormatat = String.format("%.2f", procent);
										stats.setProgressLabel("<html>In aceasta saptamana ati consumat " + procentFormatat + "%<br>din obiectivul "
										        + "dumneavoastra curent saptamanal</html>");
										
									}
								}
						} catch (SQLException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
						
					}
                	
                });
                
                // Event pentru butonul de "Back" din Settings
                settings.addEventBackBtn(new ActionListener() {
                	@Override
                	public void actionPerformed(ActionEvent e) {
                		// TODO Auto-generated method stub
                		settings.dispose();
                		tracker.setVisible(true);
                		settings.setErrorLabel(null);
                	}
                });
                
                // Event pentru butonul de "Confirm" din Settings
                settings.addEventConfirmBtn(new ActionListener() {
                	@Override
                	public void actionPerformed(ActionEvent e) {
                		// TODO Auto-generated method stub
                		try {
                			int height = Integer.parseInt(settings.getHeightTextBox());
                			int weight = Integer.parseInt(settings.getWeightTextBox());
                			Integer goal = Integer.parseInt(settings.getGoalTextBox());
                			if((settings.isSedentaryChecked() && !settings.isModerateCheked() && !settings.isIntenseChecked())
                					|| (!settings.isSedentaryChecked() && settings.isModerateCheked() && !settings.isIntenseChecked())
                					|| (!settings.isSedentaryChecked() && !settings.isModerateCheked() && settings.isIntenseChecked()))
                			{
                				String physicalActivity;
                				if(settings.isSedentaryChecked())
                				{
                					physicalActivity = "Sedentary";
                				}
                				else if(settings.isModerateCheked())
                				{
                					physicalActivity = "Moderate";
                				}
                				else
                				{
                					physicalActivity = "Intense";
                				}
                				int newGoal = calculateGoal(height,weight,physicalActivity);
                				if(newGoal != goal)
                				{
                					goal = newGoal;
                				}
                				Statement stat = d.getStatement();
                				String sql = "UPDATE users SET height = '" + height + "', weight = '"
                						+ weight + "', hydration_goal = '" + goal + "', physical_activity = '"
                						+ physicalActivity +"' WHERE username = '" 
                						+ username + "'";
                				String sqlGetWaterCount = "SELECT waterCount FROM users WHERE username = '" + username + "'";
                				stat.executeUpdate(sql);
                				ResultSet rs = stat.executeQuery(sqlGetWaterCount);
                				if(rs.next()) {
	                				int currentWater = rs.getInt("waterCount");
	                				tracker.setGoalLabel(goal.toString());
	                				updateProgress(currentWater,goal);
	                				settings.setGoalTextBox(goal.toString());
	                				settings.setErrorLabel("Updates confirmed successfully");
	                				settings.setErrorLabelColor("green");
                				}
                				
                				
                			}
                			else if(!settings.isSedentaryChecked() && !settings.isModerateCheked() && !settings.isIntenseChecked())
                			{
                				settings.setErrorLabel("Physical activity must be selected");
                				settings.setErrorLabelColor("red");
                			}
                			else
                			{
                				settings.setErrorLabel("Only one physical activity can be selected");
                				settings.setErrorLabelColor("red");
                			}
                		} catch (NumberFormatException e1) {
                			settings.setErrorLabel("Height or Weight must be numeric");
                			settings.setErrorLabelColor("red");
                		} catch (SQLException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
                	}
                });
                
                // Event pentru butonul de "Back" din Stats
                stats.addEventBackBtn(new ActionListener() {

					@Override
					public void actionPerformed(ActionEvent e) {
						// TODO Auto-generated method stub
						stats.dispose();
						tracker.setVisible(true);
					}
                	
                });
                
            }
        });
    }
    /**
     * Metoda care returneaza username-ul
     * @return - username-ul
     */
    public static String getUsername() {
        return username;
    }
    /**
     * Metoda care returneaza ID-ul
     * @return - ID-ul
     */
    public static int getID()
    {
    	return ID;
    }
}
