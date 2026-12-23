package GymManager;

public class PremiumMember extends Member{
    String lockerNumber;
    String trainerName;

    PremiumMember(){
    }
    
    PremiumMember(int memberId,String name,String city,double monthlyFee,String lockerNumber,String trainerName){
        super(memberId,name,city,monthlyFee+800);
        this.lockerNumber = lockerNumber;
        this.trainerName = trainerName;
    }
    @Override
    public double monthlyCharge(){
        return getmonthlyFee() + 150;
    }

    @Override
    void showCard(){
        super.showCard();
        System.out.println("LockerNumber : " + this.lockerNumber + " || Trainer : " + this.trainerName);
    }
}
