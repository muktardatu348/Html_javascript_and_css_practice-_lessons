import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;

public class RegistrationFormFinal extends JFrame implements ActionListener {
    // Component declarations
    JTextField tfName, tfID, tfEmail, tfPhone, tfBirth, tfOther;
    JPasswordField pfPassword;
    JRadioButton rbMale, rbFemale;
    JComboBox<String> cbDept;
    JCheckBox chkJava, chkCpp, chkPython, chkJS, chkOther;
    JList<String> listCourses;
    JTextArea taAddress;
    JButton btnSubmit, btnClear, btnExit;

    public RegistrationFormFinal() {
        setTitle("Student Registration Form");
        setSize(900, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout(10, 10));

        // Main Container Panel
        JPanel container = new JPanel(new GridBagLayout());
        container.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.BOTH;

        // --- 1. Personal Information (Top Left) ---
        JPanel pinfoPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        pinfoPanel.setBorder(BorderFactory.createTitledBorder(null, "Personal Information", TitledBorder.LEFT, TitledBorder.TOP));
        pinfoPanel.setPreferredSize(new Dimension(550, 350));

        pinfoPanel.add(new JLabel("Full Name:")); tfName = new JTextField(); pinfoPanel.add(tfName);
        pinfoPanel.add(new JLabel("Student ID:")); tfID = new JTextField(); pinfoPanel.add(tfID);
        pinfoPanel.add(new JLabel("Password:")); pfPassword = new JPasswordField(); pinfoPanel.add(pfPassword);
        
        pinfoPanel.add(new JLabel("Gender:"));
        JPanel genderGrp = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rbMale = new JRadioButton("Male"); rbFemale = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup(); bg.add(rbMale); bg.add(rbFemale);
        genderGrp.add(rbMale); genderGrp.add(rbFemale);
        pinfoPanel.add(genderGrp);

        pinfoPanel.add(new JLabel("Date of Birth:")); tfBirth = new JTextField("dd/mm/yyyy"); pinfoPanel.add(tfBirth);
        pinfoPanel.add(new JLabel("Email:")); tfEmail = new JTextField(); pinfoPanel.add(tfEmail);
        pinfoPanel.add(new JLabel("Phone:")); tfPhone = new JTextField(); pinfoPanel.add(tfPhone);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.6;
        container.add(pinfoPanel, gbc);

        // --- 2. Right Column (Department & Skills) ---
        JPanel rightCol = new JPanel(new GridBagLayout());
        GridBagConstraints rGbc = new GridBagConstraints();
        rGbc.fill = GridBagConstraints.HORIZONTAL;
        rGbc.weightx = 1.0;
        rGbc.gridx = 0;

        // Department
        JPanel deptPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        deptPanel.setBorder(BorderFactory.createTitledBorder("Department"));
        cbDept = new JComboBox<>(new String[]{"Computer Science", "Information Technology", "Engineering"});
        deptPanel.add(new JLabel("Select Department: ")); deptPanel.add(cbDept);
        rGbc.gridy = 0; rightCol.add(deptPanel, rGbc);

        // Skills
        JPanel skillsPanel = new JPanel(new GridLayout(3, 2));
        skillsPanel.setBorder(BorderFactory.createTitledBorder("Programming Skills (Select all that apply)"));
        chkJava = new JCheckBox("Java"); chkCpp = new JCheckBox("C++");
        chkPython = new JCheckBox("Python"); chkJS = new JCheckBox("JavaScript");
        chkOther = new JCheckBox("Other"); tfOther = new JTextField(10);
        skillsPanel.add(chkJava); skillsPanel.add(chkCpp);
        skillsPanel.add(chkPython); skillsPanel.add(chkJS);
        skillsPanel.add(chkOther); skillsPanel.add(tfOther);
        
        rGbc.gridy = 1; rightCol.add(skillsPanel, rGbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.4;
        container.add(rightCol, gbc);

        // --- 3. Bottom Row (Course Selection & Address) ---
        // Course Selection
        JPanel coursePanel = new JPanel(new BorderLayout());
        coursePanel.setBorder(BorderFactory.createTitledBorder("Course Selection"));
        String[] courses = {"Data Structures", "Object Oriented Programming", "Database Systems", "Operating Systems", "Web Development"};
        listCourses = new JList<>(courses);
        coursePanel.add(new JScrollPane(listCourses), BorderLayout.CENTER);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.weighty = 0.3;
        container.add(coursePanel, gbc);

        // Address
        JPanel addrPanel = new JPanel(new BorderLayout());
        addrPanel.setBorder(BorderFactory.createTitledBorder("Address"));
        taAddress = new JTextArea();
        addrPanel.add(new JScrollPane(taAddress), BorderLayout.CENTER);
        
        gbc.gridx = 1; gbc.gridy = 1;
        container.add(addrPanel, gbc);

        add(container, BorderLayout.CENTER);

        // --- 4. Buttons (Footer) ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        
        btnSubmit = new JButton("Submit");
        btnSubmit.setBackground(new Color(100, 149, 237)); // Cornflower Blue
        btnSubmit.setForeground(Color.WHITE);

        btnClear = new JButton("Clear");
        btnClear.setBackground(new Color(255, 193, 7)); // Amber/Yellow
        btnClear.setForeground(Color.BLACK);

        btnExit = new JButton("Exit");
        btnExit.setBackground(new Color(220, 53, 69)); // Crimson Red
        btnExit.setForeground(Color.WHITE);

        // Add Listeners
        btnSubmit.addActionListener(this);
        btnClear.addActionListener(this);
        btnExit.addActionListener(this);

        buttonPanel.add(btnSubmit); buttonPanel.add(btnClear); buttonPanel.add(btnExit);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            String result = "Registration Successful for: " + tfName.getText();
            JOptionPane.showMessageDialog(this, result);
        } else if (e.getSource() == btnClear) {
            tfName.setText(""); tfID.setText(""); tfEmail.setText("");
            tfPhone.setText(""); tfBirth.setText("dd/mm/yyyy");
            pfPassword.setText(""); taAddress.setText("");
            chkJava.setSelected(false); chkCpp.setSelected(false);
            chkPython.setSelected(false); chkJS.setSelected(false);
            chkOther.setSelected(false);
        } else if (e.getSource() == btnExit) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        // Use System Look and Feel for a cleaner window style
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } 
        catch (Exception ignored) {}
        new RegistrationFormFinal();
    }
}