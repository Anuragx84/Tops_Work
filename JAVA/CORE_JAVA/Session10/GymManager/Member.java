package GymManager;

public class Member {

    int memberId;
    String name;
    String city;
    double monthlyFee;

    Member(){}
    Member(int memberId,String name,String city,double monthlyFee){
        this.memberId = memberId;
        this.name = name;
        this.city = city;
        this.monthlyFee = monthlyFee;
    }

    /*
    1.Open your 'GymManager' folder and add a method `double monthlyCharge()` to `Member` that returns `monthlyFee`. 
    Override it with `@Override` in `PremiumMember` (add ₹150 locker upkeep to the parent's charge) and in `VipMember` 
    (add ₹250 steam-room upkeep to its parent's charge), calling `super.monthlyCharge()` in both. 
    Hint: If you missed last session, first build `Member`, `StudentMember`, `PremiumMember` and `VipMember` 
    with `super(...)` constructors.
    */
    double monthlyCharge(){
        return monthlyFee;
    }

    /*
    2.Override `showCard()` in `StudentMember`, `PremiumMember` and `VipMember` so each calls `super.showCard()` 
    and then prints its own extras. In 'GymApp.java', loop through your `Member[]` of 6 members and print each 
    card with its `monthlyCharge()`, then the total (expected ₹11,900). Hint: The version that runs depends 
    on the object created with `new`, not on the array's type `Member`.
    */
    void showCard(){
        System.out.println("id: " + this.memberId + " || name: " + this.name + " || city: " + this.city + " || MonthlyFee : " + this.monthlyFee);
    }


    /*
    3.Add overloaded methods to `Member`: `double renewalAmount(int months)` returns months × `monthlyCharge()`, 
    and `double renewalAmount(int months, String couponCode)` gives 10% off only when the code is exactly 'GYM10'. 
    Call both from 'GymApp.java' for one member. Constraint: Compare the code with `equals()`, not `==`.
    */
    double renewalAmount(int months){
        return months * monthlyCharge();
    }
    double renewalAmount(int months,String couponCode){
        if(couponCode.equals("GYM10")){
            return (months * monthlyCharge()) - (months * monthlyCharge()) * 10/100;
        }
        return months * monthlyCharge();
    }

}
