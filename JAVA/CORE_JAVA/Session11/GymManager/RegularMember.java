package GymManager;
public class RegularMember extends Member {

    RegularMember(int memberId,String name,String city,double monthlyFee){
        super(memberId,name,city,monthlyFee);
    }

    @Override
    public double monthlyCharge(){
        return getmonthlyFee();
    }
    
    @Override
    void showCard(){
        super.showCard();
    }    
}
