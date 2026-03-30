public class Laptop extends Computer {

        protected int batteryLife;
        protected double weight;

        public Laptop(String deviceId, String brand, String processor, int ram, int batteryLife, double weight) {
            super(deviceId, brand, processor, ram);
            this.batteryLife = batteryLife;
            this.weight = weight;
        }


        public void display() {
            super.display();
            System.out.println("Battery Life: " + batteryLife + " hours");
            System.out.println("Weight: " + weight + " kg");
        }


        public String toString() {
            return String.format("%s, Battery Life: %d hrs, Weight: %.2f kg",super.toString(), batteryLife, weight);


        }
    }

