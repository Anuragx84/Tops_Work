package GymManager;

public class StudentMember extends Member {
    String collegeName;
    StudentMember(int memberId,String name,String city,double monthlyFee,String collegeName){
        super(memberId,name,city,monthlyFee-((monthlyFee * 20)/100));
        this.collegeName = collegeName;
    }

    void showCollege(){
        System.out.println("College : " + this.collegeName);
    }

    @Override
    public double monthlyCharge(){
        return getmonthlyFee();
    }

    @Override
    void showCard(){
        super.showCard();
        System.out.println("College : " + this.collegeName);
    }
}
