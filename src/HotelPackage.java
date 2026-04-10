import javax.swing.*;
import java.awt.*;
import java.util.Date;
import java.util.Locale;
import java.text.NumberFormat;

public class HotelPackage {

    // Declare components as instance variables
    JFrame frame = new JFrame("MiuMiu Pet Hotel");

    JPanel pnlPackage, pnlDate, pnlTotal, pnlTop, pnlBottom;
    JRadioButton rbCubical, rbDeluxe, rbLuxury;
    ButtonGroup bgPackage;

    JLabel lblCheckIn, lblCheckOut, lblDay, lblTotal;
    JTextField txtDay;
    JButton btnCalculate, btnPrevious, btnNext;
    JSpinner spCheckIn, spCheckOut;

    int pricePerNight = 0;

    // constructor
    public HotelPackage() 
    {  
    
    }

    public void createAndShowGui() {

        frame.setSize(600, 690);

        ToolTipManager.sharedInstance().setInitialDelay(0);
        ToolTipManager.sharedInstance().setDismissDelay(10000);

        // ===== PACKAGE =====
        pnlPackage = new JPanel();
        pnlPackage.setBorder(BorderFactory.createTitledBorder("Hotel Package"));
        pnlPackage.setLayout(new GridLayout(3, 1));

        rbCubical = new JRadioButton("Cubicle - RM100/night");
        rbDeluxe = new JRadioButton("Deluxe - RM150/night");
        rbLuxury = new JRadioButton("Luxury - RM200/night");

        bgPackage = new ButtonGroup();
        bgPackage.add(rbCubical);
        bgPackage.add(rbDeluxe);
        bgPackage.add(rbLuxury);

        rbCubical.setToolTipText("Small but cozy cubicle room");
        rbDeluxe.setToolTipText("Spacious deluxe room with extra comfort");
        rbLuxury.setToolTipText("Luxury suite with premium facilities");

        JPanel pnlCubical = new JPanel(new BorderLayout());
        pnlCubical.add(rbCubical, BorderLayout.NORTH);
        ImageIcon cubicalIcon = new ImageIcon("assets\\cubicle_hotel.png");
        Image cubicalImg = cubicalIcon.getImage().getScaledInstance(320, 300, Image.SCALE_SMOOTH);
        pnlCubical.add(new JLabel(new ImageIcon(cubicalImg)), BorderLayout.CENTER);

        JPanel pnlDeluxe = new JPanel(new BorderLayout());
        pnlDeluxe.add(rbDeluxe, BorderLayout.NORTH);
        ImageIcon deluxeIcon = new ImageIcon("assets\\deluxe_hotel.png");
        Image deluxeImg = deluxeIcon.getImage().getScaledInstance(320, 300, Image.SCALE_SMOOTH);
        pnlDeluxe.add(new JLabel(new ImageIcon(deluxeImg)), BorderLayout.CENTER);

        JPanel pnlLuxury = new JPanel(new BorderLayout());
        pnlLuxury.add(rbLuxury, BorderLayout.NORTH);
        ImageIcon luxuryIcon = new ImageIcon("assets\\luxury_hotel.png");
        Image luxuryImg = luxuryIcon.getImage().getScaledInstance(320, 300, Image.SCALE_SMOOTH);
        pnlLuxury.add(new JLabel(new ImageIcon(luxuryImg)), BorderLayout.CENTER);

        pnlPackage.add(pnlCubical);
        pnlPackage.add(pnlDeluxe);
        pnlPackage.add(pnlLuxury);

        rbCubical.addActionListener(e -> pricePerNight = 100);
        rbDeluxe.addActionListener(e -> pricePerNight = 150);
        rbLuxury.addActionListener(e -> pricePerNight = 200);

        // ===== DATE =====
        pnlDate = new JPanel(new GridLayout(2, 2));
        pnlDate.setBorder(BorderFactory.createTitledBorder("Check in / Check out"));

        lblCheckIn = new JLabel("Check-In Date : ");
        lblCheckOut = new JLabel("Check-Out Date : ");

        spCheckIn = new JSpinner(new SpinnerDateModel());
        spCheckOut = new JSpinner(new SpinnerDateModel());

        spCheckIn.setEditor(new JSpinner.DateEditor(spCheckIn, "dd/MM/yyyy"));
        spCheckOut.setEditor(new JSpinner.DateEditor(spCheckOut, "dd/MM/yyyy"));

        pnlDate.add(lblCheckIn);
        pnlDate.add(spCheckIn);
        pnlDate.add(lblCheckOut);
        pnlDate.add(spCheckOut);

        // ===== TOTAL =====
        pnlTotal = new JPanel(new BorderLayout());
        pnlTotal.setBorder(BorderFactory.createTitledBorder("Total Charges"));

        pnlTop = new JPanel();
        pnlBottom = new JPanel();

        lblDay = new JLabel("Days : ");
        txtDay = new JTextField(5);
        txtDay.setEditable(false);

        btnCalculate = new JButton("Calculate");
        lblTotal = new JLabel("RM 0");

        btnPrevious = new JButton("Previous");
        btnNext = new JButton("Next");

        pnlTop.add(lblDay);
        pnlTop.add(txtDay);
        pnlTop.add(btnCalculate);
        pnlTop.add(lblTotal);

        pnlBottom.add(btnPrevious);
        pnlBottom.add(btnNext);

        pnlTotal.add(pnlTop, BorderLayout.NORTH);
        pnlTotal.add(pnlBottom, BorderLayout.SOUTH);

        // ===== CALCULATE =====
        btnCalculate.addActionListener(e -> {
            Date checkIn = (Date) spCheckIn.getValue();
            Date checkOut = (Date) spCheckOut.getValue();

            long diff = checkOut.getTime() - checkIn.getTime();
            long days = diff / (1000 * 60 * 60 * 24);

            if (days > 0) {
                days++;
            }

            if (days <= 0 || pricePerNight == 0) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Please select valid dates and package",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            txtDay.setText(String.valueOf(days));
            long total = days * pricePerNight;
            NumberFormat formatter = NumberFormat.getNumberInstance(Locale.US); // follow US formatter rule
            formatter.setMinimumFractionDigits(2);//ensure at least 2 digits at the decimal
            formatter.setMaximumFractionDigits(2);//limit 2 number after decimal
            String formattedPayment = formatter.format(total);
            lblTotal.setText("RM " + formattedPayment);
        });

        // ===== FRAME =====
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel pnlCenter = new JPanel(new GridLayout(1, 2, 10, 10));
        pnlCenter.add(pnlPackage);
        pnlCenter.add(pnlDate);

        frame.add(pnlCenter, BorderLayout.CENTER);
        frame.add(pnlTotal, BorderLayout.SOUTH);

        frame.setVisible(true);

        // ===== PREVIOUS =====
        btnPrevious.addActionListener(e -> 
            {
            bgPackage.clearSelection();
            pricePerNight = 0;
            txtDay.setText("");
            lblTotal.setText("RM 0");

            Date today = new Date();
            spCheckIn.setValue(today);
            spCheckOut.setValue(today);

            new PetHealthForm();
            frame.dispose();
        });

        // btnNext listener
        btnNext.addActionListener(e -> {
           if (pricePerNight == 0 || txtDay.getText().isEmpty()) {
        JOptionPane.showMessageDialog(frame, "Please calculate total before proceeding", "Warning", JOptionPane.WARNING_MESSAGE);
        return;
            }

            //Generate receipt

            String packageChosen = rbCubical.isSelected() ? 
            "Cubicle" : rbDeluxe.isSelected() ? 
            "Deluxe" : rbLuxury.isSelected() ? "Luxury" : "None";


            String receipt ="===== Miu Miu Pet Hotel ====="
            +"\n"
            + "Package: " + packageChosen 
            + "\n" + "Price per night: RM " + pricePerNight 
            + "\n" + "Days: " 
            + txtDay.getText() 
            + "\n" + "Total: " 
            + lblTotal.getText() 
            + "\n" 
            + "Thank you for booking with us!";

            JOptionPane.showMessageDialog(
                    frame, 
                    receipt,
                    "Payment Receipt!\n" + lblTotal.getText(),
                    JOptionPane.INFORMATION_MESSAGE
            );

            new lastpage(); // This calls the constructor of your lastpage class
            frame.dispose(); // This closes the current HotelPackage window
        });
        }
    }

    

