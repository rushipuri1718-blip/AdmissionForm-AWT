package form;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdmissionForm extends Frame implements ActionListener {

    final String URL = "jdbc:mysql://localhost:3306/college_db";
    final String USER = "root"; 
    final String PASS = "rushi@123";

    Connection conn = null;
    PreparedStatement preparedStatement = null;

    TextField t1, t2, t3, tEmail, tMobile;
    Choice languageChoice;
    Scrollbar ageScroll;
    Label ageLabel;
    TextArea ta1;
    Checkbox r1, r2;

    public AdmissionForm() {
        super("My Admission Form");

        setSize(500, 900);
        setLayout(null);

        Label l1, l2, l3, lEmail, lMobile, l4, lAge, lLang;

        CheckboxGroup cbg = new CheckboxGroup();
        Button submit = new Button("Submit");

        
        r1 = new Checkbox("Male", cbg, true);
        r2 = new Checkbox("Female", cbg, false);

        
        l1 = new Label("First Name");
        l2 = new Label("Middle Name");
        l3 = new Label("Last Name");
        lEmail = new Label("Email");
        lMobile = new Label("Mobile No");
        l4 = new Label("Gender");
        lAge = new Label("Age");
        lLang = new Label("Language");

      
        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();
        tEmail = new TextField();
        tMobile = new TextField();

       
        ageScroll = new Scrollbar(Scrollbar.HORIZONTAL, 18, 1, 18, 100);
        ageLabel = new Label("Selected Age: 18");

        ageScroll.addAdjustmentListener(new AdjustmentListener() {
            public void adjustmentValueChanged(AdjustmentEvent e) {
                ageLabel.setText("Selected Age: " + ageScroll.getValue());
            }
        });

      
        languageChoice = new Choice();
        languageChoice.add("Marathi");
        languageChoice.add("Hindi");
        languageChoice.add("English");

    
        l1.setBounds(30, 50, 80, 20);
        t1.setBounds(120, 50, 300, 25);

        l2.setBounds(30, 90, 80, 20);
        t2.setBounds(120, 90, 300, 25);

        l3.setBounds(30, 130, 80, 20);
        t3.setBounds(120, 130, 300, 25);

        lEmail.setBounds(30, 170, 80, 20);
        tEmail.setBounds(120, 170, 300, 25);

        lMobile.setBounds(30, 210, 80, 20);
        tMobile.setBounds(120, 210, 300, 25);

        l4.setBounds(30, 250, 80, 20);
        r1.setBounds(120, 250, 80, 25);
        r2.setBounds(210, 250, 100, 25);

        lAge.setBounds(30, 290, 80, 20);
        ageScroll.setBounds(120, 290, 200, 20);
        ageLabel.setBounds(330, 290, 150, 20);

        lLang.setBounds(30, 330, 80, 20);
        languageChoice.setBounds(120, 330, 150, 20);

        submit.setBounds(150, 380, 80, 30);

       
        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);
        add(lEmail); add(tEmail);
        add(lMobile); add(tMobile);
        add(l4); add(r1); add(r2);

        add(lAge); add(ageScroll); add(ageLabel);
        add(lLang); add(languageChoice);

        submit.addActionListener(this);
        add(submit);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (t1.getText().isEmpty() || t2.getText().isEmpty() || t3.getText().isEmpty() ||
            tEmail.getText().isEmpty() || tMobile.getText().isEmpty()) {

            System.out.println("All fields are required!");
            return; 
        }

        System.out.println("First Name: " + t1.getText());
        
        System.out.println("Middle Name: " + t2.getText());
        
        System.out.println("Last Name: " + t3.getText());
        
        System.out.println("Email: " + tEmail.getText());
        
        System.out.println("Mobile: " + tMobile.getText());
        
        System.out.println("Gender: " + (r1.getState() ? "Male" : "Female"));
        
        System.out.println("Age: " + ageScroll.getValue());
        
        System.out.println("Language: " + languageChoice.getSelectedItem());

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASS);

            String sql = "INSERT INTO admission (first_name, middle_name, last_name, email, mobile, gender, age, language) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setString(1, t1.getText());
            
            preparedStatement.setString(2, t2.getText());
            
            preparedStatement.setString(3, t3.getText());
            
            preparedStatement.setString(4, tEmail.getText());
            
            preparedStatement.setString(5, tMobile.getText());
            
            preparedStatement.setString(6, (r1.getState() ? "Male" : "Female"));
            
            preparedStatement.setInt(7, ageScroll.getValue());
            
            preparedStatement.setString(8, languageChoice.getSelectedItem());
            

            int rows = preparedStatement.executeUpdate();
            if (rows > 0)
                System.out.println("Record inserted successfully!");
            else
                System.out.println("Failed to insert record.");

        } catch (Exception ex) {
            System.err.println(ex);
        } finally {
            try {
                if (preparedStatement != null) preparedStatement.close();
                if (conn != null) conn.close();
            } catch (Exception ex) {
                System.err.println(ex);
            }
        }
    }
}
