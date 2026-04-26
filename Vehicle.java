public class Vehicle {
    String brand;

    Vehicle(String brand) {
      this.brand=brand;
    }
    void run() {
      System.out.println("Vehicle is running");
    }
    void showBrand() {
      System.out.println("Brand"+brand);
    }
}