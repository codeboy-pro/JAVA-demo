// User-defined exception for invalid weight
class InvalidWeightException extends Exception {
    public InvalidWeightException(String msg) {
        super(msg);
    }
}

// User-defined exception for invalid height
class InvalidHeightException extends Exception {
    public InvalidHeightException(String msg) {
        super(msg);
    }
}

public class HealthRecordSystem_2 {

    // Method to validate weight
    static void checkWeight(int weight) throws InvalidWeightException {
        if (weight > 200 || weight < 0) {
            throw new InvalidWeightException("Invalid weight entered");
        } else {
            System.out.println("Weight accepted: " + weight + " kg");
        }
    }

    // Method to validate height
    static void checkHeight(int height) throws InvalidHeightException {
        if (height > 250 || height < 0) {
            throw new InvalidHeightException("Invalid height value exceeded");
        } else {
            System.out.println("Height accepted: " + height + " cm");
        }
    }

    public static void main(String[] args) {

        int weight = 100; // sample invalid weight
        int height = 180; // valid height example

        try {
            checkWeight(weight);
            checkHeight(height);
        }
        catch (InvalidWeightException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidHeightException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Health Record Check Completed.");
        }
    }
}
