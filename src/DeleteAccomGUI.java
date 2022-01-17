import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeleteAccomGUI extends JDialog {

    public DeleteAccomGUI(ProviderPageGUI p, Provider provider, AccomDatabase accomDB) {
        super(p, "Delete one of your Accommodations", true);

        FlowLayout layout = new FlowLayout();
        layout.setHgap(100);
        layout.setVgap(10);
        layout.setAlignment(FlowLayout.CENTER);
        setLayout(layout);
        setSize(400, 150);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        //pack();

        JPanel panel0 = new JPanel();
        JPanel panel1 = new JPanel();



        panel0.setPreferredSize(new Dimension(400, 30));
        panel1.setPreferredSize(new Dimension(400, 30));


        this.add(panel0);
        this.add(panel1);



        JLabel idLabel = new JLabel("Accommodation ID: ");


        JTextField idTextField = new JTextField(20);


        panel0.add(idLabel, BorderLayout.LINE_START);
        panel0.add(idTextField, BorderLayout.LINE_END);


        JButton deleteAccSubmit = new JButton("Submit");
        deleteAccSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actEv) {
                if (idTextField.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "The required field must be specified!", "Error!", JOptionPane.ERROR_MESSAGE);
                } else {
                    try {
                        int anId = Integer.parseInt(idTextField.getText());

                        if (anId >= 0 && anId <= provider.getAccomCounter() ) {
                            if (provider.searchAccom(anId, accomDB)!=null) {
                                int choice = JOptionPane.showConfirmDialog(null,"Are you sure you want to delete this accommodation?","Confirmation",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
                                if(choice==JOptionPane.YES_OPTION)
                                {
                                    if(provider.deleteAccom(anId,accomDB))
                                    {
                                        JOptionPane.showMessageDialog(null, "Your accommodation has been successfully deleted!", "Successful Delete", JOptionPane.INFORMATION_MESSAGE);
                                        accomDB.write();
                                        closeDeleteAccDial();
                                    }
                                    else {
                                        JOptionPane.showMessageDialog(null, "This accommodation is currently reserved!", "Error!", JOptionPane.ERROR_MESSAGE);
                                    }
                                }

                            } else {
                                JOptionPane.showMessageDialog(null, "You have no such accommodation!", "Error!", JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "The value is not within the acceptable range!", "Error!", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException nfe) {
                        JOptionPane.showMessageDialog(null, "Text field must contain only numbers", "Error!", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        panel1.add(deleteAccSubmit, BorderLayout.CENTER);
        setVisible(true);
}

    private void closeDeleteAccDial()
    {
        this.dispose();
    }
}
