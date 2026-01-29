package hospital.management.system;

public class Room {
    private int roomNo;
    private String type;
    private boolean isOccupied = false;

    public Room(int roomNo, String type, boolean isOccupied) {
        this.roomNo = roomNo;
        this.type = type;
        this.isOccupied = isOccupied;
    }
    public String RoomDetails() {
        if (!isOccupied) {
        return "Room No: "+roomNo;
        }
        else {
            return "Occupied";
        }
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isIsOccupied() {
        return isOccupied;
    }

    public void setIsOccupied(boolean isOccupied) {
        this.isOccupied = isOccupied;
    }
}
