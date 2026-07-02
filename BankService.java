package service;

import model.User;
import java.io.*;
import java.util.*;

public class BankService {

    private final String DATA_FOLDER = "data";
    private final String USER_FILE = DATA_FOLDER + "/users.txt";
    private final String LOAN_FILE = DATA_FOLDER + "/loans.txt";
    private final String CREDIT_FILE = DATA_FOLDER + "/creditcards.txt";

    public BankService() {
        createFilesIfNotExist();
    }

    // ✅ Ensure files exist
    private void createFilesIfNotExist() {
        try {
            File folder = new File(DATA_FOLDER);
            if (!folder.exists()) folder.mkdir();

            new File(USER_FILE).createNewFile();
            new File(LOAN_FILE).createNewFile();
            new File(CREDIT_FILE).createNewFile();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ✅ LOGIN FIXED
    public User login(String username, String password) {

        username = username.trim();
        password = password.trim();

        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");

                if (data.length != 4) continue;

                String fileUsername = data[0].trim();
                String filePassword = data[1].trim();

                if (fileUsername.equals(username) &&
                        filePassword.equals(password)) {

                    return new User(
                            fileUsername,
                            filePassword,
                            data[2],
                            Double.parseDouble(data[3])
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // ✅ REGISTER FIXED
    public boolean register(User user) {

        if (usernameExists(user.getUsername())) {
            return false;
        }

        try (FileWriter fw = new FileWriter(USER_FILE, true)) {
            fw.write(user.toString() + "\n");
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // ✅ Check duplicate
    private boolean usernameExists(String username) {

        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) {

            String line;
            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");
                if (data[0].trim().equals(username.trim())) {
                    return true;
                }
            }

        } catch (Exception e) { }

        return false;
    }

    // ✅ UPDATE USER
    public void updateUser(User updatedUser) {

        List<String> users = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");

                if (data[0].trim().equals(updatedUser.getUsername())) {
                    users.add(updatedUser.toString());
                } else {
                    users.add(line);
                }
            }

        } catch (Exception e) { }

        try (PrintWriter pw = new PrintWriter(USER_FILE)) {
            for (String user : users)
                pw.println(user);
        } catch (Exception e) { }
    }

    public void applyLoan(String username, double amount) {
        try (FileWriter fw = new FileWriter(LOAN_FILE, true)) {
            fw.write(username + "," + amount + ",Pending\n");
        } catch (Exception e) { }
    }

    public void applyCreditCard(String username, String type) {
        try (FileWriter fw = new FileWriter(CREDIT_FILE, true)) {
            fw.write(username + "," + type + ",Pending\n");
        } catch (Exception e) { }
    }
}