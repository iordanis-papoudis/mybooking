import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;

public class AdminPageGUI extends JFrame {

    JMenuBar menuBar;
    JMenu menu1;
    JPanel infoPanel;

    public AdminPageGUI(Admin admin, AccomDatabase accomDB, UserDatabase userDB) {
        setTitle("Administrator");
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        this.setSize(d.width, d.height);
        this.setLocationRelativeTo(null);
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        menuBar = new JMenuBar();
        menu1=new JMenu("Accommodations");
        menuBar.add(menu1);

        JMenuItem searchAcc = new JMenuItem("Search Accommodation");
        JMenuItem displayAllAcc= new JMenuItem("Display All Accommodations");
        JMenuItem displayResAccom= new JMenuItem("Display Reserved Accommodations");

        searchAcc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createViewListsGUI(admin,accomDB,userDB,"Search Accommodation");
            }
        });

        displayAllAcc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createViewListsGUI(admin,accomDB,userDB,"Display All Accommodations");
            }
        });

        displayResAccom.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createViewListsGUI(admin,accomDB,userDB,"Display Reserved Accommodations");
            }
        });

        menu1.add(searchAcc);
        menu1.add(displayAllAcc);
        menu1.add(displayResAccom);

        setJMenuBar(menuBar);

        JPanel panel = new JPanel();
        this.add(panel);
        FlowLayout layout = new FlowLayout();
        layout.setHgap(1000);
        layout.setVgap(30);
        layout.setAlignment(FlowLayout.CENTER);

        panel.setLayout(layout);

        JPanel searchPanel =new JPanel();
        //searchPanel.setPreferredSize(new Dimension(600,40));
        panel.add(searchPanel);

        JLabel searchLabel=new JLabel("Search with Username: ");
        searchPanel.add(searchLabel);
        JTextField searchBar= new JTextField(10);
        searchPanel.add(searchBar);

        JButton searchButton= new JButton("Search");
        searchPanel.add(searchButton);
        searchPanel.setBackground(Color.getHSBColor(172, 80, 67));


        DefaultListModel<String> l1 = new DefaultListModel<>();

        initSplitPane(userDB,l1);

        JList<String> jList=new JList<>(l1);
        jList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane= new JScrollPane();
        scrollPane.setViewportView(jList);
        jList.setLayoutOrientation(JList.VERTICAL);

        JPanel listPanel = new JPanel();
        GridLayout grid = new GridLayout(4, 2, 20, 10);
        listPanel.setLayout(grid);
        listPanel.setPreferredSize(new Dimension(400,280));

        JPanel messagePanel = new JPanel();
        JButton messageButton=new JButton("Send Message");
        messageButton.setVisible(false);
        messagePanel.add(messageButton,BorderLayout.CENTER);
        messagePanel.setPreferredSize(new Dimension(150,30));

        messageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { //check if answer is null (user closed dialog without writing an answer)
                String  answer= JOptionPane.showInputDialog(null,"Insert your message:","Message",JOptionPane.INFORMATION_MESSAGE);
               if(answer!=null)
               {
                   if(answer.isBlank())
                   {
                       JOptionPane.showMessageDialog(null, "The required field must be specified!", "Error!", JOptionPane.ERROR_MESSAGE);
                   }
                   else
                   {
                       User user1 = userDB.searchUser(jList.getSelectedValue());
                       admin.sendMessage(user1.getUsername(),answer,userDB);
                       userDB.write();
                       JOptionPane.showMessageDialog(null, "Message sent successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                   }
               }
            }
        });

        infoPanel= new JPanel();
        infoPanel.add(listPanel);
        infoPanel.add(messagePanel);
        FlowLayout layout1 = new FlowLayout();
        layout1.setHgap(220);
        layout1.setVgap(30);
        layout.setAlignment(FlowLayout.CENTER);
        infoPanel.setLayout(layout1);
        infoPanel.setPreferredSize(new Dimension(400,400));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,scrollPane,infoPanel);
        splitPane.setPreferredSize(new Dimension(700,400));
        splitPane.setDividerLocation(120);
        panel.add(splitPane);






        JLabel[] labels=new JLabel[8];

        for(int i=0;i<8;i++)
        {
            labels[i]=new JLabel();

        }

        for(int i=0;i<8;i++)
        {
            listPanel.add(labels[i]);
        }

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (searchBar.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "The search bar has not been filled yet!", "Error!", JOptionPane.ERROR_MESSAGE);
                } else {
                    User user1 = admin.searchUser(searchBar.getText(), userDB);
                    if ( user1!= null) {
                        jList.setSelectedValue(user1.getUsername(),true);
                        showInformation(user1,labels, userDB);
                        messageButton.setVisible(true);


                    } else {
                        JOptionPane.showMessageDialog(null, "There is no such registered user!", "Error!", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        jList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                String selectedItem = jList.getSelectedValue();
                //selectedItem.split("#");
                if (selectedItem != null) {

                    showInformation(userDB.searchUser(selectedItem), labels, userDB);
                    messageButton.setVisible(true);
                }

            }
                });

        panel.setBackground(Color.getHSBColor(172, 80, 67));
        setVisible(true);
    }

    public void showInformation(User user, JLabel[] labels, UserDatabase userDB)
    {
        labels[0].setText("    Type of user: ");
        labels[1].setText(user.getAuthorization());
        labels[2].setText("    Location: ");
        labels[3].setText(user.getLocation());
        if(user.getAuthorization().equals("Provider")) {
            Provider provider = (Provider) user;
            labels[4].setText("    Total Reservations:");
            labels[5].setText(""+provider.getTotalReservations());
            labels[6].setText("    Total Cancellations:");
            labels[7].setText(""+provider.getTotalCancellations());
        } else {
            //Client client = (Client) user;
            Client client = (Client) userDB.searchUser(user.getUsername());
            //userDB.read();
            labels[4].setText("    Current Reservations:");
            labels[5].setText(""+client.getReservations().size());
           // labels[5].setText(""+client.getNumOfReservations());
            labels[6].setText("    Total Cancellations:");
            labels[7].setText(""+client.getCancellations().size());
            //labels[7].setText(""+client.getNumOfCancellations());
        }
    }

    public void initSplitPane(UserDatabase userDB,DefaultListModel<String> l1)
    {
        for (User user : userDB.getUserDB()) {
            if (!user.getAuthorization().equals("Admin"))
                l1.addElement(user.getUsername());
        }
    }

    private void createSearchAccomGUI(Admin admin,UserDatabase userDB, AccomDatabase accomDB) {
        SearchAccomGUI search = new SearchAccomGUI(this, admin, userDB, accomDB);
    }

    private void createViewListsGUI(Admin admin, AccomDatabase accomDB,UserDatabase userDB,String title) {
        ViewListsGUI del = new ViewListsGUI(this, accomDB,userDB,admin, title,null);
    }

/*    public static void main(String[] args){
        AccomDatabase accomDB = new AccomDatabase();
        UserDatabase userDB = new UserDatabase();
        userDB.read();
        accomDB.read();
        Client cl = new Client("sada", "1314", "athens");
        User user2 = userDB.searchUser("admin");
        Admin admin1 = (Admin) user2;
        userDB.login(admin1.getUsername(), admin1.getPassword());
        cl.register(userDB, admin1);
        userDB.login("sada", "1314");
        cl.reserve(accomDB.searchAccomProvider("BOOKER").get(0), 2);
        Provider booker = (Provider) userDB.searchUser("BOOKER");
        booker.setTotalReservations(1);
        AdminPageGUI a = new AdminPageGUI(admin1, accomDB, userDB);
    }*/

}
