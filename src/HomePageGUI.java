import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomePageGUI extends JFrame {

    JPanel panel = new JPanel();

    private void makeFrame(){
        UserDatabase userDB = new UserDatabase();
        userDB.read();
        AccomDatabase accomDB = new AccomDatabase();
        accomDB.read();
        if(userDB.searchUser("admin")!=null)
            userDB.remove(userDB.searchUser("admin"));

        Admin admin=new Admin("admin","1234",userDB);
        userDB.login(admin.getUsername(), admin.getPassword());
        setTitle("Home Page");
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        this.setSize(d.width, d.height);
        this.setLocationRelativeTo(null);
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panel.setBackground(Color.getHSBColor(172, 80, 67));
        this.add(panel);
        JLabel introLabel1 = new JLabel("Welcome to the Booking App!");
        JLabel introLabel2 = new JLabel("Here you can book an accommodation or provide one for others to stay!");
        JLabel introLabel3 = new JLabel("There are different options available depending on your needs!");
        FlowLayout layout = new FlowLayout();
        layout.setHgap(1000);
        layout.setVgap(30);
        layout.setAlignment(FlowLayout.CENTER);
        introLabel1.setFont (new Font(introLabel1.getFont().getName(), Font.PLAIN, introLabel1.getFont().getSize()+20));
        introLabel2.setFont (new Font(introLabel2.getFont().getName(), Font.PLAIN, introLabel2.getFont().getSize()+10));
        introLabel3.setFont (new Font(introLabel3.getFont().getName(), Font.PLAIN, introLabel3.getFont().getSize()+10));
        panel.setLayout(layout);
        panel.add(introLabel1);
        panel.add(introLabel2);
        panel.add(introLabel3);

        JButton regButton = new JButton("Register");
        JButton logButton = new JButton("Log In");
        regButton.setPreferredSize(new Dimension(200, 100));
        regButton.setFont(new Font(regButton.getFont().getFontName(), Font.PLAIN, regButton.getFont().getSize()+10));
        logButton.setPreferredSize(new Dimension(200, 100));
        logButton.setFont(new Font(logButton.getFont().getFontName(), Font.PLAIN, logButton.getFont().getSize()+10));
        regButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                createRegGUI(userDB, admin);
            }
        });
        logButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                createLogGUI(accomDB, userDB);
            }
        });

        panel.add(regButton);
        panel.add(logButton);
        setVisible(true);
    }

    private void createRegGUI(UserDatabase userDB, Admin admin) {
        RegisterGUI rGUI = new RegisterGUI(this, userDB, admin);
    }

    private void createLogGUI(AccomDatabase accomDB, UserDatabase userDB) {
        LogInGUI lGUI = new LogInGUI(this, accomDB, userDB);
    }


    public static void main(String[] args){
       HomePageGUI homePage = new HomePageGUI();
       homePage.makeFrame();
    }
}
