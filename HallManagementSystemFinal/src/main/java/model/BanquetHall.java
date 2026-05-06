package model;

public class BanquetHall extends Hall {
    public BanquetHall(String hallId, String hallName) {
        super(hallId, hallName, 300, 100.0);
    }

    @Override
    public String getHallType() { return "Banquet Hall"; }
}