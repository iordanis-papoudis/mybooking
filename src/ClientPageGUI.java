import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ClientPageGUI extends JFrame {

    JPanel panel;
    JMenuBar menuBar;
    JMenu menu1;
    JMenu menu2;
    JMenu menu3;
    JSplitPane splitPane;
    JList<String> jList;
    JPanel listPanel;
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
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        panel = new JPanel();
        this.add(panel);

        menuBar = new JMenuBar();
        menu1=new JMenu("Your Reservations");
        menu2=new JMenu("Your Cancellations");
        menu3=new JMenu("Messages");

        menuBar.add(menu1);
        menuBar.add(menu2);
        menuBar.add(menu3);

        setJMenuBar(menuBar);

        JLabel nameLabel = new JLabel("Username: " +client.getUsername());
        JLabel areaLabel = new JLabel("Location: "+client.getLocation());
        JLabel ResLabel = new JLabel(" Current Reservations: " +client.getReservations().size());


        FlowLayout layout = new FlowLayout();
        layout.setHgap(1000);
        layout.setVgap(30);
        layout.setAlignment(FlowLayout.CENTER);
        nameLabel.setFont (new Font(nameLabel.getFont().getName(), Font.PLAIN, nameLabel.getFont().getSize()+20));
        areaLabel.setFont (new Font(areaLabel.getFont().getName(), Font.PLAIN, areaLabel.getFont().getSize()+10));
        ResLabel.setFont (new Font(ResLabel.getFont().getName(), Font.PLAIN, ResLabel.getFont().getSize()+10));

        panel.add(nameLabel);
        panel.add(areaLabel);
        panel.add(ResLabel);


        panel.setLayout(layout);

        searchPanel =new JPanel();
        searchResultsPanel = new JPanel();
        //searchPanel.setPreferredSize(new Dimension(600,40));
        panel.add(searchPanel);
        panel.add(searchResultsPanel);

        JButton searchButton= new JButton("Search Accommodations");
        searchPanel.add(searchButton);

        JLabel resultsLabel = new JLabel();
        searchResultsPanel.add(resultsLabel);
        searchResults = new ArrayList<>();
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchResults = createSearchAccomGUI(client, userDB, accomDB);
                if (searchResults != null) {            //addElement στο Default List Model και όλα τα υπόλοιπα να γίνονται απ' έξω (αρχικοποιήσεις, κ.τ.λ.)
                    resultsLabel.setText("Your search came up with "+searchResults.size()+" result(s).");
                    //initSplitPane();
                } else {
                    resultsLabel.setText("No results found.");
                }
            }
        });

        initSplitPane();













        this.setVisible(true);


    }

    public void initSplitPane()
    {


        DefaultListModel<String> l1 = new DefaultListModel<>();
        for (Accommodation accom : searchResults) {
            l1.addElement("Accommodation #"+accom.getId()+" by "+accom.getProvider().getUsername());
        }


        jList=new JList<>(l1);
        jList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane= new JScrollPane();
        scrollPane.setViewportView(jList);
        jList.setLayoutOrientation(JList.VERTICAL);
        listPanel = new JPanel();
        GridLayout grid = new GridLayout(9, 2, 20, 10);
        listPanel.setLayout(grid);

        splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,scrollPane,listPanel);
        splitPane.setPreferredSize(new Dimension(700,400));
        panel.setBackground(Color.getHSBColor(172, 80, 67));
        panel.add(splitPane);


        //splitPaneFlag=true;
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

    private ArrayList<Accommodation> createSearchAccomGUI(Client client, UserDatabase userDB, AccomDatabase accomDB) {
        SearchAccomGUI search = new SearchAccomGUI(this, client, userDB, accomDB);
        return search.getSearchResults();
    }

    public static void main(String[] args){
        AccomDatabase accomDB = new AccomDatabase();
        UserDatabase userDB = new UserDatabase();
        userDB.read();
        accomDB.read();
        Client client=new Client("User1","2345","Athens");
        client.register(userDB, (Admin)userDB.searchUser("admin"));
        client.userLogin(client.getUsername(), client.getPassword(), userDB);
        //provider.addAccom(true, 250.0, 10.0, false, true,200, Accommodation.AccomType.APARTMENT, accomDB);
        ClientPageGUI homePage = new ClientPageGUI(client, userDB, accomDB);
        //accomDB.displayAccoms();
    }
}
