import javax.swing.*;
import java.awt.*;
import java.io.RandomAccessFile;

public class RandPersonMaker extends JFrame {

    private JTextField idField, firstField, lastField, titleField, yobField, countField;

    public RandPersonMaker() {
        setTitle("Random Person Maker");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2));

        add(new JLabel("ID (6 chars):"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("First Name:"));
        firstField = new JTextField();
        add(firstField);

        add(new JLabel("Last Name:"));
        lastField = new JTextField();
        add(lastField);

        add(new JLabel("Title:"));
        titleField = new JTextField();
        add(titleField);

        add(new JLabel("Year of Birth:"));
        yobField = new JTextField();
        add(yobField);

        add(new JLabel("Record Count:"));
        countField = new JTextField("0");
        countField.setEditable(false);
        add(countField);

        JButton addBtn = new JButton("Add");
        JButton quitBtn = new JButton("Quit");

        add(addBtn);
        add(quitBtn);

        addBtn.addActionListener(e -> addRecord());
        quitBtn.addActionListener(e -> System.exit(0));

        updateCount();
    }

    private void addRecord() {
        try (RandomAccessFile file = new RandomAccessFile("people.dat", "rw")) {
            file.seek(file.length());

            Person p = new Person(
                    firstField.getText(),
                    lastField.getText(),
                    idField.getText(),
                    titleField.getText(),
                    Integer.parseInt(yobField.getText())
            );

            p.writeToRAF(file);
            updateCount();
            clearFields();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateCount() {
        try (RandomAccessFile file = new RandomAccessFile("people.dat", "r")) {
            int count = (int) (file.length() / Person.recordSize());
            countField.setText(String.valueOf(count));
        } catch (Exception e) {
            countField.setText("0");
        }
    }

    private void clearFields() {
        idField.setText("");
        firstField.setText("");
        lastField.setText("");
        titleField.setText("");
        yobField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RandPersonMaker().setVisible(true));
    }
}
