public class Demo {
    static void main() {

                Device d1 = new Device("D01", "SAMSUNG");
                System.out.println(d1);
                d1.powerOn();
                d1.powerOff();
                Computer c1 = new Computer("C01", "Dell", "Intel i7", 8);
                System.out.println(c1);
                c1.powerOn();
                Laptop l1 = new Laptop("L01", "Lenovo", "Intel i7", 16, 10, 2.2);
                System.out.println(l1);
                l1.powerOn();
                l1.powerOff();
            }
        }



