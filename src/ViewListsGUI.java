import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ViewListsGUI extends JDialog {

    Accommodation acc;
    JPanel panel;
    JSplitPane splitPane;
    JList<String> jList;
    JPanel infoPanel;
    JPanel listPanel;
    JPanel cancelPanel;
    JButton cancelButton;

    public ViewListsGUI (ClientPageGUI c,AccomDatabase accomDB,Client client,String title )
    {
        super(c,title,false);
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


        DefaultListModel<String> l1 = new DefaultListModel<>();
        if(title.equals("Your Reservations"))
        {
            for (Accommodation accom : client.getReservations()) {
                if(client.checkDeadline(accom))
                    l1.addElement("Accommodation #"+ accom.getId() +" by "+accom.getProvider().getUsername());
            }
        }
        else
        {
            for (Accommodation accom : client.getCancellations() ) {
                l1.addElement("Accommodation #"+ accom.getId() +" by "+accom.getProvider().getUsername());
            }
        }



        jList=new JList<>(l1);
        jList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane= new JScrollPane();
        scrollPane.setViewportView(jList);
        jList.setLayoutOrientation(JList.VERTICAL);
        listPanel = new JPanel();
        GridLayout grid = new GridLayout(9, 2, 20, 10);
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

        JLabel[] labels=new JLabel[18];

        for(int i=0;i<18;i++)
        {
            labels[i]=new JLabel();

        }

        for(int i=0;i<18;i++)
        {
            listPanel.add(labels[i]);
        }

        jList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                String selectedItem = jList.getSelectedValue();
                listPanel.setVisible(true);
                if (selectedItem != null) {
                    String[] s;
                    s = selectedItem.split(" by ");
                    s[0] = s[0].replaceFirst("Accommodation #", "");
                    int accomID = Integer.parseInt(s[0]);
                    ArrayList<Accommodation> accoms = accomDB.searchAccomProvider(s[1]);
                    for (Accommodation accom : accoms) {
                        if (accom.getId() == accomID) {
                            acc = accom;
                            showInformation(accom,labels,title);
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
                    client.cancel(acc);
                    l1.removeElement("Accommodation #"+ acc.getId()+" by " +acc.getProvider().getUsername());
                    listPanel.setVisible(false);
                    cancelButton.setVisible(false);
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

}
