import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.MouseInputAdapter;
import java.awt.*;
import java.awt.event.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ClientPageGUI extends JFrame {

    JPanel panel;
    JLabel [] infoLabels;
    JMenuBar menuBar;
    JMenu menu1;
    JMenu menu2;
    JMenu menu3;
    JSplitPane splitPane;
    JList<String> jList;
    JPanel infoPanel;
    JPanel listPanel;
    JPanel reservePanel;
    JButton reserveButton;
    JPanel searchPanel;
    ArrayList<Accommodation> searchResults;
    JPanel searchResultsPanel;

    public ClientPageGUI(Client client, UserDatabase userDB, AccomDatabase accomDB) {
        setTitle("Your Page");
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        this.setSize(d.width, d.height);
        this.setLocationRelativeTo(null);
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        this.add(panel);

        menuBar = new JMenuBar();
        menu1=new JMenu("Your Reservations");
        menu2=new JMenu("Your Cancellations");
        menu3=new JMenu("Messages");

        JMenuItem viewMes=new JMenuItem("View Your Messages");

        viewMes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createViewMessagesGUI(client,userDB);
            }
        });


        menuBar.add(menu1);
        menuBar.add(menu2);
        menuBar.add(menu3);
        JMenuItem viewRes = new JMenuItem("View Reservations");
        JMenuItem viewCan= new JMenuItem("View Cancellations");

        menu1.add(viewRes);
        menu2.add(viewCan);
        menu3.add(viewMes);


        setJMenuBar(menuBar);

        JLabel nameLabel = new JLabel("Username: " +client.getUsername());
        JLabel areaLabel = new JLabel("Location: "+client.getLocation());
        JLabel resLabel = new JLabel(" Current Reservations: " +client.getReservations().size());
        JLabel cancelLabel = new JLabel(" Cancellations: " +client.getCancellations().size());
        infoLabels=new JLabel[2];
        infoLabels[0]=resLabel;
        infoLabels[1]=cancelLabel;
        //
        viewRes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createViewListsGUI(accomDB,userDB,client,"Your Reservations");
                accomDB.write();
                accomDB.read();
                userDB.write();
                userDB.read();
            }
        });

        viewCan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createViewListsGUI(accomDB,userDB,client,"Your Cancellations");
            }
        });




        FlowLayout layout = new FlowLayout();
        layout.setHgap(1000);
        layout.setVgap(30);
        layout.setAlignment(FlowLayout.CENTER);
        nameLabel.setFont (new Font(nameLabel.getFont().getName(), Font.PLAIN, nameLabel.getFont().getSize()+20));
        areaLabel.setFont (new Font(areaLabel.getFont().getName(), Font.PLAIN, areaLabel.getFont().getSize()+10));
        resLabel.setFont (new Font(resLabel.getFont().getName(), Font.PLAIN, resLabel.getFont().getSize()+10));
        cancelLabel.setFont (new Font(cancelLabel.getFont().getName(), Font.PLAIN, cancelLabel.getFont().getSize()+10));

        panel.add(nameLabel);
        panel.add(areaLabel);
        panel.add(resLabel);
        panel.add(cancelLabel);



        panel.setLayout(layout);

        searchPanel =new JPanel();
        searchResultsPanel = new JPanel();

        searchResultsPanel.setBackground(Color.getHSBColor(172, 80, 67));
        //searchPanel.setPreferredSize(new Dimension(600,40));
        panel.add(searchPanel);
        panel.add(searchResultsPanel);

        JButton searchButton= new JButton("Search Accommodations");
        searchPanel.add(searchButton);
        searchPanel.setBackground(Color.getHSBColor(172, 80, 67));

        JLabel resultsLabel = new JLabel();
        resultsLabel.setBackground(Color.getHSBColor(172, 80, 67));
        searchResultsPanel.add(resultsLabel);
        searchResults = new ArrayList<>();

        DefaultListModel<String> l1 = new DefaultListModel<>();



        jList=new JList<>(l1);
        jList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane= new JScrollPane();
        scrollPane.setViewportView(jList);
        jList.setLayoutOrientation(JList.VERTICAL);
        listPanel = new JPanel();
        GridLayout grid = new GridLayout(9, 2, 20, 10);
        listPanel.setLayout(grid);
        listPanel.setPreferredSize(new Dimension(400,280));

        reservePanel=new JPanel();
        reserveButton=new JButton("Reserve");
        reserveButton.setVisible(false);
        reservePanel.add(reserveButton,BorderLayout.CENTER);
        reservePanel.setPreferredSize(new Dimension(100,30));


        infoPanel= new JPanel();
        infoPanel.add(listPanel);
        infoPanel.add(reservePanel);
        FlowLayout layout1 = new FlowLayout();
        layout1.setHgap(220);
        layout1.setVgap(30);
        layout.setAlignment(FlowLayout.CENTER);
        infoPanel.setLayout(layout1);
        infoPanel.setPreferredSize(new Dimension(400,400));



        splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,scrollPane,infoPanel);
        splitPane.setPreferredSize(new Dimension(700,400));
        panel.setBackground(Color.getHSBColor(172, 80, 67));
        panel.add(splitPane);

        JLabel[] labels=new JLabel[18];

        for(int i=0;i<18;i++)
        {
            labels[i]=new JLabel();

        }

        for(int i=0;i<18;i++)
        {
            listPanel.add(labels[i]);
        }

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchResults = createSearchAccomGUI(client, userDB, accomDB);
                if (searchResults != null) {
                    resultsLabel.setText("Your search came up with "+searchResults.size()+" result(s).");
                    reserveButton.setVisible(false);
                    listPanel.setVisible(false);
                    l1.removeAllElements();


                    for (Accommodation accom : searchResults) {
                        l1.addElement("Accommodation #"+accom.getId()+" by "+accom.getProvider().getUsername());
                    }


                } else {
                    resultsLabel.setText("No results found.");
                }
            }
        });


        jList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                String selectedItem= jList.getSelectedValue();
                if(selectedItem!=null)
                {
                    String [] s;
                    s= selectedItem.split(" by ");
                    s[0]=s[0].replaceFirst("Accommodation #","");
                    int accomID=Integer.parseInt(s[0]);
                    ArrayList<Accommodation> accoms= accomDB.searchAccomProvider(s[1]);
                    for(Accommodation accom: accoms)
                    {
                        if (accom.getId()==accomID)
                        {

                            showInformation(accom,labels);
                            System.out.println(accom.getProvider().getTotalReservations());
                            listPanel.setVisible(true);
                            reserveButton.setVisible(true);
                            break;
                        }
                    }
                }

            }
        });

        reserveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String  answer= JOptionPane.showInputDialog(null,"For how many days do you want to reserve this Accommodation?","Make Reservation",JOptionPane.QUESTION_MESSAGE);
                if(answer!=null)
                {
                    if(answer.isBlank())
                    {
                        JOptionPane.showMessageDialog(null, "The required field must be specified!", "Error!", JOptionPane.ERROR_MESSAGE);
                    }
                    else
                    {
                        try {
                            int days = Integer.parseInt(answer);
                            String selectedItem= jList.getSelectedValue();
                            String [] s;
                            s= selectedItem.split(" by ");
                            s[0]=s[0].replaceFirst("Accommodation #","");
                            int accomID=Integer.parseInt(s[0]);
                            ArrayList<Accommodation> accoms= accomDB.searchAccomProvider(s[1]);
                            for(Accommodation accom: accoms)
                            {
                                if (accom.getId()==accomID)
                                {
                                    if(client.reserve(accom,days))
                                    {
                                        Provider pr= (Provider) userDB.searchUser(s[1]);
                                        pr.setTotalReservations(pr.getTotalReservations()+1);
                                        JOptionPane.showMessageDialog(null, "The reservation has been completed successfully!", "Successful Reservation", JOptionPane.INFORMATION_MESSAGE);
                                        l1.removeElement(selectedItem);
                                        System.out.println(accom.getProvider().getTotalReservations());
                                        resLabel.setText(" Current Reservations: " +client.getReservations().size());
                                        accomDB.write();
                                        userDB.write();
                                        listPanel.setVisible(false);
                                        reserveButton.setVisible(false);
                                    }
                                    else
                                    {
                                        JOptionPane.showMessageDialog(null, "The value is not within the acceptable range!", "Error!", JOptionPane.ERROR_MESSAGE);
                                    }
                                    break;
                                }
                            }

                        }
                        catch (NumberFormatException nfe)
                        {
                            JOptionPane.showMessageDialog(null, "Text field must contain only numbers", "Error!", JOptionPane.ERROR_MESSAGE);
                        }
                    }

                }

            }
        });

        this.setVisible(true);
    }

    public void showInformation(Accommodation accom, JLabel[] labels)
    {
        labels[0].setText("    Accommodation: ");
        labels[1].setText(""+accom.getId());
        labels[2].setText("    Provider: ");
        labels[3].setText(""+accom.getProvider().getUsername());
        labels[4].setText("    Type: ");
        labels[5].setText(""+accom.getDescription().toString().replace('_', '-'));
        labels[6].setText("    Price: ");
        labels[7].setText(""+accom.getPrice());
        labels[8].setText("    Square Metres: ");
        labels[9].setText(""+accom.getSquareMetres());
        labels[10].setText("    Photos: ");
        if(accom.hasPhotos())
            labels[11].setText("Available");
        else
            labels[11].setText("Unavailable");

        labels[12].setText("    WiFi: ");
        if(accom.hasWifi())
            labels[13].setText("Available");
        else
            labels[13].setText("Unavailable");

        labels[14].setText("    Parking Space: ");
        if(accom.hasParkingSpace())
            labels[15].setText("Available");
        else
            labels[15].setText("Unavailable");

        labels[16].setText("    Max Days of Reservation: ");
        labels[17].setText(""+accom.getMaxDays());
    }

    private ArrayList<Accommodation> createSearchAccomGUI(Client client, UserDatabase userDB, AccomDatabase accomDB) {
        SearchAccomGUI search = new SearchAccomGUI(this, client, userDB, accomDB);
        return search.getSearchResults();
    }

    private void createViewListsGUI(AccomDatabase accomDB,UserDatabase userDB,Client client,String title){
        ViewListsGUI view=new ViewListsGUI(this,accomDB,userDB,client,title,infoLabels);
    }

    private void createViewMessagesGUI(Client client,UserDatabase userDB)
    {
        ViewMessagesGUI mes=new ViewMessagesGUI(this,client,userDB);
    }


/*    public static void main(String[] args){
        AccomDatabase accomDB = new AccomDatabase();
        UserDatabase userDB = new UserDatabase();
        userDB.read();
        accomDB.read();
        Client client=new Client("User1","2345","Athens");
        client.register(userDB, (Admin)userDB.searchUser("admin"));
        userDB.login(client.getUsername(), client.getPassword());
        //provider.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
        ClientPageGUI homePage = new ClientPageGUI(client, userDB, accomDB);
        //accomDB.displayAccoms();
    }*/
}
