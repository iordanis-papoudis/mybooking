import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterGUI extends JDialog {
    public RegisterGUI(HomePageGUI  h, UserDatabase userDB, Admin admin){
        super(h, "Register", true);
        //setResizable(false);
        FlowLayout layout = new FlowLayout();
        layout.setHgap(100);
        layout.setVgap(20);
        layout.setAlignment(FlowLayout.CENTER);
        setLayout(layout);
        setSize(400, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        //pack();
        JLabel username = new JLabel("Username:");
        JLabel password = new JLabel("Password:");
        JLabel location = new JLabel("Location:");
        JTextField usernameText = new JTextField(20);
        JPasswordField passwordText = new JPasswordField(20);
        JTextField locationText = new JTextField(20);
        add(username);
        add(usernameText);
        add(password);
        add(passwordText);
        add(location);
        add(locationText);
        JRadioButton clientRB = new JRadioButton("Client", true);
        JRadioButton providerRB = new JRadioButton("Provider", false);
        ButtonGroup group = new ButtonGroup();
        group.add(clientRB);
        group.add(providerRB);
        add(clientRB);
        add(providerRB);
        JButton regSubmit = new JButton("Submit");
        regSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event){
                String psswrd = "";
                for (int i = 0; i < passwordText.getPassword().length; i++){
                    psswrd += passwordText.getPassword()[i];
                }
                if (clientRB.isSelected()) {
                    if (usernameText.getText().isBlank() || psswrd.isBlank() || locationText.getText().isBlank()) {
                        JOptionPane.showMessageDialog(null, "All the fields must be specified!", "Error!", JOptionPane.ERROR_MESSAGE);
                    } else {
                        Client cl = new Client(usernameText.getText(), psswrd, locationText.getText());
                        cl.register(userDB, admin);
                        userDB.write();
                    }
                } else {
                    if (usernameText.getText().isBlank() || psswrd.isBlank() || locationText.getText().isBlank()) {
                        JOptionPane.showMessageDialog(null, "All the fields must be specified!", "Error!", JOptionPane.ERROR_MESSAGE);
                    } else {
                        Provider pr = new Provider (usernameText.getText(), psswrd, locationText.getText());
                        pr.register(userDB, admin);
                        userDB.write();
                    }
                }
            }
        });
        add(regSubmit);
        setVisible(true);
    }
}
