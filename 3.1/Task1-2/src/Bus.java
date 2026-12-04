public class Bus extends Car{

    private int passengers;
    public Bus(String typeName){
        super(typeName);
        passengers=0;
    }
    public void passengerEnter() {
        passengers++;
    }

    public void passengerExit() {
        passengers--;
    }
    public int getPassengers() {
        return passengers;
    }
}
