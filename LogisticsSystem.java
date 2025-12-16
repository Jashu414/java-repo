import java.util.HashMap;
import java.util.Map;

public class LogisticsSystem {
    /* ---------------- Shipment Class ---------------- */
    static class Shipment {
        private String shipmentId;
        private String status;
        private String location;

        public Shipment(String shipmentId, String location) {
            this.shipmentId = shipmentId;
            this.location = location;
            this.status = "In Transit";
        }

        public void updateLocation(String newLocation) {
            this.location = newLocation;
        }

        public void updateStatus(String status) {
            this.status = status;
        }

        public String getShipmentId() {
            return shipmentId;
        }

        public String getStatus() {
            return status;
        }

        public String getLocation() {
            return location;
        }

        public void display() {
            System.out.println("Shipment ID: " + shipmentId +
                    ", Status: " + status +
                    ", Location: " + location);
        }
    }

    /* ---------------- Vehicle Class ---------------- */
    static class Vehicle {
        private String vehicleId;
        private String driverName;
        private boolean available;

        public Vehicle(String vehicleId, String driverName) {
            this.vehicleId = vehicleId;
            this.driverName = driverName;
            this.available = true;
        }

        public void assign() {
            available = false;
        }

        public void release() {
            available = true;
        }

        public boolean isAvailable() {
            return available;
        }

        public String getVehicleId() {
            return vehicleId;
        }

        public String getDriverName() {
            return driverName;
        }

        public void display() {
            System.out.println("Vehicle ID: " + vehicleId +
                    ", Driver: " + driverName +
                    ", Available: " + available);
        }
    }

    /* ---------------- Warehouse Class ---------------- */
    static class Warehouse {
        private Map<String, Integer> inventory = new HashMap<>();

        public void addItem(String item, int quantity) {
            if (quantity < 0) {
                System.out.println("Error: Quantity cannot be negative!");
                return;
            }
            inventory.put(item, inventory.getOrDefault(item, 0) + quantity);
            System.out.println("Added " + quantity + " " + item + " to inventory.");
        }

        public void removeItem(String item, int quantity) {
            if (!inventory.containsKey(item)) {
                System.out.println("Error: Item '" + item + "' not found in inventory!");
                return;
            }
            
            int currentQuantity = inventory.get(item);
            if (quantity < 0) {
                System.out.println("Error: Quantity cannot be negative!");
                return;
            }
            if (currentQuantity < quantity) {
                System.out.println("Error: Insufficient quantity! Available: " + currentQuantity + ", Requested: " + quantity);
                return;
            }
            
            inventory.put(item, currentQuantity - quantity);
            System.out.println("Removed " + quantity + " " + item + " from inventory.");
        }

        public void displayInventory() {
            System.out.println("Warehouse Inventory:");
            if (inventory.isEmpty()) {
                System.out.println("  (Empty)");
                return;
            }
            inventory.forEach((item, qty) ->
                    System.out.println("  " + item + ": " + qty));
        }
    }

    /* ---------------- Route Optimizer ---------------- */
    static class RouteOptimizer {
        public static String getOptimalRoute(String source, String destination) {
            if (source == null || destination == null || source.isEmpty() || destination.isEmpty()) {
                return "Error: Source and destination cannot be empty!";
            }
            return "Optimized route from " + source + " to " + destination;
        }
    }

    /* ---------------- Main Method ---------------- */
    public static void main(String[] args) {
        System.out.println("===== LOGISTICS SYSTEM =====");
        
        // Create warehouse and inventory
        Warehouse warehouse = new Warehouse();
        warehouse.addItem("Laptop", 50);
        warehouse.addItem("Phone", 100);
        
        // Create shipment
        Shipment shipment = new Shipment("SHP001", "Warehouse A");
        
        // Create vehicle
        Vehicle vehicle = new Vehicle("VH101", "John");
        
        // Display initial state
        System.out.println("\n--- Initial State ---");
        warehouse.displayInventory();
        shipment.display();
        vehicle.display();
        
        // Assign vehicle
        if (vehicle.isAvailable()) {
            vehicle.assign();
            System.out.println("\nVehicle assigned to shipment.");
        }
        
        // Optimize route
        String route = RouteOptimizer.getOptimalRoute("Warehouse A", "Customer B");
        System.out.println("Route: " + route);
        
        // Update shipment tracking
        shipment.updateLocation("On Route");
        shipment.updateStatus("Out for Delivery");
        
        // Update warehouse inventory - WITH ERROR HANDLING
        System.out.println("\nUpdating inventory...");
        warehouse.removeItem("Laptop", 1);
        warehouse.removeItem("Phone", 5);
        warehouse.removeItem("Tablet", 1); // This will show error
        
        // Final state
        System.out.println("\n--- After Updates ---");
        shipment.display();
        vehicle.display();
        warehouse.displayInventory();
        
        System.out.println("\n===== LOGISTICS SYSTEM COMPLETED =====");
    }
}
