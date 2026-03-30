public class Device {

        protected String deviceId;
        protected String brand;

        // Parameterized Constructor
        public Device(String deviceId, String brand) {
            this.deviceId = deviceId;
            this.brand = brand;
        }

        // Functional Methods
        public void powerOn() {

            System.out.println(brand + " device with ID " + deviceId + " is powering ON");
        }

        public void powerOff() {

            System.out.println(brand + " device with ID " + deviceId + " is powering OFF");

        }

        public void display() {
            System.out.println("Device ID: " + deviceId);
            System.out.println("Brand: " + brand);
        }

        public String toString() {
            return String.format("Device ID: %s, Brand: %s", deviceId, brand);

        }
    }

