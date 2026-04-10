import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PetHealthForm implements ActionListener {

    JFrame frame;
    JButton backButton, nextButton;
    JTextField illnessField, medField;
    JRadioButton vaccYes, vaccNo, fleaYes, fleaNo, ntrYes, ntrNo;

    public PetHealthForm() {
        // Frame
        frame = new JFrame("MiuMiu Pet Hotel - Pet Health");
        frame.setSize(600, 680);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Main Panel
        JPanel mainPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(mainPanel, BorderLayout.CENTER);

        // Health Info
        JPanel healthPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        healthPanel.setBorder(BorderFactory.createTitledBorder("Health Information"));

        illnessField = new JTextField();
        medField = new JTextField();

        healthPanel.add(new JLabel("Type of illness:"));
        healthPanel.add(illnessField);
        healthPanel.add(new JLabel("Medication Description:"));
        healthPanel.add(medField);

        mainPanel.add(healthPanel);

        // Vaccinated
        JPanel vaccPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        vaccPanel.setBorder(BorderFactory.createTitledBorder("Vaccinated"));

        vaccYes = new JRadioButton("Yes");
        vaccNo = new JRadioButton("No");
        ButtonGroup vaccGroup = new ButtonGroup();
        vaccGroup.add(vaccYes);
        vaccGroup.add(vaccNo);

        vaccPanel.add(vaccYes);
        vaccPanel.add(vaccNo);
        mainPanel.add(vaccPanel);

        // Fleas
        JPanel fleaPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fleaPanel.setBorder(BorderFactory.createTitledBorder("Fleas"));

        fleaYes = new JRadioButton("Yes");
        fleaNo = new JRadioButton("No");
        ButtonGroup fleaGroup = new ButtonGroup();
        fleaGroup.add(fleaYes);
        fleaGroup.add(fleaNo);

        fleaPanel.add(fleaYes);
        fleaPanel.add(fleaNo);
        mainPanel.add(fleaPanel);

        // Neutered
        JPanel ntrPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ntrPanel.setBorder(BorderFactory.createTitledBorder("Neutered"));

        ntrYes = new JRadioButton("Yes");
        ntrNo = new JRadioButton("No");
        ButtonGroup ntrGroup = new ButtonGroup();
        ntrGroup.add(ntrYes);
        ntrGroup.add(ntrNo);

        ntrPanel.add(ntrYes);
        ntrPanel.add(ntrNo);
        mainPanel.add(ntrPanel);

        // Footer Panel
        JPanel footerPanel = new JPanel(new BorderLayout());

        // Banner (optional)
        ImageIcon banner = new ImageIcon("assets\\footbanner.png");
        Image img = banner.getImage().getScaledInstance(600, 250, Image.SCALE_SMOOTH);
        JLabel bannerLabel = new JLabel(new ImageIcon(img));
        footerPanel.add(bannerLabel, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel();
        backButton = new JButton("Previous");
        nextButton = new JButton("Next");

        backButton.addActionListener(this);
        nextButton.addActionListener(this);

        buttonPanel.add(backButton);
        buttonPanel.add(nextButton);
        footerPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(footerPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

   @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            // Validation
            if (illnessField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Type of illness cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!illnessField.getText().matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(frame, "Type of illness must only contain letters.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (medField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Medication cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!medField.getText().matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(frame, "Medication must only contain letters.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!vaccYes.isSelected() && !vaccNo.isSelected()) {
                JOptionPane.showMessageDialog(frame, "Please select vaccination status.", "Missing Info", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!fleaYes.isSelected() && !fleaNo.isSelected()) {
                JOptionPane.showMessageDialog(frame, "Please select fleas status.", "Missing Info", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!ntrYes.isSelected() && !ntrNo.isSelected()) {
                JOptionPane.showMessageDialog(frame, "Please select neutered status.", "Missing Info", JOptionPane.WARNING_MESSAGE);
                return;
            }

        
            new HotelPackage().createAndShowGui();
            frame.dispose();
    } else if (e.getSource() == backButton) {
        new PetPage(); 
        frame.dispose();
    }
    }
}


