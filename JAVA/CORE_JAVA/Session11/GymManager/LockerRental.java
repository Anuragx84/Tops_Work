package GymManager;

public class LockerRental implements Billable {
    private String lockerCode;

    public LockerRental(String lockerCode) {
        this.lockerCode = lockerCode;
    }

    @Override
    public double monthlyCharge() {
        return 300;
    }

    @Override
    public String billLabel() {
        return "Locker Rental (" + lockerCode + ")";
    }
}