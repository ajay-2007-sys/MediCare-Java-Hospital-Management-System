
import java.io.*;
import java.util.ArrayList;

public class HospitalData implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final String FILE_NAME = "medicare_data.dat";

    public ArrayList<String[]> patients = new ArrayList<>();
    public ArrayList<String[]> doctors = new ArrayList<>();
    public ArrayList<String[]> appointments = new ArrayList<>();

    public static HospitalData load() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new HospitalData();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            return (HospitalData) input.readObject();

        } catch (Exception e) {
            System.out.println("Could not load data: " + e.getMessage());
            return new HospitalData();
        }
    }

    public void save() {
        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            output.writeObject(this);

        } catch (IOException e) {
            System.out.println("Could not save data: " + e.getMessage());
        }
    }
}
