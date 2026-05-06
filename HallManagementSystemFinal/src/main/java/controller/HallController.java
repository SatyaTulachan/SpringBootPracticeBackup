package controller;

import model.*;
import util.FileUtil;
import util.FilePaths;

import java.util.ArrayList;
import java.util.List;

public class HallController {

    public List<Hall> getAllHalls() {
        List<Hall> halls = new ArrayList<>();
        List<String> lines = FileUtil.readLines(FilePaths.HALLS);

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length < 6) continue;

            String hallId   = parts[0].trim();
            String hallName = parts[1].trim();
            String hallType = parts[2].trim();
            String status   = parts[5].trim();
            status = Character.toUpperCase(status.charAt(0)) + status.substring(1).toLowerCase();
            String start    = parts.length > 6 ? parts[6].trim() : "";
            String end      = parts.length > 7 ? parts[7].trim() : "";
            String remarks  = parts.length > 8 ? parts[8].trim() : "";

            Hall hall = null;
            switch (hallType) {
                case "Auditorium":   hall = new Auditorium(hallId, hallName);  break;
                case "Banquet Hall": hall = new BanquetHall(hallId, hallName); break;
                case "Meeting Room": hall = new MeetingRoom(hallId, hallName); break;
            }

            if (hall != null) {
                hall.setStatus(status);
                hall.setStartDateTime(start);
                hall.setEndDateTime(end);
                hall.setRemarks(remarks);
                halls.add(hall);
            }
        }
        return halls;
    }

    public void addHall(Hall hall) {
        FileUtil.appendLine(FilePaths.HALLS, hall.toFileString());
    }

    public void deleteHall(String hallId) {
        List<String> lines = FileUtil.readLines(FilePaths.HALLS);
        List<String> updated = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (!parts[0].trim().equals(hallId)) {
                updated.add(line);
            }
        }
        FileUtil.writeLines(FilePaths.HALLS, updated);
    }

    public void updateHall(Hall hall) {
        List<String> lines = FileUtil.readLines(FilePaths.HALLS);
        List<String> updated = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts[0].trim().equals(hall.getHallId())) {
                updated.add(hall.toFileString());
            } else {
                updated.add(line);
            }
        }
        FileUtil.writeLines(FilePaths.HALLS, updated);
    }

    public String generateNextHallId() {
        return FileUtil.generateNextId(FilePaths.HALLS, "H");
    }
}