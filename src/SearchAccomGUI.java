import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.HashSet;

public class SearchAccomGUI extends JDialog {
    ArrayList<Accommodation> searchResults;

    public ArrayList<Accommodation> getSearchResults() {
        return searchResults;
    }

    public SearchAccomGUI(ClientPageGUI c, Client client, UserDatabase userDB, AccomDatabase accomDB) {
        super(c, "Search Accommodations", true);
        FlowLayout layout = new FlowLayout();
        layout.setHgap(100);
        layout.setVgap(10);
        layout.setAlignment(FlowLayout.CENTER);
        setLayout(layout);
        setSize(400, 600);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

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
        JPanel panel9 = new JPanel();
        JPanel panel9c = new JPanel();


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
        panel9.setPreferredSize(new Dimension(400, 30));
        panel9c.setPreferredSize(new Dimension(400, 30));



        this.add(panel1);
        this.add(panel1t);
        this.add(panel2);
        this.add(panel2t);
        this.add(panel3);
        this.add(panel3t);
        this.add(panel9);
        this.add(panel9c);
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
        JLabel areaLabel = new JLabel("Location of Accommodation:");

        JTextField priceTextField = new JTextField(20);
        JTextField squareMetresTextField = new JTextField(20);
        JTextField maxDaysTextField = new JTextField(20);

        HashSet<String> locations = new HashSet<>();
        locations.add("");
        for (User user : userDB.getUserDB()) {
            if (user.getAuthorization().equals("Provider")) {
                locations.add(user.getLocation());
            }
        }

        String[] locationsArray = new String[locations.size()];
        locationsArray = locations.toArray(locationsArray);
        JComboBox<String> areaComboBox = new JComboBox<String>(locationsArray);

        JCheckBox photosCheckBox = new JCheckBox();
        JCheckBox parkingSpaceCheckBox = new JCheckBox();
        JCheckBox wifiCheckBox = new JCheckBox();

        JRadioButton hotelRadioButton = new JRadioButton("Hotel Room", false);
        JRadioButton apartmentRadioButton = new JRadioButton("Apartment", false);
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
        panel9.add(areaLabel, BorderLayout.CENTER);
        panel9c.add(areaComboBox, BorderLayout.CENTER);
        panel4.add(photosLabel, BorderLayout.LINE_START);
        panel4.add(photosCheckBox, BorderLayout.LINE_END);
        panel5.add(wifiLabel, BorderLayout.LINE_START);
        panel5.add(wifiCheckBox, BorderLayout.LINE_END);
        panel6.add(parkingSpaceLabel, BorderLayout.LINE_START);
        panel6.add(parkingSpaceCheckBox, BorderLayout.LINE_END);
        panel7.add(hotelRadioButton, BorderLayout.LINE_START);
        panel7.add(apartmentRadioButton, BorderLayout.CENTER);
        panel7.add(maisonetteRadioButton, BorderLayout.LINE_END);

        JButton searchAccSubmit = new JButton("Submit");
        searchAccSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actEv) {
                double aPrice=-1;
                double sqM=-1;
                int someMaxDays=-1;
                if(priceTextField.getText().isBlank()) {
                    aPrice = 0;
                }
                if (squareMetresTextField.getText().isBlank()) {
                    sqM = 0;
                }
                if (maxDaysTextField.getText().isBlank()) {
                    someMaxDays = 0;
                }
                try {
                    if(aPrice==-1){
                        aPrice = Double.parseDouble(priceTextField.getText());
                    }
                    if (sqM==-1) {
                        sqM = Double.parseDouble(squareMetresTextField.getText());
                    }
                    if (someMaxDays==-1) {
                        someMaxDays = Integer.parseInt(maxDaysTextField.getText());
                    }
                    Accommodation.AccomType description;
                    if(hotelRadioButton.isSelected() || apartmentRadioButton.isSelected() || maisonetteRadioButton.isSelected()) {
                        switch (buttonGroup.getSelection().getActionCommand()) {
                            case "Hotel Room":
                                description = Accommodation.AccomType.HOTEL_ROOM;
                                break;
                            case "Maisonette":
                                description = Accommodation.AccomType.MAISONETTE;
                                break;
                            default:
                                description = Accommodation.AccomType.APARTMENT;
                        }
                    } else  {
                        description = null;
                    }

                    searchResults = client.searchAccom(photosCheckBox.isSelected(), aPrice, sqM, parkingSpaceCheckBox.isSelected(), wifiCheckBox.isSelected(), areaComboBox.getSelectedItem()+"", someMaxDays, description, accomDB);
                    closeSearchAccDial();
                }catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(null, "Text fields must contain only numbers and the decimal\n    part of the number must be separated with a dot!", "Error!", JOptionPane.ERROR_MESSAGE);
                }

            }
        });
        panel8.add(searchAccSubmit, BorderLayout.CENTER);
        setVisible(true);

    }
    private void closeSearchAccDial()
    {
        this.dispose();
    }
}
