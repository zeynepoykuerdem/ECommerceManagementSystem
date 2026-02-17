package src;
//Notification System class enables us to control the cargo system and notifies users the location of their cargos.
import java.util.HashMap;

class CargoItem{
    private String location;
    private String itemId;

    public CargoItem(String location, String itemId) {
        this.location = location;
        this.itemId = itemId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }
}

public class NotificationSystem {

    NotificationSystem notificationSystem = null;
    private HashMap<String, String> cargolocations;

    public NotificationSystem() {
        cargolocations = new HashMap<>();
    }

    public String updateCargoLocation(String itemId, String location) {
        String value = "";
        cargolocations.put(itemId, location);
        //System.out.println(isCargoItemExists(itemId));

        sendNotifications(itemId, location);
        value = "Cargo location is updated";
        return value;

    }

    public String sendNotifications(String itemId, String location) {
        System.out.println("Cargo item : " + itemId + "" + location);
        return "Cargo item " + itemId + " " + location;
    }

    public String composite() throws InterruptedException {
        CargoItem cargo1 = new CargoItem("Istanbul", "K20190601015");
        cargo1.setLocation("Truck en route to Istanbul");
        System.out.println(cargo1.getLocation()); // Print the first location
        Thread.sleep(3000);

        cargo1.setLocation("Cargo has been delivered");
        updateCargoLocation(cargo1.getItemId(), cargo1.getLocation());
        Thread.sleep(3000);
        return "Successfully delivered";
    }


    public Boolean isCargoItemExists(String itemId) {
        boolean value = cargolocations.containsKey(itemId);
        return value;
    }

}
