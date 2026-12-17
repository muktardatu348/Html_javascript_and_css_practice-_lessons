import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame implements ActionListener {
    // Component declarations
    JTextField tfName, tfID, tfEmail, tfPhone, tfBirth, tfOther;
    JPasswordField pfPassword;
    JRadioButton rbMale, rbFemale;
    JComboBox<String> cbDept;
    JCheckBox chkJava, chkCpp, chkPython, chkJS, chkOther;
    // Course Selection Checkboxes
    JCheckBox cData, cOOP, cDB, cOS, cWeb;
    JTextArea taAddress;
    JButton btnSubmit, btnClear, btnExit;

    public RegistrationForm() {
        setTitle("Student Registration Form");
        // Adjusted size to ensure everything fits
        setSize(850, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Main Container Panel
        JPanel container = new JPanel(new GridBagLayout());
        container.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.fill = GridBagConstraints.BOTH;

        // --- 1. Personal Information (Left) ---
        // Reduced preferred size to prevent pushing buttons out
        JPanel pinfoPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        pinfoPanel.setBorder(BorderFactory.createTitledBorder("Personal Information"));
        pinfoPanel.setPreferredSize(new Dimension(400, 250)); 

        pinfoPanel.add(new JLabel("Full Name:")); tfName = new JTextField(); pinfoPanel.add(tfName);
        pinfoPanel.add(new JLabel("Student ID:")); tfID = new JTextField(); pinfoPanel.add(tfID);
        pinfoPanel.add(new JLabel("Password:")); pfPassword = new JPasswordField(); pinfoPanel.add(pfPassword);
        
        pinfoPanel.add(new JLabel("Gender:"));
        JPanel genderGrp = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        rbMale = new JRadioButton("Male"); rbFemale = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup(); bg.add(rbMale); bg.add(rbFemale);
        genderGrp.add(rbMale); genderGrp.add(rbFemale);
        pinfoPanel.add(genderGrp);

        pinfoPanel.add(new JLabel("Date of Birth:")); tfBirth = new JTextField("dd/mm/yyyy"); pinfoPanel.add(tfBirth);
        pinfoPanel.add(new JLabel("Email:")); tfEmail = new JTextField(); pinfoPanel.add(tfEmail);
        pinfoPanel.add(new JLabel("Phone:")); tfPhone = new JTextField(); pinfoPanel.add(tfPhone);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.5; gbc.weighty = 0.5;
        container.add(pinfoPanel, gbc);

        // --- 2. Right Column (Department & Skills) ---
        JPanel rightCol = new JPanel(new GridLayout(2, 1, 5, 5));
       
        
        JPanel deptPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        deptPanel.setBorder(BorderFactory.createTitledBorder("Department"));
        cbDept = new JComboBox<>(new String[]{"Computer Science", "Information Technology", "Engineering"});
        deptPanel.add(new JLabel("Select Department: ")); deptPanel.add(cbDept);
        rightCol.add(deptPanel);
         rightCol.setPreferredSize(new Dimension(300,80));

        JPanel skillsPanel = new JPanel(new GridLayout(3, 2));
        skillsPanel.setPreferredSize(new Dimension(300,80));
        skillsPanel.setBorder(BorderFactory.createTitledBorder("Programming Skills"));
        chkJava = new JCheckBox("Java"); chkCpp = new JCheckBox("C++");
        chkPython = new JCheckBox("Python"); chkJS = new JCheckBox("JavaScript");
        chkOther = new JCheckBox("Other"); tfOther = new JTextField();
        skillsPanel.add(chkJava); skillsPanel.add(chkCpp);
        skillsPanel.add(chkPython); skillsPanel.add(chkJS);
        skillsPanel.add(chkOther); skillsPanel.add(tfOther);
        rightCol.add(skillsPanel);

        gbc.gridx = 1; gbc.gridy = 0;
        container.add(rightCol, gbc);

        // --- 3. Bottom Row (Course Selection & Address) ---
        // Course Selection - CHANGED TO CHECKBOXES
        JPanel coursePanel = new JPanel(new GridLayout(5, 1));
        coursePanel.setBorder(BorderFactory.createTitledBorder("Course Selection"));
        cData = new JCheckBox("Data Structures");
        cOOP = new JCheckBox("Object Oriented Programming");
        cDB = new JCheckBox("Database Systems");
        cOS = new JCheckBox("Operating Systems");
        cWeb = new JCheckBox("Web Development");
        coursePanel.add(cData); coursePanel.add(cOOP); coursePanel.add(cDB); 
        coursePanel.add(cOS); coursePanel.add(cWeb);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.weighty = 0.4;
        container.add(coursePanel, gbc);

        // Address
        JPanel addrPanel = new JPanel(new BorderLayout());
        addrPanel.setBorder(BorderFactory.createTitledBorder("Address"));
        taAddress = new JTextArea(5, 20);
        addrPanel.add(new JScrollPane(taAddress), BorderLayout.CENTER);
        
        gbc.gridx = 1; gbc.gridy = 1;
        container.add(addrPanel, gbc);

        add(container, BorderLayout.CENTER);

        // --- 4. Buttons (Centered and Visible) ---
    
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));

        btnSubmit = new JButton("Submit");
        btnSubmit.setBackground(new Color(70, 130, 180)); // Steel Blue
        btnSubmit.setForeground(Color.WHITE);

        btnClear = new JButton("Clear");
        btnClear.setBackground(new Color(255, 165, 0)); // Orange
        btnClear.setForeground(Color.BLACK);

        btnExit = new JButton("Exit");
        btnExit.setBackground(new Color(200, 0, 0)); // Dark Red
        btnExit.setForeground(Color.WHITE);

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
            JOptionPane.showMessageDialog(this, "Data Submitted Successfully!");
        } else if (e.getSource() == btnClear) {
            // Clearing logic
            tfName.setText(""); tfID.setText(""); tfEmail.setText("");
            tfPhone.setText(""); tfBirth.setText("dd/mm/yyyy");
            pfPassword.setText(""); taAddress.setText("");
            // Clear all checkboxes
            JCheckBox[] boxes = {chkJava, chkCpp, chkPython, chkJS, chkOther, cData, cOOP, cDB, cOS, cWeb};
            for(JCheckBox b : boxes) b.setSelected(false);
        } else if (e.getSource() == btnExit) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}