public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("A4", "Audi", 2020, 20000, "black", 5);
        Car car2 = new Car("Camry 35", "Toyota", 2006, 9000, "white", 9);
        Car car3 = new Car("X5", "BMW", 2017, 35000, "grey", 12);
        Car car4 = new Car("ES 350", "Lexus", 2023, 29000, "black", 6);
        Car car5 = new Car("Camry 35", "Toyota", 2006, 9000, "white", 11);

        System.out.println(car1);
        System.out.println(car2);
        System.out.println(car3);
        System.out.println(car4);
        System.out.println(car5);

        System.out.println("Equals? " + car1.equals(car2));
        System.out.println("Equals? " + car2.equals(car3));
        System.out.println("Equals? " + car2.equals(car5));
        System.out.println("HashCodes: " + car1.hashCode() + " | " + car2.hashCode());
        System.out.println("HashCodes: " + car2.hashCode() + " | " + car5.hashCode());
    }
}
