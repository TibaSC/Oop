public class SportsCar extends Car {
    public SportsCar(String typeName){
        super(typeName);
    }
    @Override
    public void accelerate() {
        super.accelerate();
        super.accelerate();
        consumeGasoline(5);
    }
    @Override
    public void decelerate(int amount) {
        super.decelerate(amount*2);
    }
}
