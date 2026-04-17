import javax.swing.*;
import java.awt.*;

public class GUI extends JFrame {
    SortedList list = new SortedList();

    private JTextField stringEntry = new JTextField(),
            searchEntry = new JTextField();

    private JButton addButton = new JButton(),
            searchButton = new JButton();

    private JTextArea listView = new JTextArea(),
            searchList = new JTextArea();

    private JScrollPane scrollPane = new JScrollPane();

    private JPanel centerPanel = new JPanel(),
            textPanel = new JPanel(),
            buttonPanel = new JPanel(),
            comboPanel = new JPanel();

    public GUI(){
        super("SortedList");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        SetupTextPanel();
        SetupSearchPanel();
        add(comboPanel, BorderLayout.NORTH);

        SetupCenterPanel();
        setVisible(true);
    }
    private void SetupCenterPanel(){
        listView.setEditable(false);
        searchList.setEditable(false);
        scrollPane = new JScrollPane(listView);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setPreferredSize(new Dimension(300, 400));
        searchList.setPreferredSize(new Dimension(300, 400));
        centerPanel.add(scrollPane);
        centerPanel.add(searchList);

        scrollPane.setBorder(BorderFactory.createTitledBorder("Word List"));
        searchList.setBorder(BorderFactory.createTitledBorder("Search Results"));

        add(centerPanel, BorderLayout.CENTER);
    }

    private void SetupTextPanel(){
        textPanel.setLayout(new FlowLayout());
        textPanel.add(stringEntry);
        textPanel.add(addButton);
        addButton.setText("Add");
        addButton.addActionListener(e -> {
            if(stringEntry.getText().isEmpty())return;
            else{
                list.Add(stringEntry.getText());
                stringEntry.setText("");
                listView.setText(list.toString());
            }
        });
        stringEntry.setPreferredSize(new Dimension(200, 40));
        stringEntry.setBorder(BorderFactory.createTitledBorder("Add Word"));
        comboPanel.add(textPanel);
    }

    private void SetupSearchPanel(){
        buttonPanel.add(searchEntry);
        buttonPanel.add(searchButton);
        searchEntry.setPreferredSize(new Dimension(200, 40));
        searchEntry.setBorder(BorderFactory.createTitledBorder("Search Word"));
        searchButton.setText("Search");
        searchButton.addActionListener(e -> {
            String searchString = searchEntry.getText();
            searchList.setText(list.StringSearch(searchString));
        });
        comboPanel.add(buttonPanel);
    }

}
