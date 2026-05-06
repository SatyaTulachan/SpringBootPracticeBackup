package model;

public class MeetingRoom extends Hall {
    public MeetingRoom(String hallId, String hallName) {
        super(hallId, hallName, 30, 50.0);
    }

    @Override
    public String getHallType() { return "Meeting Room"; }
}