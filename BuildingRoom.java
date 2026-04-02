public abstract class BuildingRoom {

  protected int roomId;
  protected int roomNumber;
  protected String roomName;
  protected int roomCapacity;
  protected boolean isAvailable;
  protected String maintenanceDate;

public BuildingRoom(int roomId, int roomNumber, String roomName, int roomCapacity, boolean isAvailable, String maintenanceDate) {
    this.roomId=roomId;
    this.roomNumber=roomNumber;
    this.roomName=roomName;
    this.roomCapacity=roomCapacity;
    this.isAvailable=isAvailable;
    this.maintenanceDate=maintenanceDate;
    }

 public abstract void displayRoomInfo();
 public abstract void scheduleMaintenance(String newDate);

 public void checkAvailability() {
    if (isAvailable){
      System.out.println(roomName + " is Available.");
   }
   else{
     System.out.println(roomName + " is NOT Available.");
   }
 }


public final void showRoomId(){
     System.out.println("Room ID: " + roomId);
 }

    
  public int getRoomId() { return roomId; }
  public int getRoomNumber() { return roomNumber; }
  public String getRoomName() { return roomName; }
  public int getRoomCapacity() { return roomCapacity; }
  public boolean isAvailable() { return isAvailable; }
  public String getMaintenanceDate() { return maintenanceDate; }

  public void setRoomName(String roomName) { this.roomName=roomName; }
  public void setRoomCapacity(int roomCapacity) { this.roomCapacity=roomCapacity; }
  public void setAvailable(boolean isAvailable) { this.isAvailable=isAvailable; }
  public void setMaintenanceDate(String maintenanceDate) { this.maintenanceDate=maintenanceDate; }

    @Override
    public String toString() {
        return "Room ID: " + roomId + " | Room Number: " + roomNumber + " | Name: " + roomName + " | Capacity: " + roomCapacity +" | Available: " + isAvailable + " | Maintenance Date: " + maintenanceDate;
    }
}