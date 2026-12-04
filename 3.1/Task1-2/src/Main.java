public class Main {
    public static void main(String[] args){
        Bus bus = new Bus("City Bus");

        bus.passengerEnter();
        bus.passengerEnter();
        bus.passengerEnter();

        System.out.println(bus.getPassengers());

        bus.passengerExit();

        System.out.println(bus.getPassengers());
    }
}
