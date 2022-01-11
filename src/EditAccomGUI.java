import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditAccomGUI extends JDialog {
    public EditAccomGUI(ProviderPageGUI p, Provider provider, AccomDatabase accomDB) {
        super(p, "Edit your Accommodation", true);

        FlowLayout layout = new FlowLayout();
        layout.setHgap(100);
        layout.setVgap(10);
        layout.setAlignment(FlowLayout.CENTER);
        setLayout(layout);
        setSize(400, 550);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        //pack();

        JPanel panel0 = new JPanel();
        JPanel panel1 = new JPanel();
        JPanel panel2 = new JPanel();
        JPanel panel3 = new JPanel();
        JPanel panel4 = new JPanel();
        JPanel panel5 = new JPanel();
        JPanel panel6 = new JPanel();
        JPanel panel7 = new JPanel();
        JPanel panel0t = new JPanel();
        JPanel panel1t = new JPanel();
        JPanel panel2t = new JPanel();
        JPanel panel3t = new JPanel();

        panel0.setPreferredSize(new Dimension(400, 30));
        panel1.setPreferredSize(new Dimension(400, 30));
        panel2.setPreferredSize(new Dimension(400, 30));
        panel3.setPreferredSize(new Dimension(400, 30));
        panel4.setPreferredSize(new Dimension(400, 30));
        panel5.setPreferredSize(new Dimension(400, 30));
        panel6.setPreferredSize(new Dimension(400, 30));
        panel7.setPreferredSize(new Dimension(400, 30));
        panel0t.setPreferredSize(new Dimension(400, 30));
        panel1t.setPreferredSize(new Dimension(400, 30));
        panel2t.setPreferredSize(new Dimension(400, 30));
        panel3t.setPreferredSize(new Dimension(400, 30));

        this.add(panel0);
        this.add(panel0t);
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


        JLabel idLabel = new JLabel("Accommodation ID: ");
        JLabel photosLabel = new JLabel("Uploaded Photos Available:");
        JLabel priceLabel = new JLabel("Price (in €):");
        JLabel squareMetresLabel = new JLabel("Total Square Metres:");
        JLabel parkingSpaceLabel = new JLabel("Parking Space Available:");
        JLabel wifiLabel = new JLabel("WiFi Available:");
        JLabel maxDaysLabel = new JLabel("Maximum Days Available for reservation:");

        JTextField idTextField = new JTextField(20);
        JTextField priceTextField = new JTextField(20);
        JTextField squareMetresTextField = new JTextField(20);
        JTextField maxDaysTextField = new JTextField(20);

        JCheckBox photosCheckBox = new JCheckBox();
        JCheckBox parkingSpaceCheckBox = new JCheckBox();
        JCheckBox wifiCheckBox = new JCheckBox();

        panel0.add(idLabel, BorderLayout.CENTER);
        panel0t.add(idTextField, BorderLayout.CENTER);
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

        JButton editAccSubmit = new JButton("Submit");
        editAccSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actEv) {
                if (idTextField.getText().isBlank() || priceTextField.getText().isBlank() || squareMetresTextField.getText().isBlank() || maxDaysTextField.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "All the fields must be specified!", "Error!", JOptionPane.ERROR_MESSAGE);
                } else {  //int id, boolean photos, double price, double squareMetres, boolean parkingSpace, boolean wifi,int maxDays
                    try {
                        int anId = Integer.parseInt(idTextField.getText());
                        double aPrice = Double.parseDouble(priceTextField.getText());
                        double sqMetres = Double.parseDouble(squareMetresTextField.getText());
                        int someMaxDays = Integer.parseInt(maxDaysTextField.getText());
                        if (anId > 0 && anId < provider.getAccomCounter() && aPrice > 0 && sqMetres > 0 && someMaxDays > 0) {
                            if (provider.editAccom(anId, photosCheckBox.isSelected(), aPrice, sqMetres, parkingSpaceCheckBox.isSelected(), wifiCheckBox.isSelected(), someMaxDays, accomDB)) {
                                JOptionPane.showMessageDialog(null, "Your accommodation has been successfully edited!", "Successful Edit", JOptionPane.INFORMATION_MESSAGE);
                                accomDB.write();
                                closeEditAccDial();
                            } else {
                                JOptionPane.showMessageDialog(null, "You have no such accommodation!", "Error!", JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "At least one of the values is not within the acceptable range!", "Error!", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException nfe) {
                        JOptionPane.showMessageDialog(null, "Text fields must contain only numbers and the decimal\n    part of the number must be separated with a dot!", "Error!", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        panel7.add(editAccSubmit, BorderLayout.CENTER);
        setVisible(true);
    }
    private void closeEditAccDial()
    {
        this.dispose();
    }
}
