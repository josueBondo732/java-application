package datavalidationsystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

/**
 * Data Validation System - Java Swing
 * A simple desktop form that validates personal/student information.
 */
public class DataValidationSystem extends JFrame {

    private final JTextField nameField = new JTextField(22);
    private final JTextField studentField = new JTextField(22);
    private final JTextField dobField = new JTextField(22);
    private final JComboBox<String> genderBox =
            new JComboBox<>(new String[]{"Select gender", "Female", "Male", "Other"});
    private final JTextField contactField = new JTextField(22);
    private final JTextField emailField = new JTextField(22);
    private final JLabel statusLabel = new JLabel("Enter your details, then select Save.");

    private static final Pattern NAME_PATTERN =
            Pattern.compile("[\\p{L}][\\p{L} .'-]{1,59}");
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("\\+?[0-9]{9,15}");

    public DataValidationSystem() {
        setTitle("Data Validation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(620, 650);
        setMinimumSize(new Dimension(560, 600));
        setLocationRelativeTo(null);
        setContentPane(buildInterface());
    }

    private JPanel buildInterface() {
        JPanel root = new JPanel(new BorderLayout(0, 18));
        root.setBackground(new Color(245, 248, 252));
        root.setBorder(new EmptyBorder(22, 28, 22, 28));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(new Color(23, 54, 93));
        header.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel title = new JLabel("DATA VALIDATION SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        JLabel subtitle = new JLabel("Student Information Registration");
        subtitle.setForeground(new Color(220, 232, 245));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 228, 238)),
                new EmptyBorder(22, 22, 22, 22)));

        addField(form, 0, "Name and Surname", nameField);
        addField(form, 1, "ID / Student Number", studentField);
        addField(form, 2, "Date of Birth (YYYY-MM-DD)", dobField);
        addField(form, 3, "Gender", genderBox);
        addField(form, 4, "Contact Number", contactField);
        addField(form, 5, "Email Address", emailField);

        JButton saveButton = createButton("SAVE", new Color(34, 116, 165));
        JButton clearButton = createButton("CLEAR", new Color(100, 116, 139));
        JButton exitButton = createButton("EXIT", new Color(180, 65, 65));

        saveButton.addActionListener(e -> validateAndSave());
        clearButton.addActionListener(e -> clearForm());
        exitButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to exit?", "Confirm Exit",
                    JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        buttons.setBackground(new Color(245, 248, 252));
        buttons.add(saveButton);
        buttons.add(clearButton);
        buttons.add(exitButton);

        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(70, 85, 100));

        JPanel bottom = new JPanel(new BorderLayout(0, 10));
        bottom.setBackground(new Color(245, 248, 252));
        bottom.add(statusLabel, BorderLayout.NORTH);
        bottom.add(buttons, BorderLayout.SOUTH);

        root.add(header, BorderLayout.NORTH);
        root.add(form, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);
        return root;
    }

    private void addField(JPanel panel, int row, String label, JComponent input) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.35;
        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("Arial", Font.BOLD, 13));
        fieldLabel.setForeground(new Color(40, 55, 75));
        panel.add(fieldLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.65;
        input.setFont(new Font("Arial", Font.PLAIN, 13));
        input.setPreferredSize(new Dimension(260, 34));
        panel.add(input, gbc);
    }

    private JButton createButton(String text, Color colour) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(colour);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 20, 10, 20));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private String validateForm() {
        String name = nameField.getText().trim();
        String student = studentField.getText().trim();
        String dob = dobField.getText().trim();
        String gender = (String) genderBox.getSelectedItem();
        String contact = contactField.getText().trim();
        String email = emailField.getText().trim();

        // Presence check and name type/format/length checks
        if (name.isEmpty()) return "Name and surname are required.";
        if (name.length() < 2 || name.length() > 60)
            return "Name must contain between 2 and 60 characters.";
        if (!NAME_PATTERN.matcher(name).matches())
            return "Name can contain letters, spaces, apostrophes, dots or hyphens only.";

        // Student number: presence, type, and length checks.
        if (student.isEmpty()) return "ID / Student Number is required.";
        if (!student.matches("[A-Za-z0-9-]+"))
            return "Student number may contain letters, numbers and hyphens only.";
        if (student.length() < 5 || student.length() > 20)
            return "Student number must contain 5 to 20 characters.";

        // Date parsing and range check.
        if (dob.isEmpty()) return "Date of birth is required.";
        LocalDate birthDate;
        try {
            birthDate = LocalDate.parse(dob);
        } catch (DateTimeParseException ex) {
            return "Enter date of birth in YYYY-MM-DD format (example: 2004-10-31).";
        }
        if (birthDate.isAfter(LocalDate.now()))
            return "Date of birth cannot be in the future.";
        int age = Period.between(birthDate, LocalDate.now()).getYears();
        if (age < 1 || age > 120)
            return "Calculated age must be between 1 and 120 years.";

        // Selection/presence check.
        if (genderBox.getSelectedIndex() == 0 || gender == null)
            return "Please select a gender.";

        // Contact number type and length checks.
        if (contact.isEmpty()) return "Contact number is required.";
        if (!PHONE_PATTERN.matcher(contact).matches())
            return "Contact number must contain 9 to 15 digits, with an optional leading +.";

        // Email presence and format check.
        if (email.isEmpty()) return "Email address is required.";
        if (email.length() > 100 || !EMAIL_PATTERN.matcher(email).matches())
            return "Please enter a valid email address.";

        return null;
    }

    private void validateAndSave() {
        String error = validateForm();
        if (error != null) {
            statusLabel.setForeground(new Color(180, 45, 45));
            statusLabel.setText("Validation failed: " + error);
            JOptionPane.showMessageDialog(this, error,
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        statusLabel.setForeground(new Color(30, 130, 75));
        statusLabel.setText("All fields passed validation.");
        JOptionPane.showMessageDialog(this,
                "All information is valid and has passed the checks.",
                "Validation Successful", JOptionPane.INFORMATION_MESSAGE);
        // This assignment version validates and confirms data; it does not store records in a database.
    }

    private void clearForm() {
        nameField.setText("");
        studentField.setText("");
        dobField.setText("");
        genderBox.setSelectedIndex(0);
        contactField.setText("");
        emailField.setText("");
        statusLabel.setForeground(new Color(70, 85, 100));
        statusLabel.setText("Form cleared. Enter your details.");
        nameField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DataValidationSystem().setVisible(true));
    }
}
