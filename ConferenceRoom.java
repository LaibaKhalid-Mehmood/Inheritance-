public class ConferenceRoom extends BuildingRoom{

    private int numberOfChairs;
    private boolean hasProjector;
    private boolean bookingStatus;

    
public ConferenceRoom(int roomId, int roomNumber, String roomName,int roomCapacity, boolean isAvailable, String maintenanceDate, int numberOfChairs, boolean hasProjector, boolean bookingStatus){

    super(roomId, roomNumber, roomName, roomCapacity, isAvailable, maintenanceDate);
      this.numberOfChairs=numberOfChairs;
      this.hasProjector=hasProjector;
      this.bookingStatus=bookingStatus;
    }

    
    @Override
    public void displayRoomInfo() {
        System.out.println("--- ConferenceRoom Info ---");
        System.out.println(toString());
    }

    @Override
    public void scheduleMaintenance(String newDate){
        this.maintenanceDate = newDate;
        System.out.println("ConferenceRoom " + roomName + " maintenance scheduled on: " + newDate);
    }
   
    public int getNumberOfChairs() {return numberOfChairs; }
    public boolean isHasProjector() {return hasProjector; }
    public boolean isBookingStatus() {return bookingStatus; }

  
    public void setNumberOfChairs(int numberOfChairs){this.numberOfChairs=numberOfChairs; }
    public void setHasProjector(boolean hasProjector){this.hasProjector=hasProjector; }
    public void setBookingStatus(boolean bookingStatus){this.bookingStatus=bookingStatus; }

    @Override
    public String toString() {
        return super.toString() +  " | Chairs: " + numberOfChairs +" | Projector: " + hasProjector + " | Booked: " + bookingStatus;
    }
}