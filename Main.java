public class Main {
    public static void main(String[] args) {
        Coffee plain = new BlackCoffee();
        System.out.println(plain.getDescription() + " = P" + plain.getCost());

        Coffee order = new CaramelSyrup(new Milk(new BlackCoffee()));
        System.out.println(order.getDescription() + " = P" + order.getCost());
    }
}
