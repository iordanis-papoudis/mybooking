import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LogInGUI extends JDialog{
    public LogInGUI(HomePageGUI  h, UserDatabase userDB){
        super(h, "Login", true);
        //setResizable(false);
        FlowLayout layout = new FlowLayout();
        layout.setHgap(100);
        layout.setVgap(20);
        layout.setAlignment(FlowLayout.CENTER);
        setLayout(layout);
        setSize(400, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        //pack();
        JLabel username = new JLabel("Username:");
        JLabel password = new JLabel("Password:");

        JTextField usernameText = new JTextField(20);
        JPasswordField passwordText = new JPasswordField(20);
        add(username);
        add(usernameText);
        add(password);
        add(passwordText);

        JButton logSubmit = new JButton("Submit");
        logSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event){
                String psswrd = "";
                for (int i = 0; i < passwordText.getPassword().length; i++){
                    psswrd += passwordText.getPassword()[i];
                }
                if (usernameText.getText().isBlank() || psswrd.isBlank() ) {
                    JOptionPane.showMessageDialog(null, "All the fields must be specified!", "Error!", JOptionPane.ERROR_MESSAGE);
                }
                else {
                    User user=new User(usernameText.getText(),psswrd);
                    int errorCheck=user.userLogin(user.getUsername(), user.getPassword(), userDB);
                    if(errorCheck==-1)
                    {
                        JOptionPane.showMessageDialog(null, "Incorrect Password!", "Error!", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(errorCheck==-2)
                    {
                        JOptionPane.showMessageDialog(null, "Incorrect Username!", "Error!", JOptionPane.ERROR_MESSAGE);
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(null,"Successful user login!","Success",JOptionPane.INFORMATION_MESSAGE);
                        closeLogInForm();
                    }
                    userDB.write();


                }
            }
        });

        add(logSubmit);
        setVisible(true);
    }

    private void closeLogInForm()
    {
        this.dispose();
    }
}
