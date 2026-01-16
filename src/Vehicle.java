class TooFastException extends Exception {
    public TooFastException(int speed) {
        super("This is an exception of type TooFastException. Speed involved: " + speed);
    }
}

public class Vehicle {
    public Vehicle() {}

    public void testSpeed(int speed) throws TooFastException {
        if (speed > 90) {
            throw new TooFastException(speed);
        } else {
            System.out.println("Speed OK: " + speed);
        }
    }

    public static void main(String[] args) {
        Vehicle car = new Vehicle();

        try {
            car.testSpeed(80);
            car.testSpeed(120);
        } catch (TooFastException e) {
            e.printStackTrace();
        }
    }
}