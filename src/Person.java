import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Calendar;

public class Person {

    // ===== FIXED FIELD LENGTHS =====
    public static final int ID_LEN = 6;
    public static final int FIRST_LEN = 20;
    public static final int LAST_LEN = 20;
    public static final int TITLE_LEN = 15;

    private String firstName;
    private String lastName;
    private final String ID;
    private String title;
    private int YOB;

    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;
        setYOB(YOB);
    }

    // ===== GETTERS =====
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getID() { return ID; }
    public String getTitle() { return title; }
    public int getYOB() { return YOB; }

    // ===== SETTERS =====
    public void setYOB(int YOB) {
        if (YOB < 1940 || YOB > 2010)
            throw new IllegalArgumentException("YOB must be between 1940 and 2010");
        this.YOB = YOB;
    }

    // ===== UTILITY =====
    private static String pad(String s, int len) {
        if (s.length() > len)
            return s.substring(0, len);
        return String.format("%-" + len + "s", s);
    }

    // ===== RANDOM ACCESS FILE SUPPORT =====
    public void writeToRAF(RandomAccessFile file) throws IOException {
        file.writeChars(pad(ID, ID_LEN));
        file.writeChars(pad(firstName, FIRST_LEN));
        file.writeChars(pad(lastName, LAST_LEN));
        file.writeChars(pad(title, TITLE_LEN));
        file.writeInt(YOB);
    }

    public static Person readFromRAF(RandomAccessFile file) throws IOException {
        char[] id = new char[ID_LEN];
        for (int i = 0; i < ID_LEN; i++) id[i] = file.readChar();

        char[] first = new char[FIRST_LEN];
        for (int i = 0; i < FIRST_LEN; i++) first[i] = file.readChar();

        char[] last = new char[LAST_LEN];
        for (int i = 0; i < LAST_LEN; i++) last[i] = file.readChar();

        char[] title = new char[TITLE_LEN];
        for (int i = 0; i < TITLE_LEN; i++) title[i] = file.readChar();

        int yob = file.readInt();

        return new Person(
                new String(first).trim(),
                new String(last).trim(),
                new String(id).trim(),
                new String(title).trim(),
                yob
        );
    }

    public static int recordSize() {
        return (ID_LEN + FIRST_LEN + LAST_LEN + TITLE_LEN) * 2 + 4;
    }

    // ===== DISPLAY =====
    public String toCSV() {
        return ID + "," + firstName + "," + lastName + "," + title + "," + YOB;
    }
}
