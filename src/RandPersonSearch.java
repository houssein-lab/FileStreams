import javax.swing.*;
import java.awt.*;
import java.io.RandomAccessFile;

public class RandPersonSearch extends JFrame {

    private JTextField searchField;
    private JTextArea outputArea;

    public RandPersonSearch() {
        setTitle("Search People");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Search Last Name:"));
        searchField = new JTextField(15);
        JButton searchBtn = new JButton("Search");
        top.add(searchField);
        top.add(searchBtn);

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        searchBtn.addActionListener(e -> search());
    }

    private void search() {
        outputArea.setText("");
        String key = searchField.getText().toLowerCase();

        try (RandomAccessFile file = new RandomAccessFile("people.dat", "r")) {
            while (file.getFilePointer() < file.length()) {
                Person p = Person.readFromRAF(file);
                if (p.getLastName().toLowerCase().contains(key)) {
                    outputArea.append(p.toCSV() + "\n");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error reading file");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RandPersonSearch().setVisible(true));
    }
}
