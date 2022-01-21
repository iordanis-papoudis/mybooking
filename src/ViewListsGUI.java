import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ViewListsGUI extends JDialog {

    //Client cl;
    JPanel panel;
    JSplitPane splitPane;
    JList<String> jList;
    JPanel infoPanel;
    JPanel listPanel;
    JPanel cancelPanel;
    JButton cancelButton;

    public ViewListsGUI (JFrame c,AccomDatabase accomDB,UserDatabase userDB,User user,String title ,JLabel [] infoLabels)
    {
        super(c,title,true);

        FlowLayout layout = new FlowLayout();
        layout.setHgap(100);
        layout.setVgap(10);
        layout.setAlignment(FlowLayout.CENTER);
        setLayout(layout);
        setSize(800, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        panel=new JPanel();
        add(panel);





       /* if(user.getAuthorization().equals("Client"))
        {
            cl= (Client) user;
        }*/

        GridLayout grid;
        int size;
        DefaultListModel<String> l1 = new DefaultListModel<>();
        switch (title) {
            case "Your Reservations" -> {
                Client cl= (Client) user;
                initListElements(cl.getReservations(), l1, cl);
                grid = new GridLayout(9, 2, 20, 10);
                size = 18;
            }
            case "Your Cancellations" -> {
                Client cl= (Client) user;
                initListElements(cl.getCancellations(), l1);
                grid = new GridLayout(9, 2, 20, 10);
                size = 18;
            }
            case "Display All Accommodations" -> {
                initListElements(accomDB.getAccomDB(), l1);
                grid = new GridLayout(12, 2, 20, 10);
                size = 24;
            }
            case "Display Reserved Accommodations" -> {
                initListElements(accomDB.getReservedAccoms(), l1);
                grid = new GridLayout(12, 2, 20, 10);
                size = 24;
            }
            default -> {
                SearchAccomGUI search=new SearchAccomGUI(c,user,userDB,accomDB);
                initListElements(search.getSearchResults(),l1);
                grid = new GridLayout(12, 2, 20, 10);
                size=24;
            }
        }



        jList=new JList<>(l1);
        jList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane= new JScrollPane();
        scrollPane.setViewportView(jList);
        jList.setLayoutOrientation(JList.VERTICAL);
        listPanel = new JPanel();
        listPanel.setLayout(grid);
        listPanel.setPreferredSize(new Dimension(400,280));

        cancelPanel=new JPanel();
        cancelButton=new JButton("Cancel this Reservation");
        cancelButton.setVisible(false);
        cancelPanel.add(cancelButton,BorderLayout.CENTER);
        cancelPanel.setPreferredSize(new Dimension(200,30));


        infoPanel= new JPanel();
        infoPanel.add(listPanel);
        infoPanel.add(cancelPanel);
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

        JLabel[] labels=new JLabel[size];

        for(int i=0;i<size;i++) //int size
        {
            labels[i]=new JLabel();
        }

        for(int i=0;i<size;i++)
        {
            listPanel.add(labels[i]);
        }

        jList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                String selectedItem = jList.getSelectedValue();
                if (selectedItem != null) {
                    listPanel.setVisible(true);
                    String[] s;
                    s = selectedItem.split(" by ");
                    s[0] = s[0].replaceFirst("Accommodation #", "");
                    int accomID = Integer.parseInt(s[0]);
                    ArrayList<Accommodation> accoms = accomDB.searchAccomProvider(s[1]);
                    for (Accommodation accom : accoms) {
                        if (accom.getId() == accomID) {
                            if(size==18)
                                showInformation(accom,labels,title);
                            else
                                showInformation(accom,labels);
                            break;
                        }
                    }
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int  choice= JOptionPane.showConfirmDialog(null,"Are you sure you want to cancel this reservation?","Make Reservation",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
                if(choice==JOptionPane.YES_OPTION)
                {
                    Client cl=(Client) user;

                    String selectedItem = jList.getSelectedValue();
                    String[] s;
                    s = selectedItem.split(" by ");
                    s[0] = s[0].replaceFirst("Accommodation #", "");
                    int accomID = Integer.parseInt(s[0]);
                    ArrayList<Accommodation> accoms = accomDB.searchAccomProvider(s[1]);
                    for (Accommodation accom : accoms) {
                        if (accom.getId() == accomID) {
                            cl.cancel(accom);
                            Provider pr= (Provider) userDB.searchUser(s[1]);
                            pr.setTotalCancellations(pr.getTotalCancellations()+1);
                            l1.removeElement(selectedItem);
                            break;
                        }
                    }
                    accomDB.write();
                    userDB.write();
                    listPanel.setVisible(false);
                    cancelButton.setVisible(false);
                    infoLabels[0].setText(" Current Reservations: " +cl.getReservations().size());
                    infoLabels[1].setText(" Cancellations: " +cl.getCancellations().size());
                }
            }
        });

        setVisible(true);
    }


    public void showInformation(Accommodation accom, JLabel[] labels,String title)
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

        if(title.equals("Your Reservations"))
        {
            labels[16].setText("    Reservation Deadline: ");
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            labels[17].setText(""+dtf.format(accom.getDeadline()));
            cancelButton.setVisible(true);

        }
        else
        {
            labels[16].setText("    Max Days of Reservation: ");
            labels[17].setText(""+accom.getMaxDays());
        }

    }


    public void showInformation(Accommodation accom, JLabel[] labels)
    {
        labels[0].setText("    Accommodation: ");
        labels[1].setText(""+accom.getId());
        labels[2].setText("    Provider:");
        labels[3].setText(accom.getProvider().getUsername());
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

        labels[16].setText("    Availability: ");
        labels[18].setText("    Current Client: ");
        labels[20].setText("    Reservation Deadline: ");
        if(accom.isAvailable())
        {
            labels[17].setText("Not Reserved");
            labels[19].setText("-");
            labels[21].setText("-");
        }
        else
        {
            labels[17].setText("Unavailable");
            labels[19].setText(""+accom.getCurrentClient());
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            labels[21].setText(""+dtf.format(accom.getDeadline()));
        }
        labels[22].setText("    Max Days of Reservation: ");
        labels[23].setText(""+accom.getMaxDays());
    }

    public void initListElements(ArrayList<Accommodation> accoms,DefaultListModel<String> l1,Client client)
    {
        for (Accommodation accom : accoms) {
            if(client.checkDeadline(accom)  )
                l1.addElement("Accommodation #"+ accom.getId() +" by "+accom.getProvider().getUsername());
        }
    }

    public void initListElements(ArrayList<Accommodation> accoms,DefaultListModel<String> l1)
    {
        for (Accommodation accom : accoms) {
            l1.addElement("Accommodation #"+ accom.getId() +" by "+accom.getProvider().getUsername());
        }
    }


}
