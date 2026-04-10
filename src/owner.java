import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class owner extends JFrame implements ActionListener {

    JButton btnNext, btnCancel;
    JTextField ownerNameField;
    JTextField ownerContactField;
    JTextField ownerAddressField;
    JTextField txtEmergencyNum;
    JLabel lblEmergencyNum;

    public owner() {
        setTitle("Miu Miu Pet Hotel");
        setSize(600, 670);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);

        // ===== Owner Details Panel =====
        JPanel ownerDetails = new JPanel(new BorderLayout());
        ownerDetails.setBackground(Color.WHITE);
        ownerDetails.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(Color.BLACK, 2),
                "Owner Details",
                TitledBorder.DEFAULT_JUSTIFICATION,
                TitledBorder.DEFAULT_POSITION,
                new Font("Arial", Font.BOLD, 12),
                Color.BLACK
        ));

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 6, 6));
        formPanel.setBackground(Color.WHITE);

        // ===== Owner Name =====
        JLabel lblOwnerName = new JLabel("Owner Name:");
        ownerNameField = new JTextField(15);

        // ===== Gender =====
        JLabel lblGender = new JLabel("Gender:");
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.setBackground(Color.WHITE);
        genderPanel.add(male);
        genderPanel.add(female);

        // ===== Owner Contact =====
        JLabel lblOwnerContact = new JLabel("Owner Contact:");
        ownerContactField = new JTextField(15);

        // ===== Preferred Contact Method =====
        JLabel lblContact = new JLabel("Preferred contact method:");
        String[] contactChoice = {"Call", "WhatsApp", "Email"};
        JComboBox<String> comboChoice = new JComboBox<>(contactChoice);
        comboChoice.setSelectedIndex(1);

        // ===== Emergency Contact =====
        JLabel lblEmergency = new JLabel("Emergency Contact Available:");
        JRadioButton rbYes = new JRadioButton("Yes");
        JRadioButton rbNo = new JRadioButton("No");
        ButtonGroup emergencyGroup = new ButtonGroup();
        emergencyGroup.add(rbYes);
        emergencyGroup.add(rbNo);

        JPanel emergencyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        emergencyPanel.setBackground(Color.WHITE);
        emergencyPanel.add(rbYes);
        emergencyPanel.add(rbNo);

        // ===== Owner Address =====
        JLabel lblOwnerAddress = new JLabel("Owner Address:");
        ownerAddressField = new JTextField(15);

        // ===== Emergency Contact Number =====
        lblEmergencyNum = new JLabel("Emergency Contact Number:");
        txtEmergencyNum = new JTextField(15);
        lblEmergencyNum.setVisible(false);
        txtEmergencyNum.setVisible(false);

        rbYes.addActionListener(this);
        rbNo.addActionListener(this);

        // Add components to formPanel
        formPanel.add(lblOwnerName);
        formPanel.add(ownerNameField);
        formPanel.add(lblOwnerContact);
        formPanel.add(ownerContactField);
        formPanel.add(lblOwnerAddress);
        formPanel.add(ownerAddressField);
        formPanel.add(lblGender);
        formPanel.add(genderPanel);
        formPanel.add(lblContact);
        formPanel.add(comboChoice);
        formPanel.add(lblEmergency);
        formPanel.add(emergencyPanel);
        formPanel.add(lblEmergencyNum);
        formPanel.add(txtEmergencyNum);

        ownerDetails.add(formPanel, BorderLayout.CENTER);

        // ===== Banner Image =====
        ImageIcon originalIcon = new ImageIcon("assets\\pet_owner.png");
        Image img = originalIcon.getImage();
        Image resizedImg = img.getScaledInstance(600, 300, Image.SCALE_SMOOTH);
        JLabel bannerLabel = new JLabel(new ImageIcon(resizedImg));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.add(bannerLabel, BorderLayout.NORTH);
        topPanel.add(ownerDetails, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // ===== Buttons =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);

        btnNext = new JButton("Next");
        btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(this);
        btnNext.addActionListener(this);

        buttonPanel.add(btnCancel);
        buttonPanel.add(btnNext);

        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnNext) {
            // Validate Owner Name (only letters and spaces)
            if (!ownerNameField.getText().matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(this, "Owner Name must contain only letters!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate Owner Contact (must be 11 digits)
            if (!ownerContactField.getText().matches("\\d{11}")) {
                JOptionPane.showMessageDialog(this, "Owner Contact must be exactly 11 digits!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate Emergency Contact Number (if visible)
            if (txtEmergencyNum.isVisible() && !txtEmergencyNum.getText().matches("\\d{11}")) {
                JOptionPane.showMessageDialog(this, "Emergency Contact Number must be exactly 11 digits!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Proceed to next page
            new PetPage();
            dispose();
        } else if (e.getSource() == btnCancel) {
            int confirm = JOptionPane.showConfirmDialog(this, "Exit Miu Miu Pet Hotel?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        } else if (e.getSource() instanceof JRadioButton) {
            JRadioButton rb = (JRadioButton) e.getSource();
            if (rb.getText().equals("Yes")) {
                lblEmergencyNum.setVisible(true);
                txtEmergencyNum.setVisible(true);
            } else {
                lblEmergencyNum.setVisible(false);
                txtEmergencyNum.setVisible(false);
                txtEmergencyNum.setText("");
            }
        }
    }

}
