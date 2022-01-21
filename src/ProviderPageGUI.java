import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.MouseInputAdapter;
import javax.swing.event.MouseInputListener;
import javax.xml.stream.Location;
import java.awt.*;
import java.awt.event.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ProviderPageGUI extends JFrame {

    JPanel panel;
    JPanel searchPanel;
    JMenuBar menuBar;
    JMenu menu1;
    JMenu menu2;
    JSplitPane splitPane;
    JList<String> jList;
    JPanel listPanel;

    public ProviderPageGUI(Provider provider, AccomDatabase accomDB,UserDatabase userDB)
    {
        setTitle("Your Page");
        Toolkit t = Toolkit.getDefaultToolkit();
        Dimension d = t.getScreenSize();
        this.setSize(d.width, d.height);
        this.setLocationRelativeTo(null);
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel=new JPanel();
        this.add(panel);

        menuBar=new JMenuBar();
        menu1=new JMenu("Accommodations");
        menu2=new JMenu("Messages");

        menuBar.add(menu1);
        menuBar.add(menu2);

        JMenuItem addAc = new JMenuItem("Add Accommodation");
        JMenuItem editAc= new JMenuItem("Edit Accommodation");
        JMenuItem deleteAc= new JMenuItem("Delete Accommodation");
        JMenuItem viewMes= new JMenuItem("View Your Messages");

        viewMes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createViewMessagesGUI(provider,userDB);
            }
        });

        menu1.add(addAc);
        menu1.add(editAc);
        menu1.add(deleteAc);
        menu2.add(viewMes);
        //menu1.add(searchAc);

        setJMenuBar(menuBar);


        JLabel nameLabel = new JLabel("Username: " +provider.getUsername());
        JLabel areaLabel = new JLabel("Location: "+provider.getLocation());
        JLabel totalResLabel = new JLabel("Total Reservations: " +provider.getTotalReservations());
        JLabel totalCanLabel = new JLabel("Total Cancellations: " +provider.getTotalCancellations());

        System.out.println(provider.getTotalReservations());


        FlowLayout layout = new FlowLayout();
        layout.setHgap(1000);
        layout.setVgap(30);
        layout.setAlignment(FlowLayout.CENTER);
        nameLabel.setFont (new Font(nameLabel.getFont().getName(), Font.PLAIN, nameLabel.getFont().getSize()+20));
        areaLabel.setFont (new Font(areaLabel.getFont().getName(), Font.PLAIN, areaLabel.getFont().getSize()+10));
        totalResLabel.setFont (new Font(totalResLabel.getFont().getName(), Font.PLAIN, totalResLabel.getFont().getSize()+10));
        totalCanLabel.setFont (new Font(totalCanLabel.getFont().getName(), Font.PLAIN, totalCanLabel.getFont().getSize()+10));

        panel.add(nameLabel);
        panel.add(areaLabel);
        panel.add(totalResLabel);
        panel.add(totalCanLabel);

        panel.setLayout(layout);

        searchPanel =new JPanel();
        //searchPanel.setPreferredSize(new Dimension(600,40));
        panel.add(searchPanel);

        JLabel searchLabel=new JLabel("Input an Accommodation ID: ");
        searchPanel.add(searchLabel);
        JTextField searchBar= new JTextField(10);
        searchPanel.add(searchBar);

        JButton searchButton= new JButton("Search");
        searchPanel.add(searchButton);
        searchPanel.setBackground(Color.getHSBColor(172, 80, 67));


        DefaultListModel<String> l1 = new DefaultListModel<>();

        initSplitPane(accomDB,provider,l1);

        jList=new JList<>(l1);
        jList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane= new JScrollPane();
        scrollPane.setViewportView(jList);
        jList.setLayoutOrientation(JList.VERTICAL);
        listPanel = new JPanel();
        GridLayout grid = new GridLayout(11, 2, 20, 10);
        listPanel.setLayout(grid);

        splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,scrollPane,listPanel);
        splitPane.setPreferredSize(new Dimension(700,400));
        panel.add(splitPane);


        addAc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createAddAccomGUI(provider,userDB, accomDB);
                l1.removeAllElements();
                initSplitPane(accomDB,provider,l1);
            }
        });

        editAc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createEditAccomGUI(provider,accomDB);
                l1.removeAllElements();
                initSplitPane(accomDB,provider,l1);
            }
        });

        deleteAc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createDeleteAccomGUI(provider,accomDB);
                l1.removeAllElements();
                initSplitPane(accomDB,provider,l1);
            }
        });

        JLabel[] labels=new JLabel[22];

        for(int i=0;i<22;i++)
        {
            labels[i]=new JLabel();

        }

        for(int i=0;i<22;i++)
        {
            listPanel.add(labels[i]);
        }



        jList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                String selectedItem= jList.getSelectedValue();
                //selectedItem.split("#");
                if(selectedItem!=null)
                {
                    String id=selectedItem.replaceFirst("Accommodation #","");
                    int accomID=Integer.parseInt(id);
                    Accommodation accom=provider.searchAccom(accomID,accomDB);
                    showInformation(accom,labels);

                }

            }
        });


        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (searchBar.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "The search bar has not been filled yet!", "Error!", JOptionPane.ERROR_MESSAGE);
                } else {
                    try {
                        int anId = Integer.parseInt(searchBar.getText());

                        if (anId >= 0 && anId <= provider.getAccomCounter() ) {
                            Accommodation accom= provider.searchAccom(anId, accomDB);
                            if (accom!=null) {
                                jList.setSelectedValue("Accommodation #" + anId,true);
                                showInformation(accom,labels);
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

        panel.setBackground(Color.getHSBColor(172, 80, 67));
        this.setVisible(true);
    }

    private void createAddAccomGUI(Provider provider, UserDatabase userDB, AccomDatabase accomDB) {
        AddAccomGUI ad = new AddAccomGUI(this, provider, userDB, accomDB);
    }

    private void createEditAccomGUI(Provider provider, AccomDatabase accomDB) {
        EditAccomGUI ed = new EditAccomGUI(this, provider, accomDB);
    }

    private void createDeleteAccomGUI(Provider provider, AccomDatabase accomDB) {
        DeleteAccomGUI del = new DeleteAccomGUI(this, provider, accomDB);
    }

    private void createViewMessagesGUI(Provider provider,UserDatabase userDB)
    {
        ViewMessagesGUI mes=new ViewMessagesGUI(this,provider,userDB);
    }


    public void initSplitPane(AccomDatabase accomDB,Provider provider,DefaultListModel<String> l1)
    {
        for (Accommodation accom : accomDB.searchAccomProvider(provider.getUsername())) {
            l1.addElement("Accommodation #"+ accom.getId());
        }
    }

    public void showInformation(Accommodation accom, JLabel[] labels)
    {
        labels[0].setText("    Accommodation: ");
        labels[1].setText(""+accom.getId());
        labels[2].setText("    Type: ");
        labels[3].setText(""+accom.getDescription().toString().replace('_', '-'));
        labels[4].setText("    Price: ");
        labels[5].setText(""+accom.getPrice());
        labels[6].setText("    Square Metres: ");
        labels[7].setText(""+accom.getSquareMetres());
        labels[8].setText("    Photos: ");
        if(accom.hasPhotos())
            labels[9].setText("Available");
        else
            labels[9].setText("Unavailable");

        labels[10].setText("    WiFi: ");
        if(accom.hasWifi())
            labels[11].setText("Available");
        else
            labels[11].setText("Unavailable");

        labels[12].setText("    Parking Space: ");
        if(accom.hasParkingSpace())
            labels[13].setText("Available");
        else
            labels[13].setText("Unavailable");

        labels[14].setText("    Availability: ");
        labels[16].setText("    Current Client: ");
        labels[18].setText("    Reservation Deadline: ");
        if(accom.isAvailable())
        {
            labels[15].setText("Not Reserved");
            labels[17].setText("-");
            labels[19].setText("-");
        }
        else
        {
            labels[15].setText("Unavailable");
            labels[17].setText(""+accom.getCurrentClient());
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            labels[19].setText(""+dtf.format(accom.getDeadline()));
        }
        labels[20].setText("    Max Days of Reservation: ");
        labels[21].setText(""+accom.getMaxDays());
    }



/*    public static void main(String[] args){
        AccomDatabase accomDB = new AccomDatabase();
        UserDatabase userDB = new UserDatabase();
        userDB.read();
        accomDB.read();
        Provider provider= (Provider) userDB.searchUser("BOOKER");
        Admin admin=(Admin)userDB.searchUser("admin");
        provider.register(userDB, admin);
        userDB.login(provider.getUsername(), provider.getPassword());
        userDB.login(admin.getUsername(), admin.getPassword());
        for(int i=0;i<19;i++)
        {
            admin.sendMessage("BOOKER","hi",userDB);
        }
        //provider.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
        ProviderPageGUI homePage = new ProviderPageGUI(provider,accomDB,userDB);
        accomDB.displayAccoms();
    }*/
}
