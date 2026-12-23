package GymManager;

public class VipMember extends PremiumMember{
        boolean hasSteamAccess;
        VipMember(int memberId,String name,String city,double monthlyFee,String lockerNumber,String trainerName,boolean hasSteamAccess){
            super(memberId,name,city,monthlyFee+400,lockerNumber,trainerName);
            this.hasSteamAccess = hasSteamAccess;
        }

    @Override
    public double monthlyCharge(){
        return super.monthlyCharge() + 250;
    }

    @Override
    void showCard(){
        super.showCard();
        System.out.println("hasSteamAccess ?  : " + this.hasSteamAccess);
    }
}
