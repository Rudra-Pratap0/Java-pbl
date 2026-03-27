import java.io.*;

class DataManager {

    String fileName = "complaints.txt";

    // save complaint
    public void saveComplaint(Complaint c) {
        try {
            FileWriter fw = new FileWriter(fileName, true);
            fw.write(c.getId() + "," + c.getDescription() + "," + c.getStatus() + "," + c.getUsername() + "\n");
            fw.close();
        } catch(Exception e) {
            System.out.println("Error saving file");
        }
    }

    // read all complaints
    public void readComplaints() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch(Exception e) {
            System.out.println("Error reading file");
        }
    }
}
