class Home {
    private String homeOwner;

    public Home(String homeOwner) {
        this.homeOwner = homeOwner;
    }

    class Room {
        private String roomName;
        private boolean lightOn;

        public Room(String roomName, boolean lightOn) {
            this.roomName = roomName;
            this.lightOn = lightOn;
        }

        public void showStatus() {
            System.out.println("Home of " + homeOwner + "\nRoom " + roomName + "\nLight " + (lightOn ? "ON " : "OFF "));
        }
    }
}

public class Task {
    public static void main(String[] args) {
        Home h1 = new Home("Apurbo");

        Home.Room studyRoom = h1.new Room("study room", false);
        Home.Room bedRoom = h1.new Room("Bed Room", true);

        studyRoom.showStatus();
        bedRoom.showStatus();
    }
}