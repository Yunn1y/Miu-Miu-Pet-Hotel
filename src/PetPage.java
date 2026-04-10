import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PetPage extends JFrame implements ActionListener
{
    JButton next, prev;
    JTextField PetNameField, PetBreedField;
    JRadioButton age1, age2, age3;
    JRadioButton weight1, weight2, weight3;

    public PetPage()
    {

        //Frame setup
        setTitle("Miu Miu Pet Hotel");//title
        setSize(600, 690);//set size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//set close operation
        setLayout(new BorderLayout());// set layout

        //Banner Image56i 
        ImageIcon banner =new ImageIcon("assets\\pet_form.png");// load the image
        Image newImg = banner.getImage().getScaledInstance(600, 400, Image.SCALE_SMOOTH);// set and adjust the size of an image
        banner = new ImageIcon(newImg);// convert back to ImageIcon
        JLabel bannerLabel = new JLabel(banner,JLabel.CENTER);// create a label to hold the image
        add(bannerLabel, BorderLayout.NORTH);// add banner to the frame at the top

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(4, 1));
        add(mainPanel, BorderLayout.CENTER);// add main panel to center of frame

        // Pet Details Panel
        JPanel PetDetails = new JPanel(new GridLayout(2, 2, 5, 5));
        PetDetails.setBorder(BorderFactory.createTitledBorder("Pet Details"));

        // pet name
        JLabel PetNameLabel = new JLabel("Pet Name: ");// create label
        PetNameField = new JTextField(15);// create text field
                
        // pet breed
        JLabel PetBreedLabel = new JLabel("Pet Breed: ");// create label
        PetBreedField = new JTextField(15);// create text field
                
        //add to pet details panel
        PetDetails.add(PetNameLabel);
        PetDetails.add(PetNameField);
        PetDetails.add(PetBreedLabel);
        PetDetails.add(PetBreedField);
        mainPanel.add(PetDetails);

        //pet age
        JPanel PetAge = new JPanel(new GridLayout());// set layout
        PetAge.setBorder(BorderFactory.createTitledBorder("Pet Age"));// set border title
        JLabel AgeLabel = new JLabel("Age: ");// create label
        PetAge.add(AgeLabel);// add label to pet age panel

        //create radio buttons for age
        age1 = new JRadioButton("0–2 years");
        age2 = new JRadioButton("3–5 years");
        age3 = new JRadioButton("6 years and above");

        ButtonGroup ageGroup = new ButtonGroup();//group the radio buttons
        //add radio buttons to the group
        ageGroup.add(age1);
        ageGroup.add(age2);
        ageGroup.add(age3);

        //add radio buttons to pet age panel
        PetAge.add(age1);
        PetAge.add(age2);
        PetAge.add(age3);
        mainPanel.add(PetAge);
        
        //pet weight
        JPanel PetWeight = new JPanel(new GridLayout());// set layout
        PetWeight.setBorder(BorderFactory.createTitledBorder("Pet Weight"));// set border title
        JLabel WeightLabel = new JLabel("Weight: ");// create label
        PetWeight.add(WeightLabel);// add label to pet weight panel

        //create radio buttons 
        weight1 = new JRadioButton("0–5 kg");
        weight2 = new JRadioButton("6–10 kg");
        weight3 = new JRadioButton("11kg and above");

        //group the radio buttons
        ButtonGroup weightGroup = new ButtonGroup();

        //add radio buttons to the group
        weightGroup.add(weight1);
        weightGroup.add(weight2);
        weightGroup.add(weight3);


        //add radio buttons to pet weight panel
        PetWeight.add(weight1);
        PetWeight.add(weight2);
        PetWeight.add(weight3);

        //add pet weight panel to main panel
        mainPanel.add(PetWeight);

        //------Button Panel-------
        JPanel buttonPanel = new JPanel(); //declare button panel
        next= new JButton("Next");// declare next button
        next.addActionListener(this);// add action listener to next button
        prev = new JButton("Previous");// declare previous button
        prev.addActionListener(this);// add action listener to previous button

        buttonPanel.add(prev);// add previous button to button panel
        buttonPanel.add(next);// add next button to button panel
        add(buttonPanel, BorderLayout.SOUTH);// add button panel to the frame at the bottom
        mainPanel.add(buttonPanel);// add button panel to main panel

        setVisible(true);// set frame visibility
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == next) {
            // Validation
            if (PetNameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pet Name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!PetNameField.getText().matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(this, "Pet Name must only contain letters.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (PetBreedField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pet Breed cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!PetBreedField.getText().matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(this, "Pet Breed must only contain letters.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!age1.isSelected() && !age2.isSelected() && !age3.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please select Pet Age.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!weight1.isSelected() && !weight2.isSelected() && !weight3.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please select Pet Weight.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If all good, go to next page
            new PetHealthForm();
            dispose();
        } else if (e.getSource() == prev) {
            new owner();
            dispose();
        }
    }
    


}