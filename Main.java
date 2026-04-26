import java.util.*;

public class Main {
    public static void main(String[] args) {
         Vehicle v1=new Car("Toyota");
         Vehicle v2=new Bicycle("yamaha");
               v1.showBrand();
               v1.run();

               v2.showBrand();
               v2.run();
          
    }
}