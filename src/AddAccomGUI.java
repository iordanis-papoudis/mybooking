import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddAccomGUI  extends JDialog{
    public AddAccomGUI(ProviderPageGUI p, Provider provider, AccomDatabase accomDB) {
        super(p, "Add New Accommodation", true);

        FlowLayout layout = new FlowLayout();
        layout.setHgap(100);
        layout.setVgap(10);
        layout.setAlignment(FlowLayout.CENTER);
        setLayout(layout);
        setSize(400, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        //pack();

        JPanel panel1 = new JPanel();
        JPanel panel2 = new JPanel();
        JPanel panel3 = new JPanel();
        JPanel panel4 = new JPanel();
        JPanel panel5 = new JPanel();
        JPanel panel6 = new JPanel();
        JPanel panel7 = new JPanel();
        JPanel panel8 = new JPanel();
        JPanel panel1t = new JPanel();
        JPanel panel2t = new JPanel();
        JPanel panel3t = new JPanel();


        panel1.setPreferredSize(new Dimension(400, 30));
        panel2.setPreferredSize(new Dimension(400, 30));
        panel3.setPreferredSize(new Dimension(400, 30));
        panel4.setPreferredSize(new Dimension(400, 30));
        panel5.setPreferredSize(new Dimension(400, 30));
        panel6.setPreferredSize(new Dimension(400, 30));
        panel7.setPreferredSize(new Dimension(400, 30));
        panel8.setPreferredSize(new Dimension(400, 30));
        panel1t.setPreferredSize(new Dimension(400, 30));
        panel2t.setPreferredSize(new Dimension(400, 30));
        panel3t.setPreferredSize(new Dimension(400, 30));

        this.add(panel1);
        this.add(panel1t);
        this.add(panel2);
        this.add(panel2t);
        this.add(panel3);
        this.add(panel3t);
        this.add(panel4);
        this.add(panel5);
        this.add(panel6);
        this.add(panel7);
        this.add(panel8);


        JLabel photosLabel = new JLabel("Uploaded Photos Available:");
        JLabel priceLabel = new JLabel("Price (in €):");
        JLabel squareMetresLabel = new JLabel("Total Square Metres:");
        JLabel parkingSpaceLabel = new JLabel("Parking Space Available:");
        JLabel wifiLabel = new JLabel("WiFi Available:");
        JLabel maxDaysLabel = new JLabel("Maximum Days Available for reservation:");

        JTextField priceTextField = new JTextField(20);
        JTextField squareMetresTextField = new JTextField(20);
        JTextField maxDaysTextField = new JTextField(20);

        JCheckBox photosCheckBox = new JCheckBox();
        JCheckBox parkingSpaceCheckBox = new JCheckBox();
        JCheckBox wifiCheckBox = new JCheckBox();

        JRadioButton hotelRadioButton = new JRadioButton("Hotel Room", false);
        JRadioButton apartmentRadioButton = new JRadioButton("Apartment", true);
        JRadioButton maisonetteRadioButton = new JRadioButton("Maisonette", false);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(hotelRadioButton);
        buttonGroup.add(apartmentRadioButton);
        buttonGroup.add(maisonetteRadioButton);
        hotelRadioButton.setActionCommand("Hotel Room");
        apartmentRadioButton.setActionCommand("Apartment");
        maisonetteRadioButton.setActionCommand("Maisonette");

        panel1.add(priceLabel, BorderLayout.CENTER);
        panel1t.add(priceTextField, BorderLayout.CENTER);
        panel2.add(squareMetresLabel, BorderLayout.CENTER);
        panel2t.add(squareMetresTextField, BorderLayout.CENTER);
        panel3.add(maxDaysLabel, BorderLayout.CENTER);
        panel3t.add(maxDaysTextField, BorderLayout.CENTER);
        panel4.add(photosLabel, BorderLayout.LINE_START);
        panel4.add(photosCheckBox, BorderLayout.LINE_END);
        panel5.add(wifiLabel, BorderLayout.LINE_START);
        panel5.add(wifiCheckBox, BorderLayout.LINE_END);
        panel6.add(parkingSpaceLabel, BorderLayout.LINE_START);
        panel6.add(parkingSpaceCheckBox, BorderLayout.LINE_END);
        panel7.add(hotelRadioButton, BorderLayout.LINE_START);
        panel7.add(apartmentRadioButton, BorderLayout.CENTER);
        panel7.add(maisonetteRadioButton, BorderLayout.LINE_END);

        JButton addAccSubmit = new JButton("Submit");
        addAccSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actEv) {
                if (priceTextField.getText().isBlank() || squareMetresTextField.getText().isBlank() || maxDaysTextField.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "All the fields must be specified!", "Error!", JOptionPane.ERROR_MESSAGE);
                } else {
                    try {
                        double aPrice = Double.parseDouble(priceTextField.getText());
                        double sqMetres = Double.parseDouble(squareMetresTextField.getText());
                        int someMaxDays = Integer.parseInt(maxDaysTextField.getText());
                        Accommodation.AccomType description;
                        switch (buttonGroup.getSelection().getActionCommand()) {
                            case "Hotel Room":
                                description = Accommodation.AccomType.HOTEL_ROOM;
                                break;
                            case "Apartment":
                                description = Accommodation.AccomType.APARTMENT;
                                break;
                            case "Maisonette":
                                description = Accommodation.AccomType.MAISONETTE;
                                break;
                            default:
                                description = Accommodation.AccomType.APARTMENT;
                        }
                        if (aPrice > 0 && sqMetres > 0 && someMaxDays > 0) {
                            provider.addAccom(photosCheckBox.isSelected(), aPrice, sqMetres, parkingSpaceCheckBox.isSelected(), wifiCheckBox.isSelected(), someMaxDays, description, accomDB);
                            JOptionPane.showMessageDialog(null, "The new accommodation has been successfully added to your accommodation list!", "Successful Addition", JOptionPane.INFORMATION_MESSAGE);
                            accomDB.write();
                            closeAddAccDial();

                        } else {
                            JOptionPane.showMessageDialog(null, "At least one of the values is not within the acceptable range!", "Error!", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException nfe) {
                        JOptionPane.showMessageDialog(null, "Text fields must contain only numbers and the decimal\n    part of the number must be separated with a dot!", "Error!", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        panel8.add(addAccSubmit, BorderLayout.CENTER);
        setVisible(true);
    }
    private void closeAddAccDial()
    {
        this.dispose();
    }
}