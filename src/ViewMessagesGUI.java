import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;

public class ViewMessagesGUI extends JDialog {
    public ViewMessagesGUI(JFrame frame,User user,UserDatabase userDB)
    {
        super(frame,"Your Messages",false);
        FlowLayout layout = new FlowLayout();
        layout.setHgap(100);
        layout.setVgap(10);
        layout.setAlignment(FlowLayout.CENTER);
        setLayout(layout);
        setSize(800, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel panel=new JPanel();
        add(panel);

        DefaultListModel<String> l1 = new DefaultListModel<>();
        int index;
        for (String message:user.getMessages()) {
            index= user.getMessages().indexOf(message)+1;
            l1.addElement("Message #" +index );
        }

        JList<String>jList=new JList<>(l1);
        jList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane= new JScrollPane();
        scrollPane.setViewportView(jList);
        jList.setLayoutOrientation(JList.VERTICAL);
        JLabel messageLabel=new JLabel();
        JPanel listPanel = new JPanel();
        listPanel.setPreferredSize(new Dimension(400,280));
        listPanel.add(messageLabel);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT,scrollPane,listPanel);
        splitPane.setPreferredSize(new Dimension(700,400));
        panel.setBackground(Color.getHSBColor(172, 80, 67));
        panel.add(splitPane);

        jList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                //Message #1
                String selectedItem = jList.getSelectedValue();

                if (selectedItem != null) {
                    selectedItem = selectedItem.replaceFirst("Message #", "");
                    int index = Integer.parseInt(selectedItem);
                    messageLabel.setText(user.getMessages().get(index-1));
                }
            }
        });

        setVisible(true);

    }


}
