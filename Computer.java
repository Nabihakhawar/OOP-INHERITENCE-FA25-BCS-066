
    public class Computer extends Device {

        protected String processor;
        protected int ram;


        public Computer(String deviceId, String brand, String processor, int ram) {
            super(deviceId, brand);
            this.processor = processor;
            this.ram = ram;
        }


        public void display() {
            super.display();
            System.out.println("Processor: " + processor);
            System.out.println("RAM: " + ram + "GB");
        }

        public String toString() {
            return String.format("%s, Processor: %s, RAM: %dGB", super.toString(), processor, ram);
        }
}
