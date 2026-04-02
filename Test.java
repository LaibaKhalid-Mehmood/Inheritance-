public class Test {
    public static void main(String[] args) {

        ClassRoom classroom = new ClassRoom(1, 101, "C-18", 50, true, "2026-05-01", 50, true, 2);
        LabRoom labroom = new LabRoom(2, 202, "CS-Lab", 30, true, "2026-05-10", 30, "Computer Lab");
        ConferenceRoom conferenceroom = new ConferenceRoom(3, 303, "Conf-Hall", 20, false, "2026-05-15", 20, true, false);

        BuildingRoom[] buildingList = { classroom, labroom, conferenceroom };

System.out.println("----BEFORE MODIFICATION ----");
        for (BuildingRoom room : buildingList) {
            room.displayRoomInfo();       
            room.checkAvailability();     
            room.showRoomId();            
            System.out.println();
        }

 System.out.println("----LOOP 1: Update Child Properties----");
        for(BuildingRoom room : buildingList){
            if(room instanceof ClassRoom){
                ((ClassRoom) room).setNumberOfSeats(60);
                System.out.println("ClassRoom seats updated to 60.");
            }else if (room instanceof LabRoom){
                ((LabRoom) room).setNumberOfComputers(40);
                System.out.println("LabRoom computers updated to 40.");
            }else if (room instanceof ConferenceRoom){
                ((ConferenceRoom) room).setNumberOfChairs(25);
                System.out.println("ConferenceRoom chairs updated to 25.");
            }
        }

System.out.println();
System.out.println("----LOOP 2: Conditional Update----");
        for (BuildingRoom room : buildingList) {
            if (room instanceof ClassRoom) {
                ClassRoom cr = (ClassRoom) room;
                if (!cr.isHasProjector()) {
                    cr.setHasProjector(true);
                    System.out.println("Projector added to ClassRoom: " + cr.getRoomName());
                } else {
                    System.out.println("ClassRoom already has projector.");
                }
            } else if (room instanceof ConferenceRoom) {
                ConferenceRoom conf = (ConferenceRoom) room;
                if (!conf.isBookingStatus()) {
                    conf.setBookingStatus(true);
                    System.out.println("ConferenceRoom " + conf.getRoomName() + " is now Booked.");
                }
            } else if (room instanceof LabRoom) {
                LabRoom lr = (LabRoom) room;
                if (lr.getNumberOfComputers() < 35) {
                    lr.setNumberOfComputers(50);
                    System.out.println("LabRoom computers updated to 50 (was below 35).");
                }
            }
        }

System.out.println();
 System.out.println("----AFTER MODIFICATION----");
    for (BuildingRoom room : buildingList) {
           room.displayRoomInfo();
           room.checkAvailability();
           System.out.println();
        }

 System.out.println("----DOWNCASTING DEMO ----");
     BuildingRoom ref=new LabRoom(4, 404, "Bio-Lab", 25, true, "2026-06-01", 20, "Biology Lab");
       if (ref instanceof LabRoom) {
           LabRoom lr=(LabRoom) ref;
            lr.scheduleMaintenance("2026-07-01");
        }
    }
}