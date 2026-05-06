package model;

public class Auditorium extends Hall {
    public Auditorium(String hallId, String hallName) {
        super(hallId, hallName, 1000, 300.0);
    }

    @Override
    public String getHallType() { return "Auditorium"; }
}