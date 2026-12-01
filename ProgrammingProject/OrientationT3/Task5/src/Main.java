public class Main {
    public static void main(String[] args){

        Clock clock1= Clock.getInstance();

        System.out.println("Initial time: " + clock1.getTime());
        clock1.setTime(10.5);
        System.out.println("New time: " + clock1.getTime());

        Clock clock2 = Clock.getInstance();
        clock2.setTime(25.0);
        System.out.println("Time from clock1: " + clock1.getTime());
        System.out.println("Time from clock2: " + clock2.getTime());
        System.out.println("Are they the same object? " + (clock1 == clock2));
    }
}
