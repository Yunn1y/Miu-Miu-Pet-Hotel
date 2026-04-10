import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class lastpage extends JFrame implements ActionListener { // added implements ActionListener

    JButton backButton, exitButton;

    public lastpage() {

        // frame
        // JFrame frame = new JFrame("MiuMiu Pet Hotel");// removed this line, use this
        setTitle("MiuMiu Pet Hotel");// to create frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// to close the frame
        setSize(600, 685);// set size of frame
        setLayout(new BorderLayout()); // to place the label text at the top

        // label
        JLabel label = new JLabel(" THANK YOU FOR TRUSTING US ! ");// create label
        label.setFont(new Font("Serif", Font.BOLD, 24));// set font for label
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setBorder(new EmptyBorder(30, 0, 0, 0)); // to adjust the padding of the label
        add(label, BorderLayout.NORTH);

        // image
        ImageIcon banner = new ImageIcon("assets\\banner.png");// load the image
        Image img = banner.getImage();
        Image adjustimgsize = img.getScaledInstance(600, 400, Image.SCALE_SMOOTH);// set and adjust the size of an image
        ImageIcon adjustedIcon = new ImageIcon(adjustimgsize);
        JLabel imageLabel = new JLabel(adjustedIcon); // create a label to hold the image
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setBorder(new EmptyBorder(0, 0, 5, 0)); // to adjust the padding of the image label
        add(imageLabel, BorderLayout.CENTER); // add image label to the frame

        // bottom text
        JLabel bottomtextlabel = new JLabel(" Our team promises to provide the ");// create bottomtextlabel
        JLabel bottomtextlabel2 = new JLabel(" best care for your beloved pets! ");
        bottomtextlabel.setFont(new Font("Serif", Font.ITALIC, 20));// set font for label
        bottomtextlabel2.setFont(new Font("Serif", Font.ITALIC, 20));
        bottomtextlabel.setHorizontalAlignment(SwingConstants.CENTER);
        bottomtextlabel2.setHorizontalAlignment(SwingConstants.CENTER);
        bottomtextlabel.setBorder(new EmptyBorder(20, 30, 25, 0)); // to adjust the padding of the label
        bottomtextlabel2.setBorder(new EmptyBorder(0, 30, 50, 0));

        // buttons
        backButton = new JButton("Previous");
        exitButton = new JButton("Exit");

        // Add action listeners
        backButton.addActionListener(this);
        exitButton.addActionListener(this);

        // Add buttons to a panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(exitButton);

        // bottom text + buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS)); // vertical stacking
        bottomtextlabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        bottomtextlabel2.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        bottomtextlabel.setBorder(new EmptyBorder(20, 0, 5, 0)); // symmetric
        bottomtextlabel2.setBorder(new EmptyBorder(0, 0, 15, 0));

        bottomPanel.add(bottomtextlabel);
        bottomPanel.add(bottomtextlabel2);
        bottomPanel.add(Box.createVerticalStrut(20)); // spacing before buttons
        bottomPanel.add(buttonPanel);
        bottomPanel.add(Box.createVerticalStrut(30)); // spacing at the bottom

        // Add button panel to the bottom of the frame
        add(bottomPanel, BorderLayout.SOUTH);

        // Make the frame visible
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            // Go back to HotelPackage GUI
            dispose();
            HotelPackage hp = new HotelPackage();
            hp.createAndShowGui();
        } else if (e.getSource() == exitButton) {
            // Ask user whether to exit or start new booking
            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Exit or make a new booking?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    new Object[] { "New Booking", "Exit" },
                    "Exit");

            if (choice == JOptionPane.YES_OPTION) {
                // Start new booking (owner page)
                dispose();
                new owner();
            } else if (choice == JOptionPane.NO_OPTION) {
                // Exit program
                System.exit(0);
            }
        }
    }

}
