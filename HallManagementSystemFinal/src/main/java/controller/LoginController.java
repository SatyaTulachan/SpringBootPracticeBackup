package controller;

import model.*;
import util.FileUtil;
import util.FilePaths;

import java.util.List;

public class LoginController {

    public User login(String username, String password, String role) {
        List<String> lines = FileUtil.readLines(FilePaths.USERS);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length < 4) continue;

            String fileName     = parts[1].trim();
            String filePassword = parts[2].trim();
            String fileRole     = parts[3].trim();

            if (fileName.equalsIgnoreCase(username) && fileRole.equals(role)) {
                if (!filePassword.equalsIgnoreCase(password)) {
                    return null;
                }
                String id = parts[0].trim();
                switch (fileRole) {
                    case "Customer":      return new Customer(id, fileName, password);
                    case "Scheduler":     return new Scheduler(id, fileName, password);
                    case "Administrator": return new Admin(id, fileName, password);
                    case "Manager":       return new Manager(id, fileName, password);
                }
            }
        }
        return null;
    }

    public boolean usernameExists(String username) {
        List<String> lines = FileUtil.readLines(FilePaths.USERS);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 2 && parts[1].trim().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public boolean usernameExistsWithRole(String username, String role) {
        List<String> lines = FileUtil.readLines(FilePaths.USERS);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 4 &&
                    parts[1].trim().equalsIgnoreCase(username) &&
                    parts[3].trim().equals(role)) {
                return true;
            }
        }
        return false;
    }
}