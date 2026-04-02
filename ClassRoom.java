public class ClassRoom extends BuildingRoom {

    private int numberOfSeats;
    private boolean hasProjector;
    private int whiteboardCount;

 public ClassRoom(int roomId, int roomNumber, String roomName, int roomCapacity, boolean isAvailable, String maintenanceDate, int numberOfSeats, boolean hasProjector, int whiteboardCount) {

  super(roomId, roomNumber, roomName, roomCapacity, isAvailable, maintenanceDate);
   this.numberOfSeats = numberOfSeats;
   this.hasProjector = hasProjector;
   this.whiteboardCount = whiteboardCount;
    }

   @Override
    public void displayRoomInfo() {
        System.out.println("---ClassRoom Info ---");
        System.out.println(toString());
    }

    @Override
    public void scheduleMaintenance(String newDate) {
        this.maintenanceDate = newDate;
        System.out.println("ClassRoom " + roomName + " maintenance scheduled on: " + newDate);
    }

  public int getNumberOfSeats() { return numberOfSeats; }
  public boolean isHasProjector() { return hasProjector; }
  public int getWhiteboardCount() { return whiteboardCount; }

 public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats=numberOfSeats; }
 public void setHasProjector(boolean hasProjector) { this.hasProjector=hasProjector; }
  public void setWhiteboardCount(int whiteboardCount) { this.whiteboardCount=whiteboardCount; }

    @Override
    public String toString() {
        return super.toString() +" | Seats: " + numberOfSeats + " | Projector: " + hasProjector +" | Whiteboards: " + whiteboardCount;
    }
}