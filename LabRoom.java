public class LabRoom extends BuildingRoom {

    private int numberOfComputers;
    private String labType;

public LabRoom(int roomId, int roomNumber, String roomName, int roomCapacity, boolean isAvailable, String maintenanceDate, int numberOfComputers, String labType) {
   super(roomId, roomNumber, roomName, roomCapacity, isAvailable, maintenanceDate);
      this.numberOfComputers=numberOfComputers;
      this.labType=labType;
    }

    
    @Override
    public void displayRoomInfo(){
        System.out.println("----LabRoom Info----");
        System.out.println(toString());
    }

    @Override
    public void scheduleMaintenance(String newDate){
        this.maintenanceDate=newDate;
        System.out.println("LabRoom " + roomName + " maintenance scheduled on: " + newDate);
    }

   
  public int getNumberOfComputers(){return numberOfComputers; }
    public String getLabType(){return labType; }

    
    public void setNumberOfComputers(int numberOfComputers){this.numberOfComputers = numberOfComputers; }
    public void setLabType(String labType){this.labType = labType; }

    
    public String toString(){
        return super.toString() +" | Computers: " + numberOfComputers + " | Lab Type: " + labType;
    }
}